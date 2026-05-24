package br.com.acme.supportdesk.api;

import br.com.acme.supportdesk.domain.Customer;
import br.com.acme.supportdesk.domain.Ticket;
import br.com.acme.supportdesk.service.TicketService;

public class TicketController {
    private TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public Ticket createTicket(Customer customer, String subject, String category) {
        return ticketService.openTicket(customer, subject, category);
    }
}

