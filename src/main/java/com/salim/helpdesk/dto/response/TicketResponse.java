package com.salim.helpdesk.dto.response;

import com.salim.helpdesk.model.Priority;
import com.salim.helpdesk.model.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TicketResponse {

    private Long id;
    private String title;
    private String description;
    private Priority priority;
    private TicketStatus status;
    private String requesterEmail;
    private String agentEmail;
}
