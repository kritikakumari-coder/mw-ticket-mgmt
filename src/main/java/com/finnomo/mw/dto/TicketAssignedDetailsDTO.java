package com.finnomo.mw.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketAssignedDetailsDTO {

	private Long techUserId;

	private String techUserName;

	private String techUserType;

	private Date assignedDate;

//	@Override
//	public String toString() {
//		StringBuilder builder = new StringBuilder();
//		builder.append("TicketAssignedDetails [techUserId=");
//		builder.append(techUserId);
//		builder.append(", techUserName=");
//		builder.append(techUserName);
//		builder.append(", techUserType=");
//		builder.append(techUserType);
//		builder.append(", assignedDate=");
//		builder.append(assignedDate);
//		builder.append("]");
//		return builder.toString();
//	}

}
