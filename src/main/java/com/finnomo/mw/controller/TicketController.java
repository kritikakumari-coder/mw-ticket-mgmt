package com.finnomo.mw.controller;

import static com.finnomo.mw.constants.APIConstants.CATEGORIES;
import static com.finnomo.mw.constants.APIConstants.GET;
import static com.finnomo.mw.constants.APIConstants.RESOLVE_TICKET;
import static com.finnomo.mw.constants.APIConstants.SEARCH_TICKET;
import static com.finnomo.mw.constants.APIConstants.SERVICE;
import static com.finnomo.mw.constants.APIConstants.TICKET;
import static com.finnomo.mw.constants.APIConstants.TICKET_RATING;
import static com.finnomo.mw.constants.APIConstants.VIEW;
import static com.finnomo.mw.constants.ApplicationConstants.CHANNEL;
import static com.finnomo.mw.constants.ResponseCodeConstants.INVALID_REQUEST_CODE;

import java.sql.Timestamp;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.CoreConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.RolesAccessMapping.TicketStatus;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.core.repo.AgentLevelDataRepository;
import com.finnomo.mw.core.repo.CustomerProfileRepository;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResolveTicketDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SearchTicketCategoryDto;
import com.finnomo.mw.dto.SearchTicketDto;
import com.finnomo.mw.dto.SearchUserTicketDTO;
import com.finnomo.mw.dto.TicketRatingRequestDto;
import com.finnomo.mw.dto.ViewTicketCategoryDto;
import com.finnomo.mw.enums.BORequestType;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.service.SearchTicketService;
import com.finnomo.mw.service.TicketRatingService;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping({SERVICE + TICKET, APIConstants.API_VERSIONING + SERVICE + TICKET})
@Slf4j
public class TicketController {

	@Autowired
	private SearchTicketService searchTicketService;

	@Autowired
	private WebClientUtility webClientUtility;

	@Autowired
	private CustomerProfileRepository customerProfileRepository;

	@Autowired
	private AgentLevelDataRepository agentLevelDataRepository;

	@Autowired
	private TicketRatingService ticketRatingService;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Autowired
	private ObjectMapper objectMapper;

