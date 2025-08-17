package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.UpdateAccountStatusDTO;
import com.finnomo.mw.grpc.config.UpdateAccountService.MessageResponse;
import com.finnomo.mw.grpc.config.UpdateAccountService.UserAccountStatusUpdateRequest;
import com.finnomo.mw.grpc.config.UserAccountServiceGrpc;
import com.finnomo.mw.grpc.config.UserAccountServiceGrpc.UserAccountServiceBlockingStub;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.CorrelationClientInterceptor;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UpgradeAccountServiceRequest implements TicketRequest {

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Value("${mw.registration.url}")
	String registrationUrl;

	@Value("${registration.grpc.port}")
	String grpcPort;
	@Autowired
	private Utility utility;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		try {
			log.info("Taking action on ticket id : {}", agentActionDto.getTicketId());
			if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
				log.info("status is not success, so returning back");
				return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			}
			AgentDetail l2AgentProfile = agentActionDto.getAgentDetail();
			Ticket ticket = agentActionDto.getTicket();
			String ticketData = One97PayWalletWebEncription.decrypt(agentActionDto.getTicket().getTicketData());
			log.info("Successfully decoded ticket data for ticket id : {}",agentActionDto.getTicketId());
			ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);
			UpdateAccountStatusDTO updateAccountDTO = Utility.getTicketData(ticketData, UpdateAccountStatusDTO.class);
			if (updateAccountDTO == null) {
				log.error("No existing L1 agent request found for ticketId : {}", agentActionDto.getTicketId());
				return responseDTOBuilder.build(ResponseCodeConstants.NO_DATA_FOUND_CODE);
			}
            log.info("updateAccountDTO : {}",updateAccountDTO);
            if(StringUtils.isEmpty(updateAccountDTO.getTempUnlockDays())){
                updateAccountDTO.setTempUnlockDays("0");

            }
            log.info("DEBUG: Sending tempUnlockDays value: '{}'", updateAccountDTO.getTempUnlockDays());
            String correlationId = utility.getCorrelationIdForNextCall(registrationUrl);
			ManagedChannel channel = ManagedChannelBuilder.forAddress(registrationUrl, Integer.valueOf(grpcPort))
					.usePlaintext().intercept(new CorrelationClientInterceptor(correlationId)).build();
			
			UserAccountServiceBlockingStub stub = UserAccountServiceGrpc.newBlockingStub(channel);

			MessageResponse grpcResponse = stub.performUserStatusUpdateAction(
					UserAccountStatusUpdateRequest.newBuilder().setMobile(updateAccountDTO.getMobile())
							.setAgentLevelDataId(Long.valueOf(ticket.getAgentLevelDataId()))
							.setIsActive(updateAccountDTO.getIsActive() == null ? true : false)
							.setAgentId(agentActionDto.getAgentId())
							.setApproveReason(StringUtils.isEmpty(agentActionDto.getApproveReason()) ? ""
									: agentActionDto.getApproveReason())
							.setApproveStatus(agentActionDto.getApproveStatus().name())
							.setAprroveComment(agentActionDto.getApproveComment())
							.setAgentName(l2AgentProfile.getAgentName() == null ? "" : l2AgentProfile.getAgentName())
							.setRequestType(updateAccountDTO.getRequestType().name())
							.setUserType(ApplicationConstants.CHECKER.toUpperCase()).setIscheckerReqd(false)
							.setUserTypeCheck(updateAccountDTO.getUserTypeCheck().name())
							.setUserSubType(updateAccountDTO.getUserSubType().name())
							.setLockType(updateAccountDTO.getLockType().name())
							.setTicketId(String.valueOf(agentActionDto.getTicketId()))
							.setTempUnlockDays(updateAccountDTO.getTempUnlockDays()).build());
			channel.shutdown();
			log.info("Response from registration grpc service : {}", grpcResponse.getMessage());

			MessageResponse response = MessageResponse.newBuilder().setMessageCode(grpcResponse.getMessageCode())
					.setMessage(grpcResponse.getMessage()).setStatus(grpcResponse.getStatus()).build();
			return responseDTOBuilder.build(response.getMessageCode(), response.getMessage());
		} catch (Exception e) {
			log.error("Error while performing take action for update account status : {}", e.getMessage());
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	@Override
	public String getAgentModule() {
		return "change_account_status";
	}
}
