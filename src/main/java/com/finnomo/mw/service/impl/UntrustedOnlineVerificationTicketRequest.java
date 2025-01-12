package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.model.UserDetail;
import com.finnomo.mw.core.repo.CustomerAuthRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.UserDetailRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.CustomerAuth;
import com.finnomo.mw.dto.OnlineVerificationTicketDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UntrustedOnlineVerificationTicketRequest implements TicketRequest {
	
	@Autowired
	private CustomerAuthRepository customerAuthRepository;
	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	@Autowired
	private UserDetailRepository userDetailRepository;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		try
		{
			if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
				Ticket ticket = agentActionDto.getTicket();
				OnlineVerificationTicketDTO onlineVerificationTicketDTO = Utility.getObjectFromTicketData(ticket.getTicketData(), OnlineVerificationTicketDTO.class);
				ValidatorUtility.isNotNull(onlineVerificationTicketDTO, ResponseCodeConstants.NO_DATA_FOUND_CODE);
				log.info("onlineVerificationTicketDTO : {}",onlineVerificationTicketDTO);
				CustomerProfile profile=customerProfileRepository.findFirstByCustomerIdAndUserType(onlineVerificationTicketDTO.getCustomerId(), UserType.CUSTOMER);
				ValidatorUtility.isNotNull(profile, ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
				UserDetail userDetail=userDetailRepository.findFirstByCustomerId(onlineVerificationTicketDTO.getCustomerId());
				ValidatorUtility.isNotNull(userDetail, ResponseCodeConstants.NO_DATA_FOUND_CODE);
				CustomerAuth auth=customerAuthRepository.findByUserDetailId(userDetail.getUserDetailId());
				ValidatorUtility.isNotNull(auth, ResponseCodeConstants.NO_DATA_FOUND_CODE);
				log.info("updating auth: {}", auth);
				Map<String, Object> customerAuthUpdate = new HashMap<>();
				customerAuthUpdate.put(CustomerAuthRepository.CUSTOMER_DEVICE_ID, onlineVerificationTicketDTO.getDeviceId());
				customerAuthUpdate.put(CustomerAuthRepository.IS_ENABLED, true);
				customerAuthUpdate.put(CustomerAuthRepository.FAILED_ATTEMPT_COUNTER, 0);
				customerAuthUpdate.put(CustomerAuthRepository.TEMP_LOCK_TIME, null);
				customerAuthUpdate.put(CustomerAuthRepository.TEMP_LOCK_COUNT, 0);
				customerAuthUpdate.put(CustomerAuthRepository.PERM_LOCK_TIME, null);
				customerAuthUpdate.put(CustomerAuthRepository.ACC_LOCK_TYPE, null);
				log.info("updating auth instance fields : {}", customerAuthUpdate);
				auth=customerAuthRepository.update(customerAuthUpdate, auth.getCustomerAuthId());
				log.info("auth updated: {}", auth);
				return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
			}
			else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
				log.info("ticket is rejected");
				return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			}
			else {
				log.info("approvedStatus is neither Success nor Failure");
				throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}
		}
		catch (Exception e) {
			log.info("Exception occurred in takeAction of untrusted verification ticket : {}", ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE );
		}
	}

	@Override
	public String getAgentModule() {
		return "untrusted_device";
	}

}