	@PostMapping(value = SEARCH_TICKET)
	@Operation(summary = "This API is used to search Tickets from the system with a Search Ticket Filter")
	public ResponseEntity<Object> searchUserTicket(HttpServletRequest request, @RequestBody SearchTicketDto searchTicketDto,
			@RequestParam Map<String, String> urlParams) {
		String url = SEARCH_TICKET;
		ResponseDTO responseDTO = searchTicketService.searchTicket(request, url, searchTicketDto.buildSearchUserTicketDTO(), urlParams);
		log.info("Returning response from search ticket API : {}", responseDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@GetMapping(value = VIEW)
	@Operation(summary = "This API is used to search a single Ticket from the system based on the ticket Id")
	public ResponseEntity<Object> viewTicket(@PathVariable("ticketId") Long ticketId) {
		String url = VIEW;
		ResponseEntity<Object> coreTicketResponse = webClientUtility.viewTicket(url, ticketId);
		ResponseDTO coreTicketResponseDTO = buildResponseDTO(coreTicketResponse);
		return new ResponseEntity<>(coreTicketResponseDTO, HttpStatus.OK);
	}

	@PostMapping(value = CATEGORIES)
	@Operation(summary = "This API is used to view all categories in hierarchy form")
	public ResponseEntity<Object> viewTicketCategories(HttpServletRequest request,
			@RequestBody ViewTicketCategoryDto viewTicketCategoryDto) {
		String language = Utility.getFullLanguage(request);
		viewTicketCategoryDto.setLanguage(language);
		log.info("viewTicketCategories: {}", viewTicketCategoryDto);

		ResponseEntity<Object> coreTicketCategoryResponse = webClientUtility.getAllTicketCategoryInfo(viewTicketCategoryDto);
		ResponseDTO coreTicketCategoryResponseDTO = buildResponseDTO(coreTicketCategoryResponse);
		return new ResponseEntity<>(coreTicketCategoryResponseDTO, HttpStatus.OK);
	}

	@PostMapping(value = CATEGORIES + GET)
	@Operation(summary = "This API is used to view all categories")
	public ResponseEntity<Object> viewTicketCategories(HttpServletRequest request,
			@RequestBody SearchTicketCategoryDto searchTicketCategoryDto) {
		ValidatorUtility.isNotEmpty(searchTicketCategoryDto.getCategoryTypes(), INVALID_REQUEST_CODE);
		log.info("viewTicketCategories: get {}", searchTicketCategoryDto);

		ResponseEntity<Object> coreTicketCategoryResponse = webClientUtility.getAllTicketCategoryInfo(searchTicketCategoryDto);
		ResponseDTO coreTicketCategoryResponseDTO = buildResponseDTO(coreTicketCategoryResponse);
		return new ResponseEntity<>(coreTicketCategoryResponseDTO, HttpStatus.OK);
	}

	@PostMapping(APIConstants.GENERATION)
	@Operation(summary = "This API is used to save a Ticket")
	public ResponseEntity<Object> saveTicket(HttpServletRequest request, @RequestBody Ticket ticket) {
		Channel channel = null == Utility.getChannel(request) ? (Channel) request.getAttribute(CHANNEL)
				: Utility.getChannel(request);
		log.info("Channel {}", channel);
		if (Channel.WEB == channel) {
			String agentId = Utility.getAgentId(request);
			BORequestType requestType = BORequestType.valueOf(ticket.getTicketCategory().toUpperCase());
			CustomerProfile profile = customerProfileRepository.findByCustomerId(Long.valueOf(ticket.getCustomerId()));
			AgentLevelData ald = AgentLevelData.builder().module(requestType).customerId(profile.getCustomerId())
					.recordId(String.valueOf(profile.getCustomerProfileId())).build();
			ald.setL1AgentId(agentId);
			ald.setL1ApproveComment(ApplicationConstants.AUTO_APPROVED);
			ald.setL1ApproveReason(ApplicationConstants.AUTO_APPROVED);
			ald.setL1ApproveStatus(ApprovalStatus.SUCCESS.name());
			ald.setL1ApproveDateTime(new Timestamp(System.currentTimeMillis()));
			ald.setModule(requestType);
			ald.setCustomerId(Long.valueOf(ticket.getCustomerId()));
			if (ticket.getL2Status() != null && ticket.getL2Status().equals(ApprovalStatus.SUCCESS)) {
				ald.setL2AgentId(agentId);
				ald.setL2ApproveComment(ApplicationConstants.AUTO_APPROVED);
				ald.setL2ApproveReason(ApplicationConstants.AUTO_APPROVED);
				ald.setL2ApproveStatus(ApprovalStatus.SUCCESS.name());
				ald.setL2ApproveDateTime(new Timestamp(System.currentTimeMillis()));
				ticket.setTicketStatus(TicketStatus.CLOSED.name());
			}
			AgentLevelData ald1 = agentLevelDataRepository.save(ald);
			ticket.setAgentLevelDataId(ald1.getAgentLevelId().toString());
			ResponseEntity<Object> coreTicketResponse = webClientUtility.saveTicketDetails(CoreConstants.SAVE_TICKET, ticket);
			ResponseDTO coreTicketResponseDTO = buildResponseDTO(coreTicketResponse);
			return new ResponseEntity<>(coreTicketResponseDTO, HttpStatus.OK);
		}
		ValidatorUtility.isNotBlank(ticket.getNationality(), INVALID_REQUEST_CODE);
		ValidatorUtility.isNotBlank(ticket.getRequestDescription(), INVALID_REQUEST_CODE);
		ValidatorUtility.isNotBlank(ticket.getRequestSubject(), INVALID_REQUEST_CODE);
		ValidatorUtility.isNotBlank(ticket.getTicketCategory(), INVALID_REQUEST_CODE);

		if (Channel.APP.equals(Utility.getChannel(request))) {
			Long customerId = Utility.getCustomerId(request);
			ValidatorUtility.isNotNull(customerId, INVALID_REQUEST_CODE);
			ticket.setCustomerId(String.valueOf(customerId));
		}

		ValidatorUtility.isNotNull(ticket.getCustomerId(), INVALID_REQUEST_CODE);

		// ticket.setCategoryType(StringUtils.defaultIfBlank(ticket.getCategoryType(),
		// Utility.getUserType(request).name()));
		ticket.setRequesterUserType(ApplicationConstants.CUST);
		ticket.setLanguage(Utility.getFullLanguage(request));
		ticket.setModuleName(ApplicationConstants.FAQ);

		log.info("ticket: {}", ticket);

		ResponseEntity<Object> coreTicketResponse = webClientUtility.saveTicketDetails(CoreConstants.SAVE_TICKET, ticket);
		ResponseDTO coreTicketResponseDTO = buildResponseDTO(coreTicketResponse);
		return new ResponseEntity<>(coreTicketResponseDTO, HttpStatus.OK);
	}
	@GetMapping(value = APIConstants.DOWNLOAD)
	@Operation(summary = "This API is used to download all categories")
	public ResponseEntity<InputStreamResource> downloadAllTicketReport(@RequestParam("req") String reqBody) {
		SearchUserTicketDTO searchUserTicketDTO = Utility.decryptSearchUserTicketDTO(reqBody);

		log.info("downloadTickets: get {}", searchUserTicketDTO);
		return webClientUtility.downlaodAllTickets(searchUserTicketDTO, APIConstants.DOWNLOAD);
	}

	@PostMapping(value = TICKET_RATING)
	@Operation(summary = "This API is used to save ticket rating")
	public ResponseEntity<Object> saveTicketRating(HttpServletRequest request,
			@RequestBody TicketRatingRequestDto ticketRatingRequestDto) {
		
		log.info("Inside saveTicketRating:{}", ticketRatingRequestDto);
		ResponseDTO responseDTO = ticketRatingService.saveTicketRating(request, ticketRatingRequestDto);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

	@GetMapping(value = TICKET_RATING + GET)
	@Operation(summary = "This API is used to get ticket rating based upon ticket Id and customer Id")
	public ResponseEntity<Object> getTicketRating(HttpServletRequest request,
	        @RequestParam("ticketId") String ticketId) {
		log.info("Inside getTicketRating:{}", ticketId);
		ResponseDTO responseDTO = ticketRatingService.getTicketRating(request, ticketId);
		return new ResponseEntity<>(responseDTO, HttpStatus.OK);
	}

    @PostMapping(value = RESOLVE_TICKET)
    @Operation(summary = "This API is used to resolve the ticket")
    public ResponseEntity<Object> resolveTicket(HttpServletRequest request,
                                                   @RequestBody ResolveTicketDTO userTicketDTO) {

		log.info("Inside resolveTicket :{}", userTicketDTO);
		ResponseEntity<Object> coreTicketResponse = webClientUtility.resolveTicket(CoreConstants.RESOLVE_TICKET, userTicketDTO);
		ResponseDTO coreTicketResponseDTO = buildResponseDTO(coreTicketResponse);
		return new ResponseEntity<>(coreTicketResponseDTO, HttpStatus.OK);
	}

	private ResponseDTO buildResponseDTO(ResponseEntity<Object> responseEntity) {
		log.info("responseEntity: {}", responseEntity);
		Object body = responseEntity.getBody();
		ResponseDTO responseDTO = null;
		if (body != null) {
			if (body instanceof ResponseDTO) {
				responseDTO = (ResponseDTO) body;
			} else {
				responseDTO = objectMapper.convertValue(body, ResponseDTO.class);
			}
		}
		log.info("responseDTO: {}", responseDTO);
		return responseDTO;
	}
}
