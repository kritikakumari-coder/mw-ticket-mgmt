package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Address;
import com.finnomo.mw.core.model.Address.AddressTypeEnum;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.repo.AddressRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.OrgUpdateDetailDto;
import com.finnomo.mw.dto.OrgUpdateRequestDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.NonNullBeanUtil;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UpdateOrgDetailTicketRequest implements TicketRequest {

	@Autowired
	private OrganizationDetailsRepository organizationDetailsRepository;

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private WebClientUtility webClient;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		log.info("approves status is success");
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("taking action for ticket: {}, customerId: {}", agentActionDto.getTicketId(), customerId);

		OrganizationDetails orgDetails = organizationDetailsRepository.findByOrgId(customerId);
		ValidatorUtility.isNotNull(orgDetails, ResponseCodeConstants.NO_ACTIVE_CUSTOMER_FOUND_CODE);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_ACTIVE_CUSTOMER_FOUND_CODE);

		log.info("checking ticket Data");
		ValidatorUtility.isNotNull(agentActionDto.getTicket().getTicketData(), ResponseCodeConstants.EXCEPTION_CODE);

		OrgUpdateDetailDto orgUpdateDetailDto = Utility
				.getObjectFromTicketData(agentActionDto.getTicket().getTicketData(), OrgUpdateDetailDto.class);

		OrgUpdateRequestDto updateDetails = orgUpdateDetailDto.getUpdateDetails();
		MerchantCoreMasterData masterData = MerchantCoreMasterData.builder().build();

		if (updateDetails != null) {
			log.info("updating org Details");
			NonNullBeanUtil.copyProperties(updateDetails, orgDetails);
			masterData.setOrganizationDetails(orgDetails);
		}

		if (orgUpdateDetailDto.getAddressOfEst() != null) {
			Address address = addressRepository.findByCustomerIdAndAddressType(customerId, AddressTypeEnum.PRIMARY);
			if (address != null) {
				log.info("updating primary address");
				NonNullBeanUtil.copyProperties(orgUpdateDetailDto.getAddressOfEst(), address);
				masterData.addOrgAddress(address);
			}
		}

		if (orgUpdateDetailDto.getAddressOfHq() != null) {
			Address address = addressRepository.findByCustomerIdAndAddressType(customerId, AddressTypeEnum.SECONDARY);
			if (address != null) {
				log.info("updating secondary address");
				NonNullBeanUtil.copyProperties(orgUpdateDetailDto.getAddressOfEst(), address);
				masterData.addOrgAddress(address);
			}
		}

		updateCustomerProfile(orgUpdateDetailDto, customerProfile, masterData);

		webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}

	private void updateCustomerProfile(OrgUpdateDetailDto orgUpdateDetailDto, CustomerProfile profile,
			MerchantCoreMasterData masterData) {

		OrgUpdateRequestDto updateDetails = orgUpdateDetailDto.getUpdateDetails();
		if (updateDetails != null) {
			if (StringUtils.isNotBlank(updateDetails.getOrgName()))
				profile.setFirstName(updateDetails.getOrgName());
			if (StringUtils.isNotBlank(updateDetails.getAgentCode()))
				profile.setAgentCode(updateDetails.getAgentCode());
			if (StringUtils.isNotBlank(updateDetails.getLongitude()))
				profile.setLongitude(updateDetails.getLongitude());
			if (StringUtils.isNotBlank(updateDetails.getLatitude()))
				profile.setLatitude(updateDetails.getLatitude());
			if (StringUtils.isNotBlank(updateDetails.getAppLanguage()))
				profile.setAppLanguage(updateDetails.getAppLanguage());
			if (updateDetails.getIsTxnEmailNotificationEnabled() != null)
				profile.setIsTxnEmailNotificationEnabled(updateDetails.getIsTxnEmailNotificationEnabled());
			if (updateDetails.getIsNotificationEnabled() != null)
				profile.setIsNotificationEnabled(updateDetails.getIsNotificationEnabled());
			masterData.setCustomerProfile(profile);
		}
	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

}
