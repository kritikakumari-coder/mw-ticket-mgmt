package com.finnomo.mw.service.impl;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finnomo.mw.dto.RegulatoryResponseDTO;
import com.finnomo.mw.dto.UserTicketEntity;
import com.finnomo.mw.entity.QcbResponseCodeMaster;
import com.finnomo.mw.model.MWRegulatoryRequest;
import com.finnomo.mw.model.MWRequestResponseLogger;
import com.finnomo.mw.mw.repo.MWRequestResponseRepository;
import com.finnomo.mw.mw.repo.QcbResponseCodeRepository;
import com.finnomo.mw.service.SearchTicketAdditionalDetails;
import com.finnomo.mw.utility.One97PayWalletWebEncription;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class QCBRejectedAdditionalDetails implements SearchTicketAdditionalDetails {

	@Autowired
	private MWRequestResponseRepository requRespRepo;

	@Autowired
	private QcbResponseCodeRepository responseCodeRepo;

	@Override
	public void getAdditionalDetails(UserTicketEntity userTicketEntity) {
		try {
			log.info("Updating ticket object with qcb deetails for ticket id : {}", userTicketEntity.getTicketId());
			RegulatoryResponseDTO qcbResponse = RegulatoryResponseDTO.builder().build();
			ObjectMapper mapper = new ObjectMapper();
			log.info("Encrypted ticket data : {}", userTicketEntity.getTicketData());
			String originalJson = One97PayWalletWebEncription.decrypt(userTicketEntity.getTicketData());
			log.info("Decrypted ticket data fetched is : {}", originalJson);
			if (!ObjectUtils.isEmpty(originalJson)) {
				JsonNode rootNode = mapper.readTree(originalJson);
				log.info("rootNode value is : {}", mapper.writeValueAsString(rootNode));
				JsonNode regulatoryDataNode = rootNode.get("regulatoryData");
				log.info("regulatoryDataNode value is : {}", mapper.writeValueAsString(regulatoryDataNode));
				if (!ObjectUtils.isEmpty(regulatoryDataNode)) {
					log.debug("Parsing regulatory data.");
					String regulatoryDataAsString = mapper.writeValueAsString(regulatoryDataNode);
					MWRegulatoryRequest regulatoryData = mapper.readValue(regulatoryDataAsString,
							MWRegulatoryRequest.class);
					if (!ObjectUtils.isEmpty(regulatoryData) && !ObjectUtils.isEmpty(regulatoryData.getMessageId())) {
						log.info("Fetching regulatory request response id : {}", regulatoryData.getMessageId());
						MWRequestResponseLogger reqRespLog = requRespRepo
								.findFirstByOriginalMessageId(regulatoryData.getMessageId());
						if (!ObjectUtils.isEmpty(reqRespLog)) {
							qcbResponse.setMessageId(reqRespLog.getOriginalMessageId());
							qcbResponse.setRegulatoryRejectCode(reqRespLog.getResponseCode());
							log.info("Fetching qcb response message");
							QcbResponseCodeMaster qcbResponseCodes = responseCodeRepo
									.findByResponseCode(reqRespLog.getResponseCode());
							qcbResponse.setRegulatoryRejectReason(qcbResponseCodes.getResponseReason());
							userTicketEntity.setQcbData(qcbResponse);
						}
					}
					else
						log.info("Message id is null in ticket request data");
				}
			}
		} catch (Exception e) {
			log.error("Error occured while fetching qcb response details : {}", ExceptionUtils.getStackTrace(e));
		}
	}

}
