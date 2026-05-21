package com.finnomo.mw.service.impl;

import java.util.*;

import javax.servlet.http.HttpServletRequest;

import com.finnomo.mw.dto.*;
import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.AgentDetail;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.AgentDetailRepository;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.dto.RevertTicketDTO.ApprovalStatus;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.enums.TicketStatus;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.factory.AgentTypeFactory;
import com.finnomo.mw.factory.TicketRequestFactory;
import com.finnomo.mw.model.AgentAccessRights;
import com.finnomo.mw.mw.repo.AgentAccessRightsRepository;
import com.finnomo.mw.service.AgentType;
import com.finnomo.mw.service.CoreTicketService;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.service.UpdateTicketService;
import com.finnomo.mw.utility.CoreUtil;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

import static com.finnomo.mw.constants.EngagementConstants.MANUAL_ADJUSTMENT_ASSIGNMENT;

@Service
@Slf4j
public class UpdateTicketServiceImpl implements UpdateTicketService {

	@Autowired
	private CoreTicketService coreTicketService;

	@Autowired
	private TicketRequestFactory ticketRequestFactory;

	@Autowired
	private AgentLevelDataRepository agentLevelDataRepository;

	@Autowired
	private AgentTypeFactory agentTypeFactory;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private AgentAccessRightsRepository agentAccessRightsRepository;

	@Autowired
	private CoreUtil coreUtil;

	@Autowired
	private AgentDetailRepository agentDetailRepository;

	@Autowired
	AmlUpdateTicketRequest amlUpdateTicketRequest;

    @Autowired
    Producer producer;

