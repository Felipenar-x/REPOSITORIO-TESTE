package br.com.acme.supportdesk.domain;

import java.util.ArrayList;
import java.util.List;

public class Ticket extends BaseEntity {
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
        this.comments = new ArrayList<>();
    }

    public void assignTo(SupportAgent agent) {
        this.assignee = agent;
        this.status = "IN_PROGRESS";
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public void close() {
        this.status = "CLOSED";
    }

    public String getStatus() {
        return status;
    }
}

