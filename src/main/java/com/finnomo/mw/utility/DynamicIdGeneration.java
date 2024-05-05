package com.finnomo.mw.utility;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.ResponseDTO;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DynamicIdGeneration {

    @Autowired
	WebClient.Builder webClientBuilder;

    @Value("${core.internal.payment.url}")
	private  String coreInternalPaymentUrl;
    public static final String TRANSACTION_ID_GENERATION = "/utility/txnId/generate";


    public  String getTransactionId()
	{
		try {
			
			ResponseDTO responseDTO = getDataFromCore(coreInternalPaymentUrl + TRANSACTION_ID_GENERATION);
			log.info("Transaction Id in long : " + responseDTO);
			String transactionId = responseDTO.getData().toString();
			log.info("Transaction Id in string : " + transactionId);
			return transactionId;
		} catch (Exception e) {
			log.error("Exception caught in getTransactionId(), exception: {}", e.getMessage());
			return IdGeneration.getTransactionId();
        }
	}

    public ResponseDTO getDataFromCore(String uri) {
        try {
            log.info(" GET DataFromCore(), uri: {}", uri);
            ResponseDTO responseDTO = webClientBuilder.build().get().uri(uri).retrieve().bodyToMono(ResponseDTO.class)
                    .block();
            checkCoreException(responseDTO);
            return responseDTO;
        } catch (Exception e) {
            log.error("Exception caught in GET DataFromCore(), exception: {}", e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }


    private void checkCoreException(ResponseDTO responseDTO) {
		if (responseDTO.getStatusCode() != null && responseDTO.getStatusCode() == ResponseCodeConstants.EXCEPTION_CODE) {
			log.info("Exception in CORE: {}", responseDTO.getMessage());
			throw new RuntimeException(responseDTO.getMessage());
		}
	}
    
}
