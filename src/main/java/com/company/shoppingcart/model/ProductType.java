package com.company.shoppingcart.model;

public enum ProductType {
    HIGH_END_PHONE(1500.0, 1000.0, 1150.0),
    MID_RANGE_PHONE(800.0, 550.0, 600.0),
    LAPTOP(1200.0, 900.0, 1000.0);

    private final double individualPrice;
    private final double professionalHighRevenuePrice;
    private final double professionalLowRevenuePrice;

    ProductType(double individualPrice, double professionalHighRevenuePrice, double professionalLowRevenuePrice) {
        this.individualPrice = individualPrice;
        this.professionalHighRevenuePrice = professionalHighRevenuePrice;
        this.professionalLowRevenuePrice = professionalLowRevenuePrice;
    }

    public double getPrice(Client client) {
        if (client.isProfessional()) {
            ProfessionalClient professionalClient = (ProfessionalClient) client;
            return professionalClient.isHighRevenue() ? professionalHighRevenuePrice : professionalLowRevenuePrice;
        }
        return individualPrice;
    }

    public double getIndividualPrice() {
        return individualPrice;
    }

    public double getProfessionalHighRevenuePrice() {
        return professionalHighRevenuePrice;
    }

    public double getProfessionalLowRevenuePrice() {
        return professionalLowRevenuePrice;
    }
}