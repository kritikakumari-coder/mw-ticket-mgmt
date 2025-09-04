package com.finnomo.mw.service.impl;


import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ManualKycTicketRequest implements TicketRequest{
	
	@Value("${brand.name}")
	private String brandName;
	@Value("${wait.time}")
	protected String waitTime;
	@Autowired
	ResponseDTOBuilder responseDTOBuilder;
	@Autowired
	private NotificationService notificationService;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		// mo engage
		Map<String, String> dataMap = new HashMap<>();
		dataMap.put("type", "MANUAL_KYC");
		Long customerId = getCustomerId(agentActionDto);
		log.info("customerId :: {}", customerId);
		try {
			if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
				log.info("approvedStatus is Success");
				dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
				return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
			} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
				log.info("approvedStatus is Failure");
				dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
				dataMap.put("rejection_reason", agentActionDto.getApproveReason());
				Map<String, Object> map = new HashMap<>();
				map.put(EngagementConstants.WAIT_TIME, waitTime);
			map.put(ApplicationConstants.REJECTION_REASON, agentActionDto.getApproveReason());
			map.put(EngagementConstants.BRAND_NAME, brandName);
//			notificationService.sendInAppNotification(customerId, ClickAction.KYC_REJECTED.name(), map,
//					ClickAction.KYC_REJECTED.name());
			notificationService.sendEmailAndSmsToCustomer(customerId, EngagementConstants.MANUAL_KYC_REJECT, map);
			return responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
	} catch (Exception e) {
		log.error("error in manual kyc ticket request: {}", ExceptionUtils.getStackTrace(e));
		return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
	} finally {
		// mo engage
		log.info("starting to push transition event for Manual_Kyc_Review");
		notificationService.pushTransitionEvent(ApplicationConstants.Manual_Kyc_Review, null, null, customerId,
				dataMap);
		log.info("transition event pushed successfully for Manual_Kyc_Review");
	}

}

@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return "manual_kyc";
	}

}
