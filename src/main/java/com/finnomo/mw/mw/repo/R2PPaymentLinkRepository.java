package com.finnomo.mw.mw.repo;


import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.utility.WebClientUtility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.APIConstants;
import com.finnomo.mw.dto.R2PRequestDto;

@Service
@Slf4j
public class R2PPaymentLinkRepository {
    

    @Autowired
	private WebClientUtility webClient;

    private static final String API_VERSION = APIConstants.API_VERSIONING;
    private static final String URL = APIConstants.UPDATE_TRANSACTION_STATUS_IN_R2P;
    

    public ResponseDTO updatePaymentStatus(R2PRequestDto dto) {
        log.info("Setting r2p dto {}",dto);
        return webClient.updateTransactionStatusForPendingLinkStatus(API_VERSION+URL, dto);
    }
}