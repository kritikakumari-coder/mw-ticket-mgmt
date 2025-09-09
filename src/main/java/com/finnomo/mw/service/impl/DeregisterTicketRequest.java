package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.util.HashMap;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.LockEventType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DeregisterTicketRequest implements TicketRequest {

	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	@Autowired
	private WebClientUtility webClient;
	@Autowired
	private EventLockService eventLockService;
	@Autowired
	private NotificationService notificationService;
	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.INVALID_REQUEST_CODE);

		ResponseDTO responseDTO = null;
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			String url = null;
			switch (customerProfile.getUserType()) {
			case CUSTOMER:
				url = CoreConstants.DEREGISTER_CUSTOMER;
				break;
			case ORGANIZATION:
				url = CoreConstants.DEREGISTER_ORGANIZATION;
				break;
			case STORE:
				url = CoreConstants.DEREGISTER_STORE;
				break;
			default:
				break;
			}
			webClient.deleteCore(url + customerId);
			eventLockService.lockByEvent(request, customerId, customerProfile.getMobile(), LockEventType.DEREGISTER, null, null);
			
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Failure");
			log.info("No nothing to be done at core in this case");
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		if (UserType.CUSTOMER.equals(customerProfile.getUserType())) {
			log.info("user type is customer, going to push deregister transition event");
			HashMap<String, String> dataMap = new HashMap<>();
			dataMap.put("status", ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()) ? "SUCCESS"
					: "FAILURE");
			dataMap.put("failure_reason",
					ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus()) ? null
							: agentActionDto.getApproveReason());
			dataMap.put("deregistration_date", new Timestamp(System.currentTimeMillis()).toString());
			dataMap.put("deregistration_channel", Utility.getChannel(request).name());
			log.info("data map for deregister transition event: {}", dataMap);
			notificationService.pushTransitionEvent(ApplicationConstants.Deregistration_Status, customerProfile, null,
					customerProfile.getCustomerId(), dataMap);
			log.info("deregister transition event pushed successfully");
		}
		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "deregistration_reason_management";
	}

}
