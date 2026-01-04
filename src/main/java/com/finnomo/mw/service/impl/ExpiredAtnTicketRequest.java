package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AtnDetailsDTO;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder; 
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.exception.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import com.finnomo.mw.utility.One97PayWalletWebEncription;
import com.finnomo.mw.utility.ValidatorUtility;
import com.finnomo.mw.utility.WebClientUtility;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.reactive.function.client.WebClient;
import java.net.URI;
import org.springframework.web.util.DefaultUriBuilderFactory;
@Service
@Slf4j
public class ExpiredAtnTicketRequest implements TicketRequest {

    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;

    public static final String UPDATE_ATN_FAIL = "/update-atn-fail";


	@Value("${mw.bank.payment.rest.url}")
	private String url;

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
            log.info("ticket is approved. returning success code.");
                            //Here call to process expired atn and perform money movement
                            //After successful money movement, return success code
                            //If money movement fails, return failure code
                            //If money movement is in progress, return money movement in progress code
                            //If money movement is not possible, return money movement not possible code
                            //If money movement is not possible, return money movement not possible code

                                    
            return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);
        } else if (ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus())) {
            log.info("ticket is rejected. returning request rejected successfully code.");

            String token = request.getHeader(ApplicationConstants.X_CORRELATION_ID);
            AtnDetailsDTO atnDetailsDTO = new AtnDetailsDTO();
            String ticketId = agentActionDto.getTicket().getTicketId().toString();
            log.info("ticket id :: {}", ticketId);
            atnDetailsDTO.setTicketId(ticketId);
            atnDetailsDTO.setTxnFailureReason("Rejected due to wait time is over");
            URI uri = new DefaultUriBuilderFactory(url).builder().path(UPDATE_ATN_FAIL).build();
            log.info("hitting bank payment reversal API : {}, correlationID : {}", uri, token);

            HttpHeaders headers = new HttpHeaders();
            headers.add(ApplicationConstants.REQUEST_ID, request.getHeader(ApplicationConstants.REQUEST_ID));
            ResponseDTO responseDTO = webClientBuilder.build().post().uri(url.concat(UPDATE_ATN_FAIL))
                    .bodyValue(atnDetailsDTO).retrieve().bodyToMono(ResponseDTO.class).block();
            log.info("response from update atn fail API :: {}", responseDTO);
            webClientUtility.checkCoreException(responseDTO);
            return responseDTO;

        } else {
            log.info("approvedStatus is neither Success not Failure");
            throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
        }
    }

    @Override
    public String getAgentModule() {
        return "EXPIRED_ATN";
    }
}
