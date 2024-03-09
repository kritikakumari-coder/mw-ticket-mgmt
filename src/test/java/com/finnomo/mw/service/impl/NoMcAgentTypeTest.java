package com.finnomo.mw.service.impl;
import com.finnomo.mw.constants.ApplicationConstants;
import com.finnomo.mw.core.model.AgentLevelData;
import com.finnomo.mw.core.model.Ticket;
import com.finnomo.mw.dto.AgentActionDto;
import com.finnomo.mw.dto.AgentActionDto.ApprovalStatus;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import javax.servlet.http.HttpServletRequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

class NoMcAgentTypeTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private com.finnomo.mw.core.repo.AgentLevelDataRepository agentLevelDataRepository;

    private NoMcAgentType noMcAgentType;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        noMcAgentType = new NoMcAgentType();
    }

   
   
    @Test
    void testGetAgentLevelData() {
        // Create a new AgentActionDto object
        AgentActionDto agentActionDto = new AgentActionDto();
    
        // Mock the Ticket object
        Ticket ticket = mock(Ticket.class);
        agentActionDto.setTicket(ticket);
    
        // Create a new AgentLevelData object and set it to agentActionDto
        AgentLevelData agentLevelData = new AgentLevelData();
        agentActionDto.setAgentLevelData(agentLevelData);
    
        // Set L1ApproveStatus on AgentLevelData
        agentLevelData.setL1ApproveStatus("PENDING");
    
        // Set a non-null value for approveStatus
        agentActionDto.setApproveStatus(AgentActionDto.ApprovalStatus.PENDING);
    
        // Mock AgentLevelDataRepository
        when(agentLevelDataRepository.findByAgentLevelId(anyLong())).thenReturn(null);
    
        // Call the method
        AgentLevelData result = noMcAgentType.getAgentLevelData(request, agentActionDto);
    
        // Verify behavior
        assertEquals("PENDING", result.getL1ApproveStatus());
    }
    

    @Test
    void testIsRequestCompleted() {
        // Call the method
        boolean result = noMcAgentType.isRequestCompleted(request, new com.finnomo.mw.dto.AgentActionDto());

        // Verify behavior
        assertEquals(true, result);
    }

    @Test
    void testSetUpdateTicketFields() {
        // Mock AgentActionDto and Ticket
        com.finnomo.mw.dto.AgentActionDto agentActionDto = new com.finnomo.mw.dto.AgentActionDto();
        agentActionDto.setAgentLevelData(new com.finnomo.mw.core.model.AgentLevelData());
        agentActionDto.getAgentLevelData().setL1ApproveStatus("APPROVED");
        agentActionDto.setApproveStatus(ApprovalStatus.APPROVED);
        Ticket ticket = new Ticket();

        // Call the method
        noMcAgentType.setUpdateTicketFields(request, agentActionDto, ticket);

        // Verify behavior
        assertEquals("APPROVED", ticket.getL1Status());
        assertEquals("APPROVED", ticket.getL2Status());
        assertEquals(ApplicationConstants.CLOSED_STATUS, ticket.getTicketStatus());
    }
}
