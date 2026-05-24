package br.com.acme.supportdesk.domain;

import java.time.Instant;

public abstract class BaseEntity {
    protected String id;
    protected Instant createdAt;

    public BaseEntity(String id) {
        this.id = id;
        this.createdAt = Instant.now();
    }

    public String getId() {
        return id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

