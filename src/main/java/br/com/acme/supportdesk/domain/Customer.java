package br.com.acme.supportdesk.domain;

public class Customer extends User {
    private String companyName;
    private String planName;

    public Customer(String id, String name, String email, String companyName, String planName) {
        super(id, name, email);
        this.companyName = companyName;
        this.planName = planName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getPlanName() {
        return planName;
    }
}

