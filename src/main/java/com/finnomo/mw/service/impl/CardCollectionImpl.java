package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CardCollectionImpl implements TicketRequest {

    @Autowired
	private ResponseDTOBuilder responseDTOBuilder;

    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        ResponseDTO responseDTO = responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE, "Success");
        log.info("response from CARD_COLLECTION (No action) : {}", responseDTO);
        return responseDTO;
    }

    @Override
    public String getAgentModule() {
        return "view_and_approve_transactions";
    }
}
