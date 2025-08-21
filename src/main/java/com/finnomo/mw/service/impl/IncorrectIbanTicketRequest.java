package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.exception.ValidationException;
import com.finnomo.mw.service.TicketRequest;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class IncorrectIbanTicketRequest implements TicketRequest {

    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;

    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        if (!(ApprovalStatus.SUCCESS.equals(agentActionDto.getApproveStatus())
                || ApprovalStatus.REJECTED.equals(agentActionDto.getApproveStatus()))) {
            log.info("approvedStatus is neither Success not Failure");
            throw new ValidationException(ResponseCodeConstants.INVALID_REQUEST_CODE);
        }
        return responseDTOBuilder.build(ResponseCodeConstants.SUCCESS_CODE);

    }

    @Override
    public String getAgentModule() {
        return "INCORRECT_IBAN";
    }
}
