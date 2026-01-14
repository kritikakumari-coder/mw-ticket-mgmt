package com.finnomo.mw.service.impl;

import java.net.URI;
import java.util.Arrays;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.AtnDetailsDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class ExpiredAtnTicketRequest implements TicketRequest {

    public static final String UPDATE_ATN_FAIL = "/v1/bo/update-atn-fail"; 
	public static final String PROCESS_ATN_BY_TICKET = "/process-atn-by-ticket";
	@Value("${mw.bank.payment.rest.url}")
	private String url;

    @Value("${mw.payment.url}")
	private String mwPaymentUrl;

	@Autowired
	WebClient.Builder webClientBuilder;

	@Autowired
	private WebClientUtility webClientUtility;

    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        log.info("inside expired atn ticket request with agent action dto :: {}", agentActionDto);

        String ticketData = One97PayWalletWebEncription.decrypt(agentActionDto.getTicket().getTicketData());
        log.info("Successfully decoded ticket data for ticket id : {}", agentActionDto.getTicketId());
        ValidatorUtility.isNotNull(ticketData, ResponseCodeConstants.INVALID_REQUEST_CODE);

        if (ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())) {
            String correlationId = request.getHeader(ApplicationConstants.X_CORRELATION_ID);
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
            headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
            headers.add(ApplicationConstants.X_CORRELATION_ID, correlationId);
            headers.add("Channel", "WEB");

            AtnDetailsDTO atnDetailsDTO = new AtnDetailsDTO();
            String ticketId = agentActionDto.getTicket().getTicketId().toString();
            log.info("ticket id :: {}", ticketId);
            atnDetailsDTO.setTicketId(ticketId);

            HttpEntity<Object> entity = new HttpEntity<>(atnDetailsDTO, headers);

            String url = mwPaymentUrl + PROCESS_ATN_BY_TICKET;
            log.info("hitting mw payment API : {}, correlationID : {}", url, correlationId);

            ResponseEntity<ResponseDTO> response = restTemplate.postForEntity(url, entity, ResponseDTO.class);

            log.info("response received from imt : {}", response);
            ResponseDTO responseDTO = response.getBody();
            log.info("Response for update partner settlement rate : {}", responseDTO);
            return responseDTO;
             

        } else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
            String token = request.getHeader(ApplicationConstants.X_CORRELATION_ID);
            AtnDetailsDTO atnDetailsDTO = new AtnDetailsDTO();
            String ticketId = agentActionDto.getTicket().getTicketId().toString();
            log.info("ticket id :: {}", ticketId);
            atnDetailsDTO.setTicketId(ticketId);
            atnDetailsDTO.setTxnFailureReason("Rejected due to wait time is over");
            URI uri = new DefaultUriBuilderFactory(url).builder().path(UPDATE_ATN_FAIL).build();
            log.info("hitting bank payment API : {}, correlationID : {}", uri, token);

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
            ResponseDTO responseDTO = webClientBuilder.build().post().uri(url.concat(UPDATE_ATN_FAIL))
                    .bodyValue(atnDetailsDTO).retrieve().bodyToMono(ResponseDTO.class).block();
            log.info("response from update atn fail API :: {}", responseDTO);
            webClientUtility.checkCoreException(responseDTO);
            return responseDTO; 

        } else { 
            throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
        }
    }

    @Override
    public String getAgentModule() {
        return "EXPIRED_ATN";
    }
}
