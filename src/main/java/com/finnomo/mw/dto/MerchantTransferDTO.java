package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MerchantTransferDTO extends InternalPaymentsRequest {

	private String ticketNum;

	private String favouriteName;

	//internal use
	private Boolean isTicketCreated;
	
	private String receiverPartyName;
}
