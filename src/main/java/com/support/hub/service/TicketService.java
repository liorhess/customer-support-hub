package com.support.hub.service;

import com.support.hub.model.ticket.Ticket;
import com.support.hub.model.user.User;
import com.support.hub.repository.TicketRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket createTicket(String title, String description, User customer) {
        Ticket ticket = Ticket.builder()
                .title(title)
                .description(description)
                .customer(customer)
                .build();
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getTicketsForAgent(Long agentId) {
        return ticketRepository.findByCustomerAgentId(agentId);
    }

    public List<Ticket> getTicketsForCustomer(Long customerId) {
        return ticketRepository.findByCustomerId(customerId);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
}