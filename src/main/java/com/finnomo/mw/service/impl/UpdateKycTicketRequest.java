package com.finnomo.mw.service.impl;

import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CustomerImageIdMappingDTO;
import com.finnomo.mw.dto.EcrCustomerNotifyRequestDTO;
import com.finnomo.mw.dto.EcrNotifyRequestDTO;
import com.finnomo.mw.dto.IdDetail;
import com.finnomo.mw.dto.IdDetail.ResidentIdType;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.ResubmitKycDto;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.ClickAction;
import com.finnomo.mw.enums.NotificationType;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.mw.repo.EcrCustomerRepository;
import com.finnomo.mw.service.NotificationService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UpdateKycTicketRequest implements TicketRequest {

	@Autowired
	private CustomerKycRepository customerKycRepository;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private EcrCustomerRepository ecrCustomerRepository;
	@Autowired
	private Producer producer;
	@Value("${brand.name}")
	private String brandName;

	@Value("${mw.account.url}")
	private String accountBaseUrl;
	@Autowired
	WebClient.Builder webClientBuilder;
	@Autowired
	private NotificationService notificationService;
	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		Long requestId = Utility.getRequestId(request);
		String ticketData = agentActionDto.getTicket().getTicketData();
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);
		ResubmitKycDto resubmitKycDto = Utility.getObjectFromTicketData(ticketData, ResubmitKycDto.class);
		CustomerKyc customerKyc = customerKycRepository
				.findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, Boolean.TRUE);
		ValidatorUtility.isNotNull(customerKyc, ResponseCodeConstants.INVALID_REQUEST_CODE);
		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("profile and Kyc validated");
		//mo engage
		Map<String, String> dataMap = new HashMap<>();
		dataMap.put("type", "UpdateID");
		Map<String, Object> kycUpdates = new HashMap<>();
		Map<String, Object> profileUpdates = new HashMap<>();

		kycUpdates.put(CustomerKycRepository.KYC_TICKET_ID, agentActionDto.getTicketId());
		kycUpdates.put(CustomerKycRepository.TICKET_TYPE, resubmitKycDto.getKycTicketType());
		ResponseDTO responseDTO = null;
		if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("approvedStatus is Success");
			dataMap.put("review_outcome", ApprovalStatus.APPROVED.name());
			kycUpdates.put(CustomerKycRepository.IS_ENABLED, true);
			kycUpdates.put(CustomerKycRepository.KYC_STATUS,KycStatus.SUCCESS);

			IdDetail idDetail = resubmitKycDto.getIdDetail();
			profileUpdates(profileUpdates, idDetail);

			log.info("updating customerProfile");
			customerProfile = customerProfileRepository.update(customerProfile, profileUpdates);
			log.info("updated customerProfile");

			Date expiry = null;
			if (idDetail.getIdExpiry() != null)
				expiry = new Date(idDetail.getIdExpiry());
			if (idDetail.getIdType().equals(ResidentIdType.PASSPORT)
					|| idDetail.getIdType().equals(ResidentIdType.VISA)) {
				Date passportExpiry = customerProfile.getPassPortExpiryDate();
				Date visaExpiry = customerProfile.getQatarVisaExpiryDate();
				if (passportExpiry == null)
					expiry = visaExpiry;
				else if (visaExpiry == null)
					expiry = passportExpiry;
				else
					expiry = new Date(Math.min(passportExpiry.getTime(), visaExpiry.getTime()));
			}

			kycUpdates.put(CustomerKycRepository.RID_EXPIRY_DATE, expiry);

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_UPDATED_SUCCESSFULLY);

		} else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {

			log.info("approvedStatus is Failure");
			kycUpdates.put(CustomerKycRepository.IS_ENABLED, false);
			kycUpdates.put(CustomerKycRepository.KYC_STATUS, KycStatus.FAILURE);
			dataMap.put("review_outcome", ApprovalStatus.REJECTED.name());
			dataMap.put("failure_reason", agentActionDto.getApproveReason());
			Map<String, Object> map = new HashMap<>();
			map.put(ApplicationConstants.REJECTION_REASON, agentActionDto.getApproveReason());
			map.put(EngagementConstants.BRAND_NAME, brandName);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.KYC_REJECTED_SUCCESSFULLY);
			log.info("sending in-app notification to customer");
			QueueDTO queueDTO = QueueDTO.builder().customerId(customerId).lang(customerProfile.getAppLanguage())
					.notificationChannel(NotificationChannels.INAPP).actionType(ClickAction.KYC_REJECTED.name())
					.notificationType(NotificationType.INAPP.toString()).additionalFields(map).build();
			producer.sendMsgToTopic(queueDTO);

		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		if (!kycUpdates.isEmpty()) {
			CustomerKyc customerKycResponse = customerKycRepository.updateCustomerKyc(customerKyc, kycUpdates);
			
			Channel channel = Utility.getChannel(request);
			if(Channel.ECR.equals(channel)) {
				log.info("ticket-mgmt service : customer profile details : {}",customerProfile);
				CustomerImageIdMappingDTO customerImageIdMappingDTO =ecrCustomerRepository.findByCustomerId(customerProfile.getCustomerId());
				String externalRefId = (customerImageIdMappingDTO == null ? null : customerImageIdMappingDTO.getSystemReferenceId());
				
				log.info("ticket-mgmt service : externalRefId value : {}",externalRefId);
				EcrNotifyRequestDTO ecrNotifyRequestDTO = null;
				if(ObjectUtils.isNotEmpty(customerProfile)) {
					ecrNotifyRequestDTO = EcrNotifyRequestDTO.builder()
							.mobile(customerProfile.getMobile())
							.idType(customerProfile.getResidentIdType().toString())
							.idNumber(customerProfile.getResidentId())
							.externalSystemRefId(externalRefId)
							.customerId(customerKycResponse.getCustomerId())
							.build();
				}		
				
				EcrCustomerNotifyRequestDTO ecrCustomerNotifyRequestDTO=EcrCustomerNotifyRequestDTO.builder()
														.notifyRequestDTO(ecrNotifyRequestDTO)
														.requestId(requestId)
														.build();
				
				ResponseDTO response;
				if(customerKycResponse.getKycStatus().equals(KycStatus.SUCCESS) && ObjectUtils.isNotEmpty(ecrNotifyRequestDTO)) {
					ecrCustomerNotifyRequestDTO.setStatus("Active");
					response = webClientBuilder.build().post()
							.uri(accountBaseUrl.concat(CoreConstants.NOTIFY)).bodyValue(ecrCustomerNotifyRequestDTO).retrieve()
							.bodyToMono(ResponseDTO.class).block();
					
					log.info("sending ecrRegistrationRequest for KYC_SUCCESS status {} ", ecrNotifyRequestDTO);
					log.info("ticket-mgmt service : response from third party : {}",response);
				}
				else if(customerKycResponse.getKycStatus().equals(KycStatus.PENDING) && ObjectUtils.isNotEmpty(ecrNotifyRequestDTO)) {
					
					ecrCustomerNotifyRequestDTO.setStatus("Inactive");
					response = webClientBuilder.build().post()
							.uri(accountBaseUrl.concat(CoreConstants.NOTIFY)).bodyValue(ecrCustomerNotifyRequestDTO).retrieve()
							.bodyToMono(ResponseDTO.class).block();
					log.info("sending ecrRegistrationRequest for KYC_PENDING status {} ", ecrNotifyRequestDTO);
					log.info("ticket-mgmt service : response from third party : {}",response);
				}
			}
		}
		//mo engage
		log.info("starting to push transition event for Manual_Kyc_Review");
		notificationService.pushTransitionEvent(ApplicationConstants.Slab_Kyc_Review, customerProfile, null, customerId, dataMap);
		log.info("transition event pushed successfully for Manual_Kyc_Review");
		return responseDTO;
	}

	private void addVisaDetails(IdDetail idDetail, Map<String, Object> profileUpdates) {
		profileUpdates.put(CustomerProfileRepository.VISA_NUMBER, idDetail.getVisaNumber());
		profileUpdates.put(CustomerProfileRepository.VISA_EXPIRY, new Date(idDetail.getVisaExpiry()));
	}

	private void addResidentDetails(IdDetail idDetail, Map<String, Object> profileUpdates) {
		profileUpdates.put(CustomerProfileRepository.RESIDENT_ID, idDetail.getIdNumber());
		profileUpdates.put(CustomerProfileRepository.RESIDENT_ID_TYPE, idDetail.getIdType());
	}

	private void profileUpdates(Map<String, Object> profileUpdates, IdDetail idDetail) {

		if (ResidentIdType.QID.equals(idDetail.getIdType())) {
			addResidentDetails(idDetail, profileUpdates);
		} else if (ResidentIdType.GCCID.equals(idDetail.getIdType())) {
			addResidentDetails(idDetail, profileUpdates);
		} else if (ResidentIdType.PASSPORT.equals(idDetail.getIdType())) {
			addResidentDetails(idDetail, profileUpdates);
			profileUpdates.put(CustomerProfileRepository.PASSPORT_NUM, idDetail.getIdNumber());
			profileUpdates.put(CustomerProfileRepository.PASSPORT_EXPIRY_DATE, new Date(idDetail.getIdExpiry()));
			if (idDetail.getVisaNumber() != null)
				addVisaDetails(idDetail, profileUpdates);
		} else if (ResidentIdType.VISA.equals(idDetail.getIdType())) {
			addVisaDetails(idDetail, profileUpdates);
		}
	}

	@Override
	public String getAgentModule() {
		return "view_and_approve_customer_kyc_requests_tickets";
	}

}
