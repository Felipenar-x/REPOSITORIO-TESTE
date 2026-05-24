abstract class BaseEntity {
    protected String id;
    protected Instant createdAt;

    public BaseEntity(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

class User extends BaseEntity {
    private String name;
    private String email;

    public User(String id, String name, String email) {
        super(id);
        this.name = name;
        this.email = email;
    }
}

class Customer extends User {
    private String companyName;
    private String planName;

    public Customer(String id, String name, String email, String companyName, String planName) {
        super(id, name, email);
        this.companyName = companyName;
        this.planName = planName;
    }
}

interface Assignable {
    boolean canHandle(String category);
}

class SupportAgent extends User implements Assignable {
    private String team;
    private int openTicketLimit;

    public SupportAgent(String id, String name, String email, String team, int openTicketLimit) {
        super(id, name, email);
        this.team = team;
        this.openTicketLimit = openTicketLimit;
    }

    public boolean canHandle(String category) {
        return true;
    }
}

class Ticket extends BaseEntity {
    private String subject;
    private String category;
    private String status;
    private Customer requester;
    private SupportAgent assignee;
    private List<Comment> comments;

    public Ticket(String id, String subject, String category, Customer requester) {
        super(id);
        this.subject = subject;
        this.category = category;
        this.requester = requester;
        this.status = "OPEN";
    }

    public void assignTo(SupportAgent agent) {
        this.assignee = agent;
    }

    public void close() {
        this.status = "CLOSED";
    }
}

class Comment extends BaseEntity {
    private Ticket ticket;
    private User author;
    private String message;
    private boolean internal;

    public Comment(String id, Ticket ticket, User author, String message, boolean internal) {
        super(id);
        this.ticket = ticket;
        this.author = author;
        this.message = message;
        this.internal = internal;
    }
}

interface TicketRepository {
    Ticket findById(String id);

    List<Ticket> findOpenTickets();

    void save(Ticket ticket);
}

interface NotificationGateway {
    void sendTicketCreated(Ticket ticket);

    void sendTicketAssigned(Ticket ticket, SupportAgent agent);
}

class TicketService {
    private TicketRepository ticketRepository;
    private NotificationGateway notificationGateway;

    public TicketService(TicketRepository ticketRepository, NotificationGateway notificationGateway) {
        this.ticketRepository = ticketRepository;
        this.notificationGateway = notificationGateway;
    }

    public Ticket openTicket(Customer customer, String subject, String category) {
        return null;
    }

    public void assignTicket(String ticketId, SupportAgent agent) {
    }
}

