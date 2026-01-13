package com.salim.helpdesk.repository;

import com.salim.helpdesk.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Get all tickets created by a specific requester
    List<Ticket> findByRequesterId(Long requesterId);

    // Get all tickets assigned to a specific agent
    List<Ticket> findByAssignedAgentId(Long agentId);
}
