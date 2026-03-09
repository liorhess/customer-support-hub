package com.support.hub.dto;

import com.support.hub.model.ticket.Ticket;
import lombok.Data;

@Data
public class TicketResponse {
    private Long id;
    private String title;
    private String description;
    private String customerUsername;

    public TicketResponse(Ticket ticket) {
        this.id = ticket.getId();
        this.title = ticket.getTitle();
        this.description = ticket.getDescription();
        if (ticket.getCustomer() != null) {
            this.customerUsername = ticket.getCustomer().getUsername();
        }
    }
}