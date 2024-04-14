package com.finnomo.mw.service.impl;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerKyc.KycStatus;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.OrgUpdateDetailDto;
import com.finnomo.mw.dto.OrgUpdateRequestDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
import com.finnomo.mw.utility.NonNullBeanUtil;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MerchantCRExpiryUpdateTicketRequest implements TicketRequest {

	@Autowired
	private OrganizationDetailsRepository organizationDetailsRepository;

	@Autowired
	private WebClientUtility webClient;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private ImageService imageService;

	@Autowired
	private CustomerKycRepository customerKycRepository;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		log.info("approves status is success");
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("taking action for ticket: {}, customerId: {}", agentActionDto.getTicketId(), customerId);

		OrganizationDetails orgDetails = organizationDetailsRepository.findByOrgId(customerId);
		ValidatorUtility.isNotNull(orgDetails, ResponseCodeConstants.NO_ACTIVE_CUSTOMER_FOUND_CODE);

		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so marking kyc status as failure and is enabled as false");
			MerchantCoreMasterData masterData = MerchantCoreMasterData.builder().build();
			updateFailureKycStatus(customerId, masterData);
			webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}

		log.info("checking ticket Data");
		String ticketData = agentActionDto.getTicket().getTicketData();
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

		OrgUpdateDetailDto orgUpdateDetailDto = Utility.getObjectFromTicketData(ticketData, OrgUpdateDetailDto.class);

		OrgUpdateRequestDto updateDetails = orgUpdateDetailDto.getUpdateDetails();
		MerchantCoreMasterData masterData = MerchantCoreMasterData.builder().build();

		if (CollectionUtils.isNotEmpty(orgUpdateDetailDto.getImageIds())) {
			log.info("mapping imageIds");
			imageService.saveCustomerImages(customerId, orgUpdateDetailDto.getImageIds());
		}

		if (updateDetails != null) {
			log.info("updating org Details");
			NonNullBeanUtil.copyProperties(updateDetails, orgDetails);
			if (updateDetails.getEstDate() != null)
				orgDetails
						.setDateOfEst(DateUtility.getDateFromLong(updateDetails.getEstDate(), DateUtility.DD_MM_YYYY));
			masterData.setOrganizationDetails(orgDetails);
		}

		updateCrDetailsInKyc(customerId, orgUpdateDetailDto, masterData);

		webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	private void updateFailureKycStatus(Long customerId, MerchantCoreMasterData masterData) {
		log.info("updateFailureKycStatus for customerId: {}", customerId);
		CustomerKyc customerKyc = customerKycRepository
				.findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, true);
		if (customerKyc == null) {
			log.info("no Kyc for customerId: {}", customerId);
			return;
		}
		customerKyc.setKycStatus(KycStatus.FAILURE);
		customerKyc.setIsEnabled(Boolean.FALSE);
		masterData.setCustomerKyc(customerKyc);

	}

	@Override
	public String getAgentModule() {
		return "org_resubmit_kyc";
	}

	private void updateCrDetailsInKyc(Long customerId, OrgUpdateDetailDto orgUpdateDetailDto,
			MerchantCoreMasterData masterData) {
		log.info("updateCRDetails for customerId: {}", customerId);
		if (orgUpdateDetailDto.getUpdateDetails() == null)
			return;
		OrgUpdateRequestDto updateDetails = orgUpdateDetailDto.getUpdateDetails();
		if (StringUtils.isNotBlank(updateDetails.getCrNo()) && StringUtils.isNotBlank(updateDetails.getCrExpiry())) {
			try {
				log.info("Both CR no and CR expiry is present: {}", updateDetails.getCrNo(),
						updateDetails.getCrExpiry());
				CustomerKyc customerKyc = customerKycRepository
						.findFirstByCustomerIdAndIsEnabledOrderByCreationDateTimeDesc(customerId, true);
				if (customerKyc == null) {
					log.info("no Kyc for customerId: {}", customerId);
					return;
				}
				Date crExpiryDate = getDate(updateDetails.getCrExpiry());
				if (crExpiryDate == null) {
					log.info("invalid date format crExpiry: {}", updateDetails.getCrExpiry());
					return;
				}

				customerKyc.setResidentId(updateDetails.getCrNo());
				customerKyc.setRidExpiryDate(DateUtility.getSqlDateFromUtilDate(crExpiryDate));
				customerKyc.setKycStatus(KycStatus.SUCCESS);
				masterData.setCustomerKyc(customerKyc);
			} catch (Exception e) {
				
				log.error("error in updateCrDetails: {}, stackTrace: {}",e.getMessage());
				log.debug("error in updateCrDetails: {}, stackTrace: {}",ExceptionUtils.getStackTrace(e));
			}
		}

	}

	private Date getDate(String crExpiry) {
		int index = crExpiry.indexOf('-');
		if (index == 2)
			return DateUtility.getDateFromString(crExpiry, DateUtility.DD_MM_YYYY);
		else if (index == 4)
			return DateUtility.getDateFromString(crExpiry, DateUtility.YYYY_MM_DD);
		return null;
	}

}
