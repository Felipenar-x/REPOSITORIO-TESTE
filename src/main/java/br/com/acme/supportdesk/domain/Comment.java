package br.com.acme.supportdesk.domain;

public class Comment extends BaseEntity {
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

    public String getMessage() {
        return message;
    }

    public boolean isInternal() {
        return internal;
    }
}

