package com.support.hub.repository;

import com.support.hub.model.ticket.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByCustomerId(Long customerId);
    List<Ticket> findByCustomerAgentId(Long agentId);
}