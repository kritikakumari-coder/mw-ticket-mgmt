package com.finnomo.mw.service.impl;

import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.finnomo.mw.dto.RegulatoryResponseDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.entity.QcbResponseCodeMaster;
import com.finnomo.mw.enums.ActionType;
import com.finnomo.mw.enums.RegulatoryRequestType;
import com.finnomo.mw.model.MWRegulatoryRequest;
import com.finnomo.mw.model.MWRequestResponseLogger;
import com.finnomo.mw.mw.repo.MWRegulatoryRequestRepository;
import com.finnomo.mw.mw.repo.MWRequestResponseRepository;
import com.finnomo.mw.mw.repo.QcbResponseCodeRepository;
import com.finnomo.mw.service.AdditionalTicketInfo;

@Component
public class AdditionalTicketInfoImpl implements AdditionalTicketInfo {

	@Autowired
	private MWRegulatoryRequestRepository regulatoryRequestRepo;

	@Autowired
	private MWRequestResponseRepository reqRespLoggerRepo;

	@Autowired
	private QcbResponseCodeRepository responseCodeRepo;

	@Override
	public void getQcbRequestResponseDetails(UserTicketEntity ticket) {
		MWRegulatoryRequest regulatoryRequest = regulatoryRequestRepo
				.findFirstByCustomerIdAndActionAndRegulatoryRequestType(Long.valueOf(ticket.getCustomerId()),
						ActionType.DE_REGISTRATION, RegulatoryRequestType.QCB);
		if (!ObjectUtils.isEmpty(regulatoryRequest)) {
			MWRequestResponseLogger reqRespLog = reqRespLoggerRepo
					.findFirstByOriginalMessageId(regulatoryRequest.getMessageId());
			if (!ObjectUtils.isEmpty(reqRespLog)) {
				QcbResponseCodeMaster qcbResponseCodes = responseCodeRepo
						.findByResponseCode(reqRespLog.getResponseCode());
				RegulatoryResponseDTO qcbResponse = RegulatoryResponseDTO.builder()
						.messageId(reqRespLog.getOriginalMessageId()).regulatoryRejectCode(reqRespLog.getResponseCode())
						.referanceId(regulatoryRequest.getReferenceId())
						.regulatoryRejectReason(qcbResponseCodes.getResponseReason()).build();
				ticket.setQcbData(qcbResponse);
			}
		}
	}
}
