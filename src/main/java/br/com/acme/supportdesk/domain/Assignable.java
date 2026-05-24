package br.com.acme.supportdesk.domain;

public interface Assignable {
    boolean canHandle(String category);
}

