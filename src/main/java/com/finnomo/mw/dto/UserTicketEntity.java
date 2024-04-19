package com.finnomo.mw.dto;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.finnomo.mw.core.model.CommissionSettlementHistory;
import com.finnomo.mw.core.model.CustomerProfile;
import com.finnomo.mw.core.model.CustomerWallet;
import com.finnomo.mw.core.model.TransactionHistory;
import com.finnomo.mw.utility.DateUtility;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserTicketEntity {

	
	private Long ticketId;

	
	private String ticketStatus;

	
	private String l1Status;


	private String l2Status;

	
	private String requesterUserType;
	
	
	private String customerId;
	
	
	private String techUserId;
	
	
	private String organisationDetailsId;

	
	private String requestSubject;

	
	private String requestDescription;


	private String ticketParentCategory;
	
	
	private String ticketParentCategoryDescription;

	
	private String ticketCategory;
	
	
	private String ticketCategoryDescription;

	
	private String categoryType;

	
	private Long ticketCategoryId;

	
	private String openedby;

	
	private String initiatedBy;

	
	private String modifiedBy;

	
	private Long assignTo;

	
	private String comment;
	
	
	private Boolean showCommentToCustomer;

	
	private String reason;

	
	private Date requestDate;

	
	private Date updateDate;

	
	private Date closedDate;

	
	private Date dueByDate;

	
	private String ticketPriority;

	
	private Boolean isEscalated;

	
	private String orderId;

	
	private Boolean isAttachment;

	
	private String nationality;

	
	private String language;

	
	private String param;
	
	
	private String moduleName;
		
	
	private String agentLevelDataId;

	
	private String techUserRole;

	
	private String orgCode;

	
	private String orgType;

	
	private Organisation assignedOrgVendor;

	
	private Boolean bulkUpdate;

	
	private List<TicketAttachment> ticketAttachments;

	
	private UserTicketRemarks userTicketRemarks;
	
	
	private List<TicketAssignedDetailsDTO> ticketAssignedDetails;
	
	
	private String assignToOrganisation;

	
	private List<UserTicketRemarksAssignmentDTO> userTicketRemarksAssignmentDetails;
	
	
	private String ticketData;
	
	
	private String agentName;
	
	
	private CustomerProfile customerProfile;

	private RegulatoryResponseDTO qcbData;
	
	List<Store> storeList;
	
	private TransactionHistory txnHistory;
	
	private CustomerWallet customerWallet;
	
	public String getRequestDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.requestDate);

        // Extract date components
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1; // Note: Calendar.MONTH is zero-based
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        int hour = calendar.get(Calendar.HOUR_OF_DAY); // 24-hour clock
        int minute = calendar.get(Calendar.MINUTE);
        int second = calendar.get(Calendar.SECOND);
        int millisecond = calendar.get(Calendar.MILLISECOND);

        String outputTimestamp = String.format("%04d-%02d-%02dT%02d:%02d:%02d.%03d+0000", year, month, day, hour, minute, second, millisecond);

		return outputTimestamp;	
	}

}
