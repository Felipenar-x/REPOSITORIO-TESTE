package br.com.acme.supportdesk.domain;

public class SupportAgent extends User implements Assignable {
    private String team;
    private int openTicketLimit;

    public SupportAgent(String id, String name, String email, String team, int openTicketLimit) {
        super(id, name, email);
        this.team = team;
        this.openTicketLimit = openTicketLimit;
    }

    public String getTeam() {
        return team;
    }

    public boolean canHandle(String category) {
        return category != null && category.equalsIgnoreCase(team);
    }

    public int getOpenTicketLimit() {
        return openTicketLimit;
    }
}

