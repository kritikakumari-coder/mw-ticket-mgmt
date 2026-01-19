package com.finnomo.mw.service.impl;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.EngagementConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.core.repo.OrganizationDetailsRepository;
import com.finnomo.mw.core.repo.RolesAccessMappingRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.QueueDTO;
import com.finnomo.mw.dto.QueueDTO.NotificationChannels;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.model.MerchantFunctionality;
import com.finnomo.mw.mw.repo.MerchantFunctionalityRepository;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MerchantFunctionalityTicketRequest implements TicketRequest {

    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;

    @Autowired
    private RolesAccessMappingRepository rolesAccessMappingRepository;

    @Autowired
    private CustomerProfileRepository customerProfileRepository;

    @Autowired
    OrganizationDetailsRepository organizationDetailsRepo;

    @Autowired
    private AgentDetailRepository agentDetailRepo;

    @Autowired
    private MerchantFunctionalityRepository merchantFunctionalityRepository;

    @Autowired
    private Producer producer;

    @Value("${brand.name}")
    private String brandName;

    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        log.info("taking action on upgrade merchant functionality ticket");
        Long orgId = getCustomerId(agentActionDto);
        String agentId = Utility.getAgentId(request);
        ValidatorUtility.isNotNull(orgId, ResponseCodeConstants.INVALID_REQUEST_CODE);
        log.info("taking action for ticket: {}, orgId: {}", agentActionDto.getTicketId(), orgId);
        CustomerProfile customerProfile = customerProfileRepository.findByCustomerId(orgId);
        ValidatorUtility.isNotNull(customerProfile, ResponseCodeConstants.NO_DATA_FOUND_CODE);
        log.info("customer profile found for orgId: {}", orgId);

        log.info("checking ticket Data");
        String ticketData = agentActionDto.getTicket().getTicketData();
        ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

        @SuppressWarnings("unchecked")
        List<MerchantFunctionality> functionalities = Utility.getObjectFromTicketData(ticketData,
                List.class);
        log.info("functionalities: {}", functionalities);
        ValidatorUtility.isNotNull(functionalities, ResponseCodeConstants.NO_DATA_FOUND_CODE);
        String adminAgentEmail = agentDetailRepo.findAdminAgent(orgId).getEmail() == null
                ? customerProfile.getEmail()
                : agentDetailRepo.findAdminAgent(orgId).getEmail();
        log.info("Sending mail to admin agent email id:{}", adminAgentEmail);
        if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
            log.info("approvedStatus is Success");
            ResponseDTO updateFunctionalitiesResp = updateFunctionalities(orgId, functionalities,
                    Long.parseLong(agentId));
            if (ResponseCodeConstants.SUCCESS_CODE != updateFunctionalitiesResp.getStatusCode()) {
                return updateFunctionalitiesResp;
            }
            sendSuccessCommForUpdateFunctionality(111l,
                    functionalities.stream().map(MerchantFunctionality::getFunctionality).collect(Collectors.toList()),
                    customerProfile,
                    "approved", adminAgentEmail);
            return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
        } else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
            log.info("status is not success, so returning back");
            sendSuccessCommForUpdateFunctionality(111l,
                    functionalities.stream().map(MerchantFunctionality::getFunctionality).collect(Collectors.toList()),
                    customerProfile,
                    "rejected", adminAgentEmail);
            return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
        } else {
            return responseDTOBuilder.build(ResponseCodeConstants.INVALID_REQUEST_CODE);
        }
    }

    private ResponseDTO updateFunctionalities(Long orgId, List<MerchantFunctionality> functionalities, Long agentId) {
        try {
            log.info("deleting existing functionalities for orgId: {}", orgId);
            merchantFunctionalityRepository.deleteByOrgId(orgId);
            log.info("deleting existing functionalities for orgId: {} completed", orgId);
            functionalities.forEach(functionality -> {
                functionality.setOrgId(orgId);
                functionality.setUpdatedBy(agentId == null ? null : agentId.toString());
                functionality.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
                functionality.setUpdatedAt(Timestamp.valueOf(LocalDateTime.now()));
            });
            merchantFunctionalityRepository.saveAll(functionalities);
            log.info("Functionalities updated for orgId: {} due to auto-approval", orgId);
            return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
        } catch (Exception e) {
            log.error("Exception occurred while updating functionalities for orgId: {} : EXCEPTION",
                    orgId, ExceptionUtils.getStackTrace(e));
            return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
        }
    }

    private void sendSuccessCommForUpdateFunctionality(Long requestId, List<String> functionalities,
            CustomerProfile customerProfile, String ticketAction, String email) {

        try {
            log.info(ApplicationConstants.LOG_PREFIX + "sendSuccessCommForUpdateFunctionality started", requestId);

            Map<String, Object> payerMap = new HashMap<>();
            payerMap.put(EngagementConstants.ORGANIZATION_NAME, customerProfile.getFirstName());
            payerMap.put(EngagementConstants.MOBILE, customerProfile.getMobile());
            payerMap.put(EngagementConstants.BRAND_NAME, brandName);
            payerMap.put(EngagementConstants.CASH_IN, functionalities.contains("cashIn") ? "enable" : "disable");
            payerMap.put(EngagementConstants.CASH_OUT, functionalities.contains("cashOut") ? "enable" : "disable");
            payerMap.put(EngagementConstants.ORG_REG,
                    functionalities.contains("organizationRegistration") ? "enable" : "disable");
            payerMap.put(EngagementConstants.CUST_REG,
                    functionalities.contains("customerRegistration") ? "enable" : "disable");
            payerMap.put(EngagementConstants.ACTION, ticketAction);
            QueueDTO notification = QueueDTO.builder().email(email)
                    .lang(customerProfile.getAppLanguage() != null ? customerProfile.getAppLanguage() : "en")
                    .notificationChannel(NotificationChannels.EMAIL).additionalFields(payerMap)
                    .codeConstant(EngagementConstants.ORG_ACCESS_FUNCTIONALITY_STATUS_UPDATE).build();
            producer.sendEmailAndSmsToTopic(notification);
            notification.setNotificationChannel(NotificationChannels.MESSAGE);
            log.info("Notification queued in kafka");
        } catch (Exception e) {
            log.error("Error while putting notification in kafka : {}", e.getMessage());
        }
    }

    @Override
    public String getAgentModule() {
        return "org_update_profile";
    }

}
