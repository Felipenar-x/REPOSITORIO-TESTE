package br.com.acme.supportdesk.repository;

import br.com.acme.supportdesk.domain.Ticket;
import java.util.List;

public interface TicketRepository {
    Ticket findById(String id);

    List<Ticket> findOpenTickets();

    void save(Ticket ticket);
}

