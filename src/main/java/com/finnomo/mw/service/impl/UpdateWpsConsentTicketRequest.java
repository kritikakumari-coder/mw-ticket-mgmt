package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.enums.WpsConsentStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.UserType;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.model.WpsConsent;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.NotifyConsentDTO;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.UpdateWpsConsentDTO;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.NotificationType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.mw.repo.WpsConsentRepository;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UpdateWpsConsentTicketRequest implements TicketRequest {

	@Autowired
	private CustomerProfileRepository customerProfileRepository;
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	@Autowired
	private WpsConsentRepository wpsConsentRepository;
	@Autowired
	private NotificationService notificationService;
	@Autowired
	private Producer producer;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.INVALID_REQUEST_CODE);
		ResponseDTO responseDTO = null;
		WpsConsent consent = wpsConsentRepository.findFirstByCustomerId(customerId);
		ValidatorUtility.isNotNull(consent, ResponseCodeConstants.INVALID_REQUEST_CODE);
		Ticket ticket = agentActionDto.getTicket();
		UpdateWpsConsentDTO updateWpsConsentDTO = Utility.getObjectFromTicketData(ticket.getTicketData(), UpdateWpsConsentDTO.class);
		if(updateWpsConsentDTO==null || updateWpsConsentDTO.getWpsConsentStatus()==null)
		{
			log.info("ticket data not found.");
			return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		log.info("updateWpsConsentDTO : {}",updateWpsConsentDTO);
		consent.setLastUpdatedDateTime(new Timestamp(System.currentTimeMillis()));
		consent.setStatus(updateWpsConsentDTO.getWpsConsentStatus());
		consent.setUpdatedBy(agentActionDto.getAgentId());
		
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			consent.setTicketStatus(TicketStatus.APPROVED);
			if(WpsConsentStatus.ACCEPTED.equals(consent.getStatus()))
			{
				log.info("marking customer profile as wps enabled.");
				customerProfile.setIsWpsEnabled(Boolean.TRUE);
				if(StringUtils.isEmpty(customerProfile.getVirtualIban()))
				{
					customerProfile.setVirtualIban("VIBAN_INPROCESS");
				}
			}
			else
			{
				log.info("marking customer profile as wps disabled.");
				customerProfile.setIsWpsEnabled(Boolean.FALSE);
				sendCommunicationForConsentRemoval(Utility.getRequestId(request) , customerProfile, consent.getEmployerOrgId());
			}
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Failure");
			consent.setTicketStatus(TicketStatus.REJECTED);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}
		log.info("saving profile with wps details : {}",customerProfile);
		customerProfileRepository.save(customerProfile);
		log.info("saved profile with wps details.");
		log.info("saving wpsConsent : {}",consent);
		consent = wpsConsentRepository.save(consent);
		log.info("saved wpsConsent.");
		log.info("going to asynchronously notify consent status to m2p.");
		notifyConsentUpdate(request, consent, customerProfile);

		return responseDTO;

	}

	private void notifyConsentUpdate(HttpServletRequest request, WpsConsent consent, CustomerProfile customerProfile) {
		NotifyConsentDTO notifyConsenDto = new NotifyConsentDTO();
		notifyConsenDto.setCustomerProfile(customerProfile);
		notifyConsenDto.setRequestId(Utility.getRequestId(request));
		notifyConsenDto.setWpsConsent(consent);
		producer.sendMsgToNotifyConsent(notifyConsenDto);
	}

	@Override
	public String getAgentModule() {
		return "UPDATE_WPS_CONSENT";
	}

	private void sendCommunicationForConsentRemoval(Long requestId, CustomerProfile profile, Long orgId) {
		try {
			log.info("requestId: {} Get Org Details for orgId : {} ",requestId, orgId);
			CustomerProfile orgProfile = customerProfileRepository.findFirstByCustomerIdAndUserType(orgId,
					UserType.ORGANIZATION);

			Map<String, Object> additionalFields = new HashMap<>();
			log.info("Creating notification map for orgId : {} ", profile.getCustomerId());
			String employerName = orgProfile != null ? orgProfile.getFullName() : "";
			additionalFields.put(EngagementConstants.EMP_NAME, employerName);
			notificationService.sendEmailAndSmsToCustomer(profile.getCustomerId(),
					EngagementConstants.WPS_CONSENT_REMOVAL,
					additionalFields);
			log.info("sendInAPP for CustomerId  : {} ", profile.getCustomerId());
			QueueDTO queueDTO = QueueDTO.builder().additionalFields(additionalFields).customerId(profile.getCustomerId())
					.notificationType(NotificationType.INAPP.name()).codeConstant(EngagementConstants.WPS_CONSENT_REMOVAL)
					.notificationChannel(NotificationChannels.INAPP).txnType(ClickAction.WPS_CONSENT_REMOVAL.name())
					.build();
			producer.sendMsgToTopic(queueDTO);
		} catch (Exception e) {
			log.error("Error while sending notification :{}", e.getMessage());
		}

	}

}
