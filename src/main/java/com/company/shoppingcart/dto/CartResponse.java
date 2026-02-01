package com.company.shoppingcart.dto;

import java.util.Map;

public class CartResponse {
    private String clientId;
    private String clientDescription;
    private Map<String, Integer> items;
    private double total;
    private String currency = "EUR";

    public CartResponse() {}

    public CartResponse(String clientId, String clientDescription, Map<String, Integer> items, double total) {
        this.clientId = clientId;
        this.clientDescription = clientDescription;
        this.items = items;
        this.total = total;
    }

    // Getters and setters
    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientDescription() {
        return clientDescription;
    }

    public void setClientDescription(String clientDescription) {
        this.clientDescription = clientDescription;
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    public void setItems(Map<String, Integer> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}