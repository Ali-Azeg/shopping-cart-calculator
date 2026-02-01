package com.company.shoppingcart.model;

public abstract class Client {
    protected String clientId;

    public Client(String clientId) {
        this.clientId = clientId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public abstract boolean isProfessional();
}