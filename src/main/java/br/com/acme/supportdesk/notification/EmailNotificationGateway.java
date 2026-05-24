package br.com.acme.supportdesk.notification;

import br.com.acme.supportdesk.domain.SupportAgent;
import br.com.acme.supportdesk.domain.Ticket;

public class EmailNotificationGateway implements NotificationGateway {
    private String senderAddress;

    public EmailNotificationGateway(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public void sendTicketCreated(Ticket ticket) {
        System.out.println("Ticket created by " + senderAddress + ": " + ticket.getId());
    }

    public void sendTicketAssigned(Ticket ticket, SupportAgent agent) {
        System.out.println("Ticket " + ticket.getId() + " assigned to " + agent.getName());
    }
}

