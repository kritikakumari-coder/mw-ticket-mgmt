package com.finnomo.mw.service.impl;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;
import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.dto.AgentActionDto; 
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder; 
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.exception.ValidationException;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ExpiredAtnTicketRequest implements TicketRequest {

    @Autowired
    private ResponseDTOBuilder responseDTOBuilder;

    @Override
    public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
        log.info("inside expired atn ticket request with agent action dto :: {}", agentActionDto); 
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
            return responseDTOBuilder.build(ResponseCodeConstants.REQUEST_REJECTED_SUCCESSFULLY);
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
