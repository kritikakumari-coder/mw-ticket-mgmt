package com.finnomo.mw.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.finnomo.mw.constants.ResponseCodeConstants;
import com.finnomo.mw.core.model.CommissionSettlementHistory;
import com.finnomo.mw.core.repo.CommissionSettlementHistoryRepository;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.ResponseDTO;
import com.finnomo.mw.dto.ResponseDTOBuilder;
import com.finnomo.mw.dto.SettlementCompletionDTO;
import com.finnomo.mw.enums.VendorCodeEnum;
import com.finnomo.mw.service.TicketRequest;
import com.finnomo.mw.utility.WebClientUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CommissionSettlementImpl implements TicketRequest {

	public static final String COMPLETE_PENDING_SETTLEMENT = "/pending-settlement/complete/imt";

	@Value("${mw.imt.payment.url}")
	private String imtPaymentUrl;

	@Autowired
	private WebClientUtility webClientUtility;

	@Autowired
	private CommissionSettlementHistoryRepository commissionSettlementHistoryRepository;

	@Autowired
	private ResponseDTOBuilder responseDTOBuilder;

	@Override
	public ResponseDTO takeAction(HttpServletRequest request, AgentActionDto agentActionDto) {
		ResponseDTO responseDTO = null;
		try {
			CommissionSettlementHistory commissionSettlementHistory = commissionSettlementHistoryRepository
					.findByTicketId(agentActionDto.getTicketId().toString());

			if (commissionSettlementHistory == null) {
				return responseDTOBuilder.build(ResponseCodeConstants.FAILURE_CODE);
			}

			List<VendorCodeEnum> vendorCodeList = new ArrayList<>();
			vendorCodeList.add(VendorCodeEnum.GE);
			vendorCodeList.add(VendorCodeEnum.MC);
			vendorCodeList.add(VendorCodeEnum.LM);
			vendorCodeList.add(VendorCodeEnum.TP);
			vendorCodeList.add(VendorCodeEnum.RM);
			vendorCodeList.add(VendorCodeEnum.VFQ_GE);
			vendorCodeList.add(VendorCodeEnum.VFQ_MC);
			vendorCodeList.add(VendorCodeEnum.VFQ_LM);
			vendorCodeList.add(VendorCodeEnum.VFQ_TP);
			vendorCodeList.add(VendorCodeEnum.VFQ_RM);

			// For IMT commission settlement
			if (vendorCodeList.contains(commissionSettlementHistory.getCommissionVendor())) {
				SettlementCompletionDTO settlementCompletionDTO = SettlementCompletionDTO.builder()
						.ticketId(agentActionDto.getTicketId()).approvalStatus(agentActionDto.getApproveStatus())
						.settlementHistory(commissionSettlementHistory)
						.l2AgentId(agentActionDto.getAgentLevelData().getL2AgentId())
						.l2AgentName(agentActionDto.getAgentLevelData().getL2AgentName()).build();

				log.info("IMT Commission settlement DTO : {}, ticketId : {}", settlementCompletionDTO,
						agentActionDto.getTicketId());
				responseDTO = webClientUtility.callCorePost(imtPaymentUrl + COMPLETE_PENDING_SETTLEMENT,
						settlementCompletionDTO, null);
			}
			return responseDTO;
		} catch (Exception e) {
			log.info("Exception occured for ticketId : {}", agentActionDto.getTicketId());
			return responseDTOBuilder.build(ResponseCodeConstants.EXCEPTION_CODE);
		}
	}

	@Override
	public String getAgentModule() {
		return "view_and_approve_reversal_completion_and_commision_settlement";
	}

}
