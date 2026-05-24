package br.com.acme.supportdesk.repository;

import br.com.acme.supportdesk.domain.Ticket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryTicketRepository implements TicketRepository {
    private Map<String, Ticket> tickets;

    public InMemoryTicketRepository() {
        this.tickets = new HashMap<>();
    }

    public Ticket findById(String id) {
        return tickets.get(id);
    }

    public List<Ticket> findOpenTickets() {
        return new ArrayList<>(tickets.values());
    }

    public void save(Ticket ticket) {
        tickets.put(ticket.getId(), ticket);
    }
}

