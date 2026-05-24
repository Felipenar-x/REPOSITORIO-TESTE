package br.com.acme.supportdesk;

import br.com.acme.supportdesk.api.TicketController;
import br.com.acme.supportdesk.domain.Customer;
import br.com.acme.supportdesk.notification.EmailNotificationGateway;
import br.com.acme.supportdesk.repository.InMemoryTicketRepository;
import br.com.acme.supportdesk.service.TicketService;

public class SupportDeskApplication {
    public static void main(String[] args) {
        InMemoryTicketRepository repository = new InMemoryTicketRepository();
        EmailNotificationGateway gateway = new EmailNotificationGateway("support@acme.example");
        TicketService service = new TicketService(repository, gateway);
        TicketController controller = new TicketController(service);
        Customer customer = new Customer("cus-1", "Ana Cliente", "ana@example.com", "Acme", "Pro");

        controller.createTicket(customer, "Cannot access invoice", "billing");
    }
}

