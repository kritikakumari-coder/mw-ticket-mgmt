package com.finnomo.mw.service.impl;

import java.net.URI;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ReversalDto;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.Utility;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PeriodicRejectTransferServiceImpl  implements TicketRequest {
	@Value("${mw.bank.payment.url:mw-bank-public}")
	private String url;
	
	@Autowired
	WebClient.Builder webClientBuilder;

	@Autowired
	private WebClientUtility webClientUtility;
	
	private static final String PERIODIC_REJECT_TXN_COMPLETE = "/periodicRejectTxn";

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		// TODO Auto-generated method stub
		Ticket ticket = agentActionDto.getTicket();
		// anuj please create your dto here
		ReversalDto reversalDto = Utility.getObjectFromTicketData(ticket.getTicketData(), ReversalDto.class);
		try {
			URI uri = new DefaultUriBuilderFactory(url).builder().path(PERIODIC_REJECT_TXN_COMPLETE).build();
			log.info("hitting bank payment reversal API : {}", uri);

			HttpHeaders headers = new HttpHeaders();
			headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
			ResponseDTO responseDTO = webClientBuilder.build().post().uri(url.concat(PERIODIC_REJECT_TXN_COMPLETE))
					.bodyValue(reversalDto).retrieve().bodyToMono(ResponseDTO.class).block();
			webClientUtility.checkCoreException(responseDTO);
			return responseDTO;
		} catch (Exception e) {
			log.info("Exception caught in bank payment reversal, exception: {}", e.getMessage());
		}
		return null;
	}

	@Override
	public String getAgentModule() {
		// TODO Auto-generated method stub
		return null;
	}
}
