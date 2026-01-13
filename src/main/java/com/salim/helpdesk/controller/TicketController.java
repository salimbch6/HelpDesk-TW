package com.salim.helpdesk.controller;

import com.salim.helpdesk.dto.request.CreateTicketRequest;
import com.salim.helpdesk.dto.response.TicketResponse;
import com.salim.helpdesk.model.Ticket;
import com.salim.helpdesk.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(@RequestBody CreateTicketRequest request) {

        Ticket ticket = ticketService.createTicket(
                request.getRequesterId(),
                request.getTitle(),
                request.getDescription(),
                request.getPriority()
        );

        return ResponseEntity.ok(toResponse(ticket));
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> getAllTickets() {
        return ResponseEntity.ok(
                ticketService.getAllTickets()
                        .stream()
                        .map(this::toResponse)
                        .toList()
        );
    }

    private TicketResponse toResponse(Ticket ticket) {
        return new TicketResponse(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getPriority(),
                ticket.getStatus(),
                ticket.getRequester().getEmail(),
                ticket.getAssignedAgent() != null
                        ? ticket.getAssignedAgent().getEmail()
                        : null
        );
    }
}
