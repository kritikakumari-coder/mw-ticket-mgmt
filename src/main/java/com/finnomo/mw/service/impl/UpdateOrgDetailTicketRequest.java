package com.finnomo.mw.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.enums.ChargedOnType;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Address;
import com.finnomo.mw.core.model.Address.AddressTypeEnum;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.CustomerKyc;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerRFIFields.RFIField;
import com.finnomo.mw.core.model.OrganizationDetails;
import com.finnomo.mw.core.model.SignatoryModel;
import com.finnomo.mw.core.model.SignatoryModel.SignatoryUserType;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.AddressRepository;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerKycRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.core.repo.SignatoryModelRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.CustomerAddressDTO;
import com.finnomo.mw.dto.MerchantCoreMasterData;
import com.finnomo.mw.dto.OrgCC;
import com.finnomo.mw.dto.OrgUpdateDetailDto;
import com.finnomo.mw.dto.OrgUpdateRequestDto;
import com.finnomo.mw.dto.OrganisationServiceChargeDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SignatoryUpdateModel;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.AddressUserType;
import com.finnomo.mw.model.OrgCommission;
import com.finnomo.mw.mw.repo.OrgCommissionRepository;
import com.finnomo.mw.service.AmlCallService;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.DateUtility;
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

	@Autowired
	private ImageService imageService;

	@Autowired
	private RfiService rfiService;

	@Autowired
	private SignatoryModelRepository signatoryModelRepository;

	@Autowired
	private OrgCommissionRepository orgCommissionRepository;

	@Autowired
	private CustomerKycRepository customerKycRepository;
	
	@Autowired
	private CompareDataService compareData;
	
	@Autowired
	private CoreTicketService coreTicketService;
	
	@Autowired
	private AgentDetailRepository agentDetailRepository;

	@Autowired
	private AmlCallService amlCallService;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		if (!ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
			log.info("status is not success, so returning back");
			return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
		}
		AgentDetail currAdminAgent = null;
		boolean isAdminAgentUpdated = false;
		log.info("approves status is success");
		Long customerId = getCustomerId(agentActionDto);
		ValidatorUtility.isNotNull(customerId, ResponseCodeConstants.INVALID_REQUEST_CODE);
		log.info("taking action for ticket: {}, customerId: {}", agentActionDto.getTicketId(), customerId);

		OrganizationDetails orgDetails = organizationDetailsRepository.findByOrgId(customerId);
		ValidatorUtility.isNotNull(orgDetails, ResponseCodeConstants.NO_ACTIVE_CUSTOMER_FOUND_CODE);

		CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(customerId);
		ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_ACTIVE_CUSTOMER_FOUND_CODE);

		log.info("checking ticket Data");
		String ticketData = agentActionDto.getTicket().getTicketData();
		ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

		OrgUpdateDetailDto orgUpdateDetailDto = Utility.getObjectFromTicketData(ticketData, OrgUpdateDetailDto.class);
		updateTicketData(request, agentActionDto);
		OrgUpdateRequestDto updateDetails = orgUpdateDetailDto.getUpdateDetails();
		List<OrganisationServiceChargeDTO> orgServiceCharge = orgUpdateDetailDto.getOrganisationServiceCharge();
		MerchantCoreMasterData masterData = MerchantCoreMasterData.builder().build();
		List<SignatoryUpdateModel> shareholders = orgUpdateDetailDto.getShareholders();
		boolean callSignatoryShareholderAmlCheck = false;


		if (CollectionUtils.isNotEmpty(orgUpdateDetailDto.getImageIds())) {
			log.info("mapping imageIds");
			imageService.saveCustomerImages(customerId, orgUpdateDetailDto.getImageIds());
		}

		if (Boolean.TRUE.equals(updateDetails.getIsRfiRequired())) {
			log.info("updating rfi for org: {}", customerId);
			updateRfiForOrg(request, orgUpdateDetailDto, customerId);
			log.info("updated rfi for org: {}", customerId);
		}

		log.info("updating rfi for signatories: {}", customerId);
		updateRfiForSignatories(request, orgUpdateDetailDto);
		log.info("updated rfi for signatories: {}", customerId);

		if (updateDetails != null) {
			log.info("updating org Details");
			NonNullBeanUtil.copyProperties(updateDetails, orgDetails);
			if (updateDetails.getEstDate() != null)
				orgDetails
						.setDateOfEst(DateUtility.getDateFromLong(updateDetails.getEstDate(), DateUtility.DD_MM_YYYY));
			
			if(StringUtils.isNotBlank(updateDetails.getAdminAgentEmail())) {
				log.info("updated AdminAgent for org: {} started", orgDetails.getOrgId());
				currAdminAgent = agentDetailRepository.findAdminAgent(customerId);
				isAdminAgentUpdated = updateAdminAgent(masterData,orgDetails,updateDetails.getAdminAgentEmail());
				log.info("updated AdminAgent for org: {} completed", orgDetails.getOrgId());

			}
			if(CollectionUtils.isNotEmpty(updateDetails.getCcList()))
			{
				log.info("setting primary cc details in orgDetails");
				Optional<OrgCC> primaryCC = updateDetails.getCcList().stream()
						.filter(orgCC -> Boolean.TRUE.equals(orgCC.getIsPrimary())) 
						.findFirst();
				orgDetails.setCcEstablishmentNumber(primaryCC.get().getCcNo());
				orgDetails.setCcExpiry(primaryCC.get().getCcExpiry());
				log.info("primary cc details set.");
			}
			
			masterData.setOrganizationDetails(orgDetails);
		}

		if (orgUpdateDetailDto.getAddressOfEst() != null) {
			Address address = addressRepository.findFirstByCustomerIdAndCustomerAddressTypeAndUserType(customerId,
					AddressTypeEnum.PRIMARY, AddressUserType.ORGANIZATION);
			if (address == null)
				address = Address.builder().customerId(customerId).addressType(AddressTypeEnum.PRIMARY)
						.userType(AddressUserType.ORGANIZATION).build();

			log.info("updating primary address");
			updateAddressFields(orgUpdateDetailDto.getAddressOfEst(), address);
			masterData.addOrgAddress(address);
		}

		if (orgUpdateDetailDto.getAddressOfHq() != null) {
			Address address = addressRepository.findFirstByCustomerIdAndCustomerAddressTypeAndUserType(customerId,
					AddressTypeEnum.SECONDARY, AddressUserType.ORGANIZATION);
			if (address == null)
				address = Address.builder().customerId(customerId).addressType(AddressTypeEnum.SECONDARY)
						.userType(AddressUserType.ORGANIZATION).build();

			log.info("updating secondary address");
			updateAddressFields(orgUpdateDetailDto.getAddressOfHq(), address);
			masterData.addOrgAddress(address);
		}
		
		if (orgUpdateDetailDto.getCardDeliveryAddress() != null) {
			Address address = addressRepository.findFirstByCustomerIdAndCustomerAddressTypeAndUserType(customerId,
					AddressTypeEnum.DELIVERY, AddressUserType.ORGANIZATION);
			if (address == null)
				address = Address.builder().customerId(customerId).addressType(AddressTypeEnum.DELIVERY)
						.userType(AddressUserType.ORGANIZATION).build();

			log.info("updating secondary address");
			updateAddressFields(orgUpdateDetailDto.getCardDeliveryAddress(), address);
			masterData.addOrgAddress(address);
		}


		List<SignatoryUpdateModel> signatories = orgUpdateDetailDto.getSignatories();
		if (CollectionUtils.isNotEmpty(signatories)) {
			log.info("updating signatory");
			for (SignatoryUpdateModel signatory : signatories) {
				if (signatory.getAuthSignId() == null) {
					log.info("New signatory will be added");
					callSignatoryShareholderAmlCheck = true;
				}
				createSignatoryModel(signatory, masterData, customerId, SignatoryUserType.SIGNATORY);
			}
		}

		SignatoryUpdateModel powerOfAttorney = orgUpdateDetailDto.getPowerOfAttorney();
		if (powerOfAttorney != null) {
			log.info("updating POWER_OF_ATTORNEY");
			createSignatoryModel(powerOfAttorney, masterData, customerId, SignatoryUserType.POWER_OF_ATTORNEY);
		}

		updateCustomerProfile(orgUpdateDetailDto, customerProfile, masterData);
		
		updateCrDetailsInKyc(customerId, orgUpdateDetailDto, masterData);
		
		if (CollectionUtils.isNotEmpty(orgServiceCharge))
			updateOrgServiceCharge(orgServiceCharge, customerId, masterData);
		
		if (CollectionUtils.isNotEmpty(shareholders)) {
			log.info("updating shareholders");
			for (SignatoryUpdateModel shareholder : shareholders) {
				if (shareholder.getAuthSignId() == null) {
					log.info("New shareholder will be added");
					callSignatoryShareholderAmlCheck = true;
				}
				createSignatoryModel(shareholder, masterData, customerId, SignatoryUserType.SHAREHOLDER);
			}
		}
		
		MerchantCoreMasterData response = webClient.saveCore(CoreConstants.SAVE_MERCHANT, masterData, MerchantCoreMasterData.class);
		if(currAdminAgent!=null && isAdminAgentUpdated) {
			log.info("update current admin agent");
			currAdminAgent.setIsAdmin(Boolean.FALSE);
			agentDetailRepository.save(currAdminAgent);
		}

		//wps pdd changes
		log.info("going for m2p call.");
		List<OrgCC> orgCCListToUpdate;
		List<OrgCC> existingOrgCCList;
		if(CollectionUtils.isNotEmpty(updateDetails.getCcList()))
		{
			orgCCListToUpdate=updateDetails.getCcList();
			existingOrgCCList=updateDetails.getExistingCcList();
			log.info("orgCCListToUpdate : {} ---existingOrgCCList  : {}",orgCCListToUpdate,existingOrgCCList);
			log.info("going to save update CC list.");
			ResponseDTO updateAndSaveCCResp = webClient.updateAndSaveCC(orgCCListToUpdate,existingOrgCCList);
			log.info("updateAndSaveCCResp : {}",updateAndSaveCCResp);
			if(updateAndSaveCCResp==null || ResponseCodeConstants.SUCCESS_CODE!=updateAndSaveCCResp.getStatusCode())
			{
				log.info("unable to updateAndSaveCC.");
				return updateAndSaveCCResp;
			}
			log.info("CCs updated successfully.");
			for(OrgCC orgCC : orgCCListToUpdate)
			{
				if(orgCC.getId()==null)
				{
					log.info("its a new CC.");
					webClient.manualWpsSubmit(request,orgCC);
				}
			}
			log.info("going to call registration to check and update entities at m2p.");
			webClient.checkAndUpdateM2PEntities(request,orgDetails.getOrgId());
		}

		amlCallForSignatoryShareHolderAddition(response,request, callSignatoryShareholderAmlCheck, orgDetails.getOrgId());

		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
	}
	
	public void updateTicketData(HttpServletRequest request, AgentActionDto agentActionDto) {
		ResponseDTO comparisonResponse = compareData.getComparisonData(request,
				String.valueOf(agentActionDto.getTicketId()));
		Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
		String ticketData = Utility.getString(comparisonResponse.getData());
		Ticket updateData = new Ticket();
		updateData.setTicketId(ticket.getTicketId());
		updateData.setTechUserId(Utility.getAgentId(request));
		updateData.setIsAttachment(true);
		updateData.setTicketData(Utility.encrypt(ticketData));
		coreTicketService.updateTicket(updateData);
	}

	private void updateRfiForOrg(HttpServletRequest request, OrgUpdateDetailDto orgUpdateDetailDto, Long customerid) {
		Map<RFIField, String> map = new HashMap<>();
		OrgUpdateRequestDto updateDetails = orgUpdateDetailDto.getUpdateDetails();
		if (updateDetails.getEstDate() != null) {
			map.put(RFIField.RFI_DATEOF_EST,
					DateUtility.getDateFromLong(updateDetails.getEstDate(), DateUtility.DD_MM_YYYY));
		}
		if (updateDetails.getEstRemarks() != null)
			map.put(RFIField.RFI_EST_REMARKS, updateDetails.getEstRemarks());
		if (updateDetails.getOverseasBranch() != null)
			map.put(RFIField.RFI_OVERSEASBRANCH, updateDetails.getOverseasBranch());
		if (updateDetails.getPaDeclaration() != null)
			map.put(RFIField.RFI_PADECLARATION, updateDetails.getPaDeclaration());
		if (updateDetails.getPlaceOfEst() != null)
			map.put(RFIField.RFI_PLACEOF_EST, updateDetails.getPlaceOfEst());

		if (MapUtils.isNotEmpty(map)) {
			log.info("updating rfi since map is not empty, size: {}", map.size());
			rfiService.updateRfi(request, customerid, map, ActionType.ORGANIZATIONONBOARD);
		}
	}

	private void updateRfiForSignatories(HttpServletRequest request, OrgUpdateDetailDto orgUpdateDetailDto) {
		List<SignatoryUpdateModel> signatories = orgUpdateDetailDto.getSignatories();
		if (CollectionUtils.isNotEmpty(signatories)) {
			for (SignatoryUpdateModel signatoryUpdateModel : signatories) {
				if (signatoryUpdateModel.getAuthSignId() == null
						|| !Boolean.TRUE.equals(signatoryUpdateModel.getIsRfiRequired()))
					continue;
				Map<RFIField, String> map = new HashMap<>();
				updateRfiFieldsForSignatory(signatoryUpdateModel, map);
				if (MapUtils.isNotEmpty(map)) {
					log.info("updating rfi for signatory id: {}", signatoryUpdateModel.getAuthSignId());
					rfiService.updateRfi(request, signatoryUpdateModel.getAuthSignId(), map, null);
				}
			}

		}

		if (orgUpdateDetailDto.getPowerOfAttorney() != null) {
			SignatoryUpdateModel signatoryUpdateModel = orgUpdateDetailDto.getPowerOfAttorney();
			if (signatoryUpdateModel.getAuthSignId() == null
					|| !Boolean.TRUE.equals(signatoryUpdateModel.getIsRfiRequired()))
				return;
			Map<RFIField, String> map = new HashMap<>();
			updateRfiFieldsForSignatory(signatoryUpdateModel, map);
			if (MapUtils.isNotEmpty(map)) {
				log.info("updating rfi for signatory id: {}", signatoryUpdateModel.getAuthSignId());
				rfiService.updateRfi(request, signatoryUpdateModel.getAuthSignId(), map, null);
			}
		}
	}

	private void updateRfiFieldsForSignatory(SignatoryUpdateModel signatoryUpdateModel, Map<RFIField, String> map) {
		if (signatoryUpdateModel.getOtherName() != null) {
			map.put(RFIField.RFI_ADDITIONALNAMES, signatoryUpdateModel.getOtherName());
			map.put(RFIField.RFI_OTHERNAME, signatoryUpdateModel.getOtherName());
		}
		if (signatoryUpdateModel.getCountryOfBirth() != null)
			map.put(RFIField.RFI_COUNTRYOFBIRTH, signatoryUpdateModel.getCountryOfBirth());
		if (signatoryUpdateModel.getCountryOfStudy() != null)
			map.put(RFIField.RFI_COUNTRYOFSTUDY, signatoryUpdateModel.getCountryOfStudy());
		if (signatoryUpdateModel.getCountryOfResidence() != null)
			map.put(RFIField.RFI_COUNTRYOFRESIDENCE, signatoryUpdateModel.getCountryOfResidence());
		if (signatoryUpdateModel.getProfession() != null)
			map.put(RFIField.RFI_PROFESSION, signatoryUpdateModel.getProfession());
		if (signatoryUpdateModel.getCurrentAddress() != null) {
			CustomerAddressDTO address = signatoryUpdateModel.getCurrentAddress();
			if (address.getZoneNumber() != null)
				map.put(RFIField.RFI_ADDR_ZONENUMBER, address.getZoneNumber());
			if (address.getCustomerBuildingName() != null)
				map.put(RFIField.RFI_ADDR_BUILDINGNUMBER, address.getCustomerBuildingName());
			if (address.getCustomerStreet() != null)
				map.put(RFIField.RFI_ADDR_STREETNUMBER, address.getCustomerStreet());
			if (address.getUnitNumber() != null)
				map.put(RFIField.RFI_ADDR_UNITNUMBER, address.getUnitNumber());
		}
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
			profile.setIsBiometricPopUp(ObjectUtils.defaultIfNull(updateDetails.getIsBiometricPopUp(), profile.getIsBiometricPopUp()));
			if (orgUpdateDetailDto.getAddressOfHq() != null) {
				profile.setLongitude(StringUtils.defaultIfBlank(orgUpdateDetailDto.getAddressOfHq().getLongitude()
						, profile.getLongitude()));
				profile.setLatitude(StringUtils.defaultIfBlank(orgUpdateDetailDto.getAddressOfHq().getLatitude()
						, profile.getLatitude()));
			}

			masterData.setCustomerProfile(profile);
		}
	}

	private void createSignatoryModel(SignatoryUpdateModel signatory, MerchantCoreMasterData masterData,
			Long customerId, SignatoryUserType userType) {

		SignatoryModel signatoryModel = validateSignatory(signatory.getAuthSignId(),userType);
		if (signatoryModel == null) {
			log.info("No signatoryModel exist for id: {}", signatory.getAuthSignId());
			return;
		}

		NonNullBeanUtil.copyProperties(signatory, signatoryModel);

		signatoryModel.setUserType(userType);
		if (!CollectionUtils.isEmpty(signatory.getSignatoryImageIds()))
			signatoryModel.setImageIds(signatory.getSignatoryImageIds());

		if (signatory.getCurrentAddress() != null) {
			signatoryModel.addAddress(
					updateSignatoryAddress(customerId, signatory.getAuthSignId(), signatory.getCurrentAddress(),
							AddressTypeEnum.SECONDARY, AddressUserType.valueOf(userType.name())));
		}
		if (signatory.getPermanentAddress() != null) {
			signatoryModel.addAddress(
					updateSignatoryAddress(customerId, signatory.getAuthSignId(), signatory.getPermanentAddress(),
							AddressTypeEnum.PRIMARY, AddressUserType.valueOf(userType.name())));
		}

		if (signatory.getIdDetails() != null) {
			signatoryModel.setIdType(signatory.getIdDetails().getIdType());
			signatoryModel.setIdNumber(signatory.getIdDetails().getIdNumber());
			signatoryModel.setVisaNumber(StringUtils.defaultIfBlank(signatory.getIdDetails().getVisaNumber(),
					signatoryModel.getVisaNumber()));
			if (signatory.getIdDetails().getVisaExpiry() != null
					&& DateUtility.isLongDateValid(signatory.getIdDetails().getVisaExpiry()))
				signatoryModel
						.setVisaExpiry(DateUtility.getTimestampFromLong(signatory.getIdDetails().getVisaExpiry()));
			if (DateUtility.isLongDateValid(signatory.getIdDetails().getIdExpiry()))
				signatoryModel.setIdExpiry(DateUtility.getTimestampFromLong(signatory.getIdDetails().getIdExpiry()));

		}

		if (signatory.getDob() != null && DateUtility.isLongDateValid(signatory.getDob()))
			signatoryModel.setDob(DateUtility.getTimestampFromLong(signatory.getDob()));

		masterData.addSignatory(signatoryModel);

	}

	private Address updateSignatoryAddress(Long customerId, Long signatoryId, CustomerAddressDTO addressDTO,
			AddressTypeEnum addressType, AddressUserType userType) {
		Address address = validateAddress(signatoryId, addressType, userType, customerId);

		if (address == null)
			address = Address.builder().customerId(customerId).addressType(addressType).userType(userType)
					.signatoryId(signatoryId).build();
		updateAddressFields(addressDTO, address);
		return address;

	}

	@Override
	public String getAgentModule() {
		return "org_update_profile";
	}

	private void updateAddressFields(CustomerAddressDTO addressOrg, Address address) {
		address.setCity(StringUtils.defaultIfBlank(addressOrg.getCustomerTown(), address.getCity()));
		address.setHouseNo(StringUtils.defaultIfBlank(addressOrg.getCustomerBuildingName(), address.getHouseNo()));
		address.setPinCode(StringUtils.defaultIfBlank(addressOrg.getCustomerPinCode(), address.getPinCode()));
		address.setTown(StringUtils.defaultIfBlank(addressOrg.getCustomerTown(), address.getCity()));
		address.setZoneNumber(StringUtils.defaultIfBlank(addressOrg.getZoneNumber(), address.getZoneNumber()));
		address.setStreetNumber(StringUtils.defaultIfBlank(addressOrg.getCustomerStreet(), address.getStreetNumber()));
		address.setUnitNumber(StringUtils.defaultIfBlank(addressOrg.getUnitNumber(), address.getUnitNumber()));
		address.setCountry(StringUtils.defaultIfBlank(addressOrg.getCountry(), address.getCountry()));
		address.setBuildingNumber(
				StringUtils.defaultIfBlank(addressOrg.getBuildingNumber(), address.getBuildingNumber()));

	}

	private void updateOrgServiceCharge(List<OrganisationServiceChargeDTO> orgServiceCharge, Long customerId,
			MerchantCoreMasterData masterData) {
		List<OrgCommission> serviceCharge = orgCommissionRepository.findAllByOrgCode(String.valueOf(customerId));
		if (!CollectionUtils.isEmpty(serviceCharge)) {
			for (OrgCommission orgCharge : serviceCharge) {
				try {
					orgCommissionRepository.delete(orgCharge.getId());
				} catch (Exception e) {
					log.error("failed to delete existing serviceCharge , reason :  {}", e.getLocalizedMessage());
				}
			}

		}

		List<OrgCommission> updatedServiceCharge = orgServiceCharge.stream().map(orgServiceChargeDTO ->

		OrgCommission.builder().orgCode(String.valueOf(customerId)).slabStart(orgServiceChargeDTO.getStartRange())
				.slabEnd(orgServiceChargeDTO.getEndRange()).commissionValue(orgServiceChargeDTO.getVodafoneComm())
				.commissionType(orgServiceChargeDTO.getCommisionType())
				.dateTimeOfLastUpdate(DateUtility.getCurrentTimeStamp())
				.txnType(orgServiceChargeDTO.getTxnType())
				.commissionSource(
						orgServiceChargeDTO.getCommissionSource() != null ? orgServiceChargeDTO.getCommissionSource()
								: "MERCHANT")
				.commissionValueFlat(orgServiceChargeDTO.getVodafoneCommFlat())
				.merchantCommissionValue(orgServiceChargeDTO.getMerchantCommissionValue())
				.merchantCommissionValueFlat(orgServiceChargeDTO.getMerchantCommissionValueFlat())
				.txnSubType(orgServiceChargeDTO.getTxnSubType())
				.chargedOn(orgServiceChargeDTO.getChargedOn()==null? ChargedOnType.TRANSACTION_AMOUNT : orgServiceChargeDTO.getChargedOn())
				.commissionSource(orgServiceChargeDTO.getCommissionSource()).build()

		).collect(Collectors.toList());
		masterData.setOrgServiceCharge(updatedServiceCharge);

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
	private boolean updateAdminAgent(MerchantCoreMasterData masterData, OrganizationDetails orgDetails,String email) {
		AgentDetail agent = agentDetailRepository.findFirstByOrganisationIdAndEmailId(orgDetails.getOrgId(), email);
		if(agent==null) {
			log.info("invalid email: {}", email);
		}
		else if(Boolean.FALSE.equals(agent.getIsAdmin())){
			orgDetails.setAgentMobileNumber(agent.getMobile());
			agent.setIsAdmin(Boolean.TRUE);
			masterData.setAgentDetail(agent);
			return true;
		}
		return false;

	}
	private SignatoryModel validateSignatory(Long authSignId, SignatoryUserType userType) {

		if (authSignId == null) {
			return SignatoryModel.builder().build();
		}
		return signatoryModelRepository.findById(authSignId);

	}

	private Address validateAddress(Long signatoryId, AddressTypeEnum addressType, AddressUserType userType,
			Long customerId) {
		Address address = (signatoryId != null)
				? addressRepository.findFirstBySignatoryIdAndCustomerAddressTypeAndUserType(signatoryId,addressType, userType)
						: null;

		if (address == null) {
			address = Address.builder().customerId(customerId).addressType(addressType).signatoryId(signatoryId)
					.userType(userType).build();
		}

		return address;
	}

	private void amlCallForSignatoryShareHolderAddition(MerchantCoreMasterData response, HttpServletRequest request, boolean callShareholderAmlCheck, Long customerId) {
		if (callShareholderAmlCheck && response!=null) {
			Long requestId = Utility.getRequestId(request);
			log.info("AML call for added shareholders for organization : {}",customerId);
			amlCallService.sendStatusChangeAmlNotification(request, requestId, customerId, ApplicationConstants.SIGNATORY_SHAREHOLDER_ADDITION);
		}

	}

}
