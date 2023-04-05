package com.finnomo.mw.ticketmgt.utility;

import java.net.URI;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriBuilderFactory;

import com.finnomo.mw.ticketmgt.dto.SearchUserTicketDTO;

import org.springframework.web.reactive.function.client.WebClient.Builder;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class WebClientUtility {
	@Autowired
	private Builder webClientBuilder;

	@Value("${core.ticket.url}")
	private String ticketingSystemUrl;

	public ResponseEntity<Object> searchTicket(String url, SearchUserTicketDTO data,Map<String, String> urlParams) {
		try {
			URI uri;
			if (urlParams != null && !urlParams.isEmpty()) {
				uri = new DefaultUriBuilderFactory(ticketingSystemUrl).
						builder().
						path(url).
						queryParam("pageNo",urlParams.get("pageNo")).
						queryParam("pageSize",urlParams.get("pageSize")).
						build();
			}else {
				uri = new DefaultUriBuilderFactory(ticketingSystemUrl).
						builder().
						path(url).
						build();
			}
			ResponseEntity<Object> responseDTO = webClientBuilder.build().post().uri(uri).bodyValue(data).retrieve()
					.toEntity(Object.class).block();
			return responseDTO;
		} catch (Exception e) {
			log.info("Exception cought in saveCore(), exception: {}", e.getMessage());
			return null;
		}
	}
	
	public ResponseEntity<Object> viewTicket(String url,Long ticketId){
		try {
			URI uri = new DefaultUriBuilderFactory(ticketingSystemUrl).
					builder().
					path(url).
					build(ticketId);
			ResponseEntity<Object> responseDTO = webClientBuilder.build().get().uri(uri).retrieve()
					.toEntity(Object.class).block();
			return responseDTO;

		} catch (Exception e) {
			log.info("Exception cought in saveCore(), exception: {}", e.getMessage());
			return null;
		}
	}

}