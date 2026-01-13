package com.salim.helpdesk.dto.request;

import com.salim.helpdesk.model.Priority;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTicketRequest {
    private Long requesterId;
    private String title;
    private String description;
    private Priority priority;
}
