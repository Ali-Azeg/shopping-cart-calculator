package com.company.shoppingcart.model;

public class ProfessionalClient extends Client {
    private String companyName;
    private String vatNumber; // Optional
    private String businessRegistrationNumber;
    private double annualRevenue;

    public ProfessionalClient(String clientId, String companyName, String vatNumber, 
                            String businessRegistrationNumber, double annualRevenue) {
        super(clientId);
        this.companyName = companyName;
        this.vatNumber = vatNumber;
        this.businessRegistrationNumber = businessRegistrationNumber;
        this.annualRevenue = annualRevenue;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getVatNumber() {
        return vatNumber;
    }

    public void setVatNumber(String vatNumber) {
        this.vatNumber = vatNumber;
    }

    public String getBusinessRegistrationNumber() {
        return businessRegistrationNumber;
    }

    public void setBusinessRegistrationNumber(String businessRegistrationNumber) {
        this.businessRegistrationNumber = businessRegistrationNumber;
    }

    public double getAnnualRevenue() {
        return annualRevenue;
    }

    public void setAnnualRevenue(double annualRevenue) {
        this.annualRevenue = annualRevenue;
    }

    @Override
    public boolean isProfessional() {
        return true;
    }

    public boolean isHighRevenue() {
        return annualRevenue > 10_000_000;
    }

    @Override
    public String toString() {
        return "ProfessionalClient{" +
                "clientId='" + clientId + '\'' +
                ", companyName='" + companyName + '\'' +
                ", vatNumber='" + vatNumber + '\'' +
                ", businessRegistrationNumber='" + businessRegistrationNumber + '\'' +
                ", annualRevenue=" + annualRevenue +
                '}';
    }
}