package com.finnomo.mw.service.impl;

import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.BulkReKycCustomRequestDto;
import com.finnomo.mw.dto.BulkReKycTicketDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.enums.Channel;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.ValidatorUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BulkReKycTicketRequest implements TicketRequest {
	
	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;
	
	@Value("${registration.url}")
	String registrationUrl;

	private final Utility utility;

	@Autowired
	public BulkReKycTicketRequest(Utility utility) {
		this.utility = utility;
	}


	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {

		try {
			if (!(ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())
					|| ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus()))) {
				log.info("approvedStatus is neither Success not Failure");
				throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
			}

			Ticket ticket = agentActionDto.getTicket();
			BulkReKycTicketDTO bulkReKycTicketDTO = Utility.getObjectFromTicketData(ticket.getTicketData(),
					BulkReKycTicketDTO.class);
			bulkReKycTicketDTO.setTicketStatus(agentActionDto.getApproveStatus().name());

			ValidatorUtility.isNotNull(bulkReKycTicketDTO, ResponseCodeConstants.NO_DATA_FOUND_CODE);
			log.info("bulkReKycTicketDTO : {}", bulkReKycTicketDTO);
			BulkReKycCustomRequestDto bulkReKycCustomerRequestDto = BulkReKycCustomRequestDto.builder()
			.customerId(Utility.getCustomerId(request))
			.channel(Channel.WEB)
			.correlationId(utility.getCorrelationIdForNextCall(registrationUrl))
			.requestId(Utility.getRequestId(request))
			.deviceId(Utility.getDeviceId(request))
			.deviceType(Utility.getDeviceType(request))
			.langugage(Utility.getLanguage(request))
			.build();
			ExecutorService executor = Executors.newSingleThreadExecutor();
			executor.submit(() -> {
				processBulkReKycAsync(bulkReKycTicketDTO, bulkReKycCustomerRequestDto);
			});
			return responseDTOBuilder.build(ResponseCodeConstants.BULK_REKYC_INPROCESS);

		} catch (Exception e) {
			log.info("Exception occurred in takeAction of BulkReKycTicketRequest : {}",
					ExceptionUtils.getStackTrace(e));
			return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE);
		}
	}


	private void processBulkReKycAsync(BulkReKycTicketDTO bulkReKycTicketDTO,
			BulkReKycCustomRequestDto bulkReKycCustomerRequestDto) {
		try {
			log.info("Custom request : {}", bulkReKycCustomerRequestDto);
			RestTemplate restTemplate = new RestTemplate();
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.add(ApplicationConstants.CHANNEL, bulkReKycCustomerRequestDto.getChannel().name());
			headers.add(ApplicationConstants.CUSTOMER_ID, String.valueOf(bulkReKycCustomerRequestDto.getCustomerId()));
			headers.add(ApplicationConstants.REQUEST_ID, String.valueOf(bulkReKycCustomerRequestDto.getRequestId()));
			headers.add(ApplicationConstants.CORRELATION_ID, bulkReKycCustomerRequestDto.getCorrelationId());
			headers.add(ApplicationConstants.DEVICE_ID, bulkReKycCustomerRequestDto.getDeviceId());
			headers.add(ApplicationConstants.DEVICE_TYPE, bulkReKycCustomerRequestDto.getDeviceType());
			headers.add(ApplicationConstants.LANGUAGE_NAME, bulkReKycCustomerRequestDto.getLangugage());


			HttpEntity<Object> entity = new HttpEntity<>(bulkReKycTicketDTO, headers);
			ResponseEntity<ResponseDTO> processReKycResponse = restTemplate.postForEntity(
					registrationUrl + APIConstants.API_VERSIONING + APIConstants.PROCESS_REKYC, entity,
					ResponseDTO.class);
			log.info("response from registration : {}", processReKycResponse.getBody());
			ResponseDTO resp = processReKycResponse.getBody();
			log.info("Response from registration : {}", resp);
		} catch (RestClientException e) {
			log.error("Error encountered in rest call : {}", ExceptionUtils.getStackTrace(e));
		} catch (Exception e) {
			log.error("Exception occurred in processBulkReKycAsync : {}", ExceptionUtils.getStackTrace(e));
		}
	}

	@Override
	public String getAgentModule() {
		return "BULK_REKYC";
	}

}