	@Override
	public ResponseDTO updateTicket(HttpServletRequest request, AgentActionDto agentActionDto) {
		log.info("ticket id: {}", agentActionDto.getTicketId());
		try {
			Channel channel = Utility.getChannel(request);
			if (!Channel.WEB.equals(channel)) {
				log.info("Invalid Request Code");
				throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}

			Ticket ticket = coreTicketService.getTicket(agentActionDto.getTicketId());
			ValidatorUtility.isNotNull(ticket, ResponseCodeConstants.TICKET_NOT_FOUND);

			if (!ApplicationConstants.PENDING_STATUS.equalsIgnoreCase(ticket.getTicketStatus())) {
				log.info("ticket: {} is already completed", agentActionDto.getTicketId());
				// throw new ValidationException(ResponseCodeConstants.TICKET_ALREADY_CLOSED);
				return responseDTOBuilder.build(ResponseCodeConstants.TICKET_ALREADY_CLOSED);
			}

			log.info("ticket is valid");
			agentActionDto.setTicket(ticket);

			log.info("ticketId: {}, Ticket Category: {} ", agentActionDto.getTicketId(), ticket.getTicketCategory());
			BORequestType requestType = null;
			try {
				requestType = EnumUtils.getEnum(BORequestType.class, ticket.getTicketCategory().toUpperCase());
			} catch (Exception e) {
				log.info("invalid Ticket Category: {}", ticket.getTicketCategory());
				throw new ValidationException(ResponseCodeConstants.INVALID_TICKET_CATEGORY);
			}
			log.info(" Ticket category for :  {} ", requestType);
			List<BORequestType> qcbTicketList = Arrays.asList(BORequestType.QCB_DELINK_ACCOUNT,
					BORequestType.CUSTOMER_DEREGISTRATION, BORequestType.QCB_CLAIM_ACCOUNT,
					BORequestType.TECHNICAL_REGISTRATION, BORequestType.CUSTOMER_UPDATION, BORequestType.STORE_CREATION,
					BORequestType.STORE_DELETION, BORequestType.STORE_UPDATION);

			if (qcbTicketList
					.contains(EnumUtils.getEnum(BORequestType.class, ticket.getTicketCategory().toUpperCase()))) {
				requestType = BORequestType.QCB_TECH_TICKET;
			}

			// if (requestType.equals(BORequestType.REGISTRATION)
			// && agentActionDto.getModuleName() != null
			// && BORequestType.UPDATE_KYC.equals(agentActionDto.getModuleName())) {
			// requestType = BORequestType.UPDATE_KYC;
			// log.info("Updating request type for update kyc");
			// }

			TicketRequest ticketRequest = ticketRequestFactory.getInstance(requestType);
			log.info(" Ticket Request for :  {} ", ticketRequest);
			String module = BORequestType.PERIODIC_REJECTED_TRANSFER.name().equalsIgnoreCase(
					ticket.getTicketCategory().toUpperCase()) ? ticket.getModuleName() : ticketRequest.getAgentModule();
			log.info("Module name :  {} ", module);

			ValidatorUtility.isNotNull(ticketRequest, ResponseCodeConstants.INVALID_TICKET_CATEGORY);
			String agentId = Utility.getAgentId(request);
			ValidatorUtility.isNotNull(agentId, ResponseCodeConstants.INVALID_AGENT_ID);

			AgentDetail agentDetail = agentDetailRepository.findByAgentId(Long.valueOf(agentId));
			ValidatorUtility.isNotNull(agentDetail, ResponseCodeConstants.INVALID_AGENT_DETAILS);
			log.info("agentDetails found for agentId: {}", agentId);
			AgentAccessRights agentAccessRights = null;
			if (module.contains(ApplicationConstants.COMMA)) {
				log.debug("Multiple modules detected as : {}", module);
				List<String> agentModuleList = Arrays.asList(module.split(ApplicationConstants.COMMA));
				List<AgentAccessRights> rights = agentAccessRightsRepository
						.findFirstByModuleInIgnoreCaseAndUserId(agentModuleList, agentId);
				agentAccessRights = rights.stream().max(Comparator.comparingInt(AgentTypeFactory::getPriority))
						.orElse(null);
			} else {
				agentAccessRights = agentAccessRightsRepository.findFirstByModuleIgnoreCaseAndUserId(module, agentId);
			}
			ValidatorUtility.isNotNull(agentAccessRights, ResponseCodeConstants.INVALID_AGENT_ACCESS_RIGHTS,
					new Object[] { agentId, module });
			log.info("agentAccessRights found for agentId: {}, data :{}", agentId, agentAccessRights);

			agentActionDto.setAgentId(agentId);
			agentActionDto.setAgentDetail(agentDetail);

			// Agent Check L1 or L2
			AgentType agentType = agentTypeFactory.getInstance(agentAccessRights.getMakerChecker());
			ValidatorUtility.isNotNull(agentType, ResponseCodeConstants.INVALID_AGENT_ID);
			AgentLevelData agentLevelData = agentType.getAgentLevelData(request, agentActionDto);
			agentLevelData.setModule(requestType);
			agentLevelData.setRecordId(String.valueOf(agentActionDto.getTicketId()));
			agentLevelData.setCustomerId(ticketRequest.getCustomerId(agentActionDto));

			agentActionDto.setAgentLevelData(agentLevelData);

			Ticket updateTicketRequest = new Ticket(ticket.getTicketId(), ticket.getTechUserId());
			updateTicketRequest.setImageIds(agentActionDto.getImageIds());

			ResponseDTO responseDTO = null;
			if (agentType.isRequestCompleted(request, agentActionDto)) {
				log.info("request is completed, so updating the ticket and kyc, profile instances");
				updateForBeneOnboard(agentActionDto, requestType);
				responseDTO = ticketRequest.takeAction(request, agentActionDto);
			} else {
                log.info("Request is not completed");
                if (module.equalsIgnoreCase("manual_adjustment")) {
                    log.info("Finding Check agent to assign the ticket for L2 Approval");
                    AgentDetail l2AssignedAgentDetail = agentDetailRepository
                            .findByAccessRights(module, Arrays.asList(ApplicationConstants.MAKER_CHECKER,
                                    ApplicationConstants.CHECKER, ApplicationConstants.NO_MC));
                    log.info("AgentDetail for L2 approval assignment: {}", l2AssignedAgentDetail);
					ValidatorUtility.isNotNull(l2AssignedAgentDetail, ResponseCodeConstants.INVALID_AGENT_DETAILS);
                    updateTicketRequest.setAssignTo(l2AssignedAgentDetail.getAgentDetailId());
                }
				responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, agentLevelData);
			}
			if (responseDTO == null || responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
				log.error("Error while performing action for ticket id : {}", agentActionDto.getTicketId());
				if (responseDTO != null) {
					return responseDTO;
				} else {
					return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
				}
			}
			agentType.setUpdateTicketFields(request, agentActionDto, updateTicketRequest);
			log.info("saving agentLevelData : {}", agentLevelData);
			agentLevelData = agentLevelDataRepository.save(agentLevelData);
			log.info("agentLevelData saved : {}", agentLevelData);
			updateTicketRequest.setAgentLevelDataId(String.valueOf(agentLevelData.getAgentLevelId()));

			log.info("fields updated");
			SaveTicketResponse saveTicketResponse = coreTicketService.updateTicket(updateTicketRequest);
            if (module.equalsIgnoreCase("manual_adjustment")) {
                sendL2AssignmentEmail(saveTicketResponse);
            }
			if (responseDTO.getStatusCode() == ResponseCodeConstants.PARKED_TXN_CODE) {
				responseDTO.setStatusCode(ResponseCodeConstants.REVERSAL_TXN_PENDING_PARKED);
				return responseDTO;
			}

			return responseDTO;
		} catch (Exception e) {
			log.info("Exception caused while updating ticket for ticketId : {}, ERROR: {}",
					agentActionDto.getTicketId(), ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

    private void sendL2AssignmentEmail(SaveTicketResponse saveTicketResponse) {
        AgentDetail agent = agentDetailRepository.findByAgentId(Long.valueOf(saveTicketResponse.getTechUserId()));

        if (agent == null || StringUtils.isEmpty(agent.getEmail())) {
            log.info("Agent email is null or blank");
            return;
        }

        Map<String, Object> dynamicFieldsMap = new HashMap<>();
        dynamicFieldsMap.put("ticketId", String.valueOf(saveTicketResponse.getTicketId()));
        dynamicFieldsMap.put("agentName", agent.getAgentName());

        QueueDTO notificationDTO = QueueDTO.builder().additionalFields(dynamicFieldsMap).txnId(null).
                codeConstant(MANUAL_ADJUSTMENT_ASSIGNMENT).customerId(null).email(agent.getEmail())
                .agentId(agent.getAgentDetailId())
                .notificationChannel(QueueDTO.NotificationChannels.EMAIL)
                .build();
        log.info("Sending sendL2AssignmentEmail with request : {}", notificationDTO);
        producer.sendMsgToTopic(notificationDTO);
    }

	private void updateForBeneOnboard(AgentActionDto agentActionDto, BORequestType requestType) {
		if(requestType.equals(BORequestType.AML_PENDING_FOR_BENEFICIARY_ON_BOARD)){
			RfiForTicketDTO rfiForTicketDTO = agentActionDto.getAmlForTicketDTO();
			rfiForTicketDTO.setEntityType("B");
			agentActionDto.setAmlForTicketDTO(rfiForTicketDTO);
		}
	}

	@Override
	public ResponseDTO updateTicketDetails(HttpServletRequest request, UpdateTicketDetailsDto updateTicketDetailsDto) {
		log.info("ticket id: {}", updateTicketDetailsDto.getTicketId());
		Channel channel = Utility.getChannel(request);
		if (!Channel.WEB.equals(channel)) {
			log.info("Invalid Request Code");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}

		Ticket ticket = coreTicketService.getTicket(updateTicketDetailsDto.getTicketId());
		ValidatorUtility.isNotNull(ticket, ResponseCodeConstants.TICKET_NOT_FOUND);

		if (!ApplicationConstants.PENDING_STATUS.equalsIgnoreCase(ticket.getTicketStatus())) {
			log.info("ticket: {} is already completed", updateTicketDetailsDto.getTicketId());
			throw new ValidationException(ResponseCodeConstants.TICKET_ALREADY_CLOSED);
		}

		Ticket updateTicketRequest = new Ticket(ticket.getTicketId(), ticket.getTechUserId(),
				updateTicketDetailsDto.getImageIds());

		if (ApplicationConstants.CLOSED_STATUS.equalsIgnoreCase(updateTicketDetailsDto.getStatus())) {
			updateTicketRequest.setL1Status(ApplicationConstants.APPROVED_STATUS);
			updateTicketRequest.setL2Status(ApplicationConstants.APPROVED_STATUS);
			updateTicketRequest.setTicketStatus(ApplicationConstants.CLOSED_STATUS);
		} else {
			updateTicketRequest.setL1Status(ticket.getL1Status());
			updateTicketRequest.setL2Status(ticket.getL2Status());
			updateTicketRequest.setTicketStatus(ticket.getTicketStatus());
		}

		if (updateTicketDetailsDto.getAssignTo() != null) {
			Long techUserId = Long.valueOf(ticket.getTechUserId());
			if (!updateTicketDetailsDto.getAssignTo().equals(techUserId))
				updateTicketRequest.setAssignTo(updateTicketDetailsDto.getAssignTo());
		}
		if (StringUtils.isNotBlank(updateTicketDetailsDto.getComment()))
			updateTicketRequest.setComment(updateTicketDetailsDto.getComment());

		if (updateTicketDetailsDto.getTicketCategoryId() != null)
			updateTicketRequest.setTicketCategoryId(updateTicketDetailsDto.getTicketCategoryId());
		if (StringUtils.isNotBlank(updateTicketDetailsDto.getCategoryType()))
			updateTicketRequest.setCategoryType(updateTicketDetailsDto.getCategoryType());
		if (StringUtils.isNotBlank(updateTicketDetailsDto.getTicketCategory()))
			updateTicketRequest.setTicketCategory(updateTicketDetailsDto.getTicketCategory());
		if (updateTicketDetailsDto.getShowCommentToCustomer() != null)
			updateTicketRequest.setShowCommentToCustomer(updateTicketDetailsDto.getShowCommentToCustomer());

		SaveTicketResponse saveTicketResponse = coreTicketService.updateTicket(updateTicketRequest);
		log.info("updated FAQ ticket, response: {}", saveTicketResponse);
		if (saveTicketResponse == null)
			throw new ValidationException(ResponseCodeConstants.EXCEPTION_CODE);
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
	}

	@Override
	public ResponseDTO updateBulkTicket(HttpServletRequest request, BulkAgentActionDto bulkAgentActionDto) {
		String agentId = Utility.getAgentId(request);
		ValidatorUtility.isNotNull(agentId, ResponseCodeConstants.INVALID_AGENT_ID);
		if (CollectionUtils.isEmpty(bulkAgentActionDto.getTicketIds()))
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);

		List<TicketResponseDto> failedTickets = new ArrayList<>();
		for (Long ticketId : bulkAgentActionDto.getTicketIds()) {
			AgentActionDto agentActionDto = bulkAgentActionDto.getAgentActionDto();
			agentActionDto.setTicketId(ticketId);
			log.info("working on ticketId: {}", ticketId);
			try {
				ResponseDTO responseDTO = updateTicket(request, agentActionDto);
				TicketResponseDto ticketResponseDto = new TicketResponseDto(ticketId, responseDTO.getMessage());
				if (responseDTO.getStatusCode() < ResponseCodeConstants.SUCCESS_CODE) {
					log.info("ticketId is failed in updating : {}", ticketResponseDto.getMessage());
					failedTickets.add(ticketResponseDto);
				}

			} catch (ValidationException e) {
				log.info("any validation fails : {}", e.getCode());
				failedTickets
						.add(new TicketResponseDto(ticketId, coreUtil.getResponseMessage(e.getCode(), e.getArgs())));
			} catch (Exception e) {
				log.info("error while upating ticketId: {}", ticketId);
				failedTickets.add(new TicketResponseDto(ticketId, e.getMessage()));
			}
		}

		if (CollectionUtils.isEmpty(failedTickets)) {
			log.info("all tickets updated successfully");
			return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
		}
		return responseDTOBuilder.build(ResponseCodeConstants.BULK_TICKET_UPDATE_FAILURE, failedTickets);
	}

	@Override
	public ResponseDTO updateRevertTicket(HttpServletRequest request, RevertTicketDTO revertTicketDTO) {
		log.info("ticket id: {}", revertTicketDTO.getTicketId());
		Channel channel = Utility.getChannel(request);
		if (!Channel.WEB.equals(channel)) {
			log.info("Invalid Request Code");
			throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
		}


		Ticket ticket = coreTicketService.getTicket(revertTicketDTO.getTicketId());
		ValidatorUtility.isNotNull(ticket, ResponseCodeConstants.TICKET_NOT_FOUND);

		log.info("found ticket : {}", revertTicketDTO.getTicketId());
		AgentLevelData agentLevelData = agentLevelDataRepository
				.findByAgentLevelId(Long.valueOf(ticket.getAgentLevelDataId()));

		ValidatorUtility.isNotNull(agentLevelData, ResponseCodeConstants.TICKET_NOT_FOUND);

		log.info("found agent level data : {}", revertTicketDTO.getTicketId());
		if (ApprovalStatus.PENDING.equals(revertTicketDTO.getL2Status())) {
			agentLevelData.setL2ApproveStatus(null);
			agentLevelData.setL2AgentId(null);
			agentLevelData.setL2AgentName(null);
			agentLevelData.setL2ApproveComment(null);
			agentLevelData.setL2ApproveReason(null);
		}

		if (ApprovalStatus.PENDING.equals(revertTicketDTO.getL1Status())) {
			agentLevelData.setL1ApproveStatus(null);
			agentLevelData.setL1AgentId(null);
			agentLevelData.setL1AgentName(null);
			agentLevelData.setL1ApproveComment(null);
			agentLevelData.setL1ApproveReason(null);
		}

		Ticket updateTicketRequest = new Ticket(ticket.getTicketId(), ticket.getTechUserId());
		if(revertTicketDTO.getL1Status() != null)
			updateTicketRequest.setL1Status(revertTicketDTO.getL1Status().name());
		if(revertTicketDTO.getL2Status() != null)
			updateTicketRequest.setL2Status(revertTicketDTO.getL2Status().name());
		updateTicketRequest.setTicketStatus(TicketStatus.PENDING.name());
		agentLevelData = agentLevelDataRepository.save(agentLevelData);
		
		log.info("saved agent level data : {}",agentLevelData);

		SaveTicketResponse saveTicketResponse = coreTicketService.updateTicket(updateTicketRequest);
		log.info("updated FAQ ticket, response: {}", saveTicketResponse);
		if (saveTicketResponse == null)
			throw new ValidationException(ResponseCodeConstants.EXCEPTION_CODE);
		return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, saveTicketResponse);
	}
}
