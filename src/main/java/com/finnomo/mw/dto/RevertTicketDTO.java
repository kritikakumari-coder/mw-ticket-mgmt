package com.finnomo.mw.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RevertTicketDTO {

	public enum ApprovalStatus {

		PENDING, SUCCESS, REJECTED, RFI, APPROVED
	}

	ApprovalStatus l1Status;
	ApprovalStatus l2Status;
	Long ticketId;
}
