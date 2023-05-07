package com.finnomo.mw.service.impl;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Address;
import com.finnomo.mw.core.model.Address.AddressTypeEnum;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerProfile.MerchantType;
import com.finnomo.mw.core.model.CustomerProfile.UserSubType;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.model.OrganizationDetails.OrganizationType;
import com.finnomo.mw.core.model.UserDetail;
import com.finnomo.mw.core.repo.AddressRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.core.repo.UserDetailRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.MerchantUpgradeDto;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.NonNullBeanUtil;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

/**
 * @author sagar.kalra
 */
@Service
@Slf4j
public class MerchantUpgradeTicketRequest implements TicketRequest {

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private OrganizationDetailsRepository organizationDetailsRepository;

	@Autowired
	private UserDetailRepository userDetailRepository;

	@Autowired
	private AddressRepository addressRepository;

	@Autowired
	private WebClientUtility webClient;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private Producer producer;

	@Value("${brand.name}")
	private String brandName;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.PROFILE_DOES_NOT_EXISTS);
		log.info("profile exists for customerId: {}", customerId);

		Map<String, Object> map = new HashMap<>();
		map.put(EngagementConstants.BRAND_NAME, brandName);
		map.put(EngagementConstants.MODULE, "Upgrade Merchant");
		QueueDTO queueDTO = QueueDTO.builder().customerId(customerId).codeConstant(EngagementConstants.UPGRADE_MERCHANT)
				.lang(customerProfile.getAppLanguage()).additionalFields(map).build();
		ResponseDTO responseDTO = null;

		if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
			queueDTO.setCodeConstant(EngagementConstants.UPGRADE_MERCHANT_FAILURE);
			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
			log.info("request rejected successfully for ticketId: {}", agentActionDto.getTicketId());

		} else if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {

			log.info("request is success for updating ");
			ValidatorUtility.isNotNull(agentActionDto.getTicket().getTicketData(),
					ResponseCodeConstants.INVALID_REQUEST_CODE);
			MerchantUpgradeDto merchantUpgradeDto = Utility
					.getObjectFromTicketData(agentActionDto.getTicket().getTicketData(), MerchantUpgradeDto.class);
			merchantUpgradeDto.setCustomerId(customerId);
			
			log.info("saving details after changing subType");
			webClient.saveCore(CoreConstants.MERCHANT_UPGRADE, merchantUpgradeDto);
			log.info("saved details after changing subType");

			responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		} else {
			log.info("approvedStatus is neither Success not Failure");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		producer.sendEmailAndSmsToTopic(queueDTO);

		return responseDTO;
	}

	@Override
	public String getAgentModule() {
		return "view_approve_merchant_functionality";
	}

}
