package com.finnomo.mw.enums;

public enum TicketStatus {
    PENDING,SUCCESS,FAILED,CLOSED,APPROVED,REJECTED;
    
    
    
    public static TicketStatus getTicketStatus(String ticketStatusValue)
	{
  	  TicketStatus ticketStatusEnum = null;
		for (TicketStatus ticketStatus : values()) {
			if (ticketStatus.toString().equalsIgnoreCase(ticketStatusValue)) {
				ticketStatusEnum = ticketStatus;
				break;
			}
		}
		return ticketStatusEnum;
	}
    
}

