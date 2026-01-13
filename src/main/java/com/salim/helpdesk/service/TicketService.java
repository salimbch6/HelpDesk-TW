package com.salim.helpdesk.service;

import com.salim.helpdesk.model.Ticket;
import com.salim.helpdesk.model.User;
import com.salim.helpdesk.model.Priority;
import com.salim.helpdesk.repository.TicketRepository;
import com.salim.helpdesk.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    // Create a ticket (REQUESTER)
    public Ticket createTicket(Long requesterId, String title, String description, Priority priority) {

        User requester = userRepository.findById(requesterId)
                .orElseThrow(() -> new RuntimeException("Requester not found"));

        Ticket ticket = Ticket.builder()
                .title(title)
                .description(description)
                .priority(priority)
                .requester(requester)
                .build();

        return ticketRepository.save(ticket);
    }

    // Get all tickets
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    // Assign agent to ticket
    public Ticket assignAgent(Long ticketId, Long agentId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        User agent = userRepository.findById(agentId)
                .orElseThrow(() -> new RuntimeException("Agent not found"));

        ticket.setAssignedAgent(agent);
        return ticketRepository.save(ticket);
    }
}
