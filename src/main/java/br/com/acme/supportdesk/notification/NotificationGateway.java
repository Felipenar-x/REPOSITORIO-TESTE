package br.com.acme.supportdesk.notification;

import br.com.acme.supportdesk.domain.SupportAgent;
import br.com.acme.supportdesk.domain.Ticket;

public interface NotificationGateway {
    void sendTicketCreated(Ticket ticket);

    void sendTicketAssigned(Ticket ticket, SupportAgent agent);
}

