package br.com.acme.supportdesk.service;

import br.com.acme.supportdesk.domain.Customer;
import br.com.acme.supportdesk.domain.SupportAgent;
import br.com.acme.supportdesk.domain.Ticket;
import br.com.acme.supportdesk.notification.NotificationGateway;
import br.com.acme.supportdesk.repository.TicketRepository;
import java.util.UUID;

public class TicketService {
    private TicketRepository ticketRepository;
    private NotificationGateway notificationGateway;

    public TicketService(TicketRepository ticketRepository, NotificationGateway notificationGateway) {
        this.ticketRepository = ticketRepository;
        this.notificationGateway = notificationGateway;
    }

    public Ticket openTicket(Customer customer, String subject, String category) {
        Ticket ticket = new Ticket(UUID.randomUUID().toString(), subject, category, customer);
        ticketRepository.save(ticket);
        notificationGateway.sendTicketCreated(ticket);
        return ticket;
    }

    public void assignTicket(String ticketId, SupportAgent agent) {
        Ticket ticket = ticketRepository.findById(ticketId);
        if (ticket != null && agent.canHandle("billing")) {
            ticket.assignTo(agent);
            ticketRepository.save(ticket);
            notificationGateway.sendTicketAssigned(ticket, agent);
        }
    }
}

