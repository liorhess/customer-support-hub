package com.support.hub.controller;
import com.support.hub.dto.TicketRequest;
import com.support.hub.dto.TicketResponse;
import com.support.hub.model.user.Role;
import com.support.hub.model.user.User;
import com.support.hub.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.support.hub.config.SecurityConstants.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    @PreAuthorize(HAS_ROLE_CUSTOMER)
    public TicketResponse create(@Valid @RequestBody TicketRequest request, @AuthenticationPrincipal User user) {
        return new TicketResponse(ticketService.createTicket(request.getTitle(), request.getDescription(), user));
    }

    @GetMapping("/get-agent-customers-tickets")
    @PreAuthorize(HAS_ANY_STAFF)
    public List<TicketResponse> getAgentCustomersTickets(
            @AuthenticationPrincipal User currentUser,
            @RequestParam(required = false) Long agentId) {
        
        if (currentUser.getRole() == Role.ADMIN) {
            if (agentId != null) {
                return ticketService.getTicketsForAgent(agentId).stream()
                        .map(TicketResponse::new)
                        .collect(Collectors.toList());
            }
            return ticketService.getAllTickets().stream()
                    .map(TicketResponse::new)
                    .collect(Collectors.toList());
        }
        
        return ticketService.getTicketsForAgent(currentUser.getId()).stream()
                .map(TicketResponse::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/get-customer-tickets")
    @PreAuthorize(HAS_ROLE_CUSTOMER)
    public List<TicketResponse> getCustomerTickets(@AuthenticationPrincipal User customer) {
        return ticketService.getTicketsForCustomer(customer.getId()).stream()
                .map(TicketResponse::new)
                .collect(Collectors.toList());
    }
}