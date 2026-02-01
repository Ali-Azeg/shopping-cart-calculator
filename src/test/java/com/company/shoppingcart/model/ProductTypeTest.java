package com.company.shoppingcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTypeTest {

    @Test
    void testProductTypePricesForIndividualClient() {
        IndividualClient individual = new IndividualClient("IND001", "John", "Doe");
        
        assertEquals(1500.0, ProductType.HIGH_END_PHONE.getPrice(individual));
        assertEquals(800.0, ProductType.MID_RANGE_PHONE.getPrice(individual));
        assertEquals(1200.0, ProductType.LAPTOP.getPrice(individual));
    }

    @Test
    void testProductTypePricesForProfessionalHighRevenueClient() {
        ProfessionalClient highRevenueClient = new ProfessionalClient("PRO001", "Big Corp", null, "BR123", 15000000.0);
        
        assertEquals(1000.0, ProductType.HIGH_END_PHONE.getPrice(highRevenueClient));
        assertEquals(550.0, ProductType.MID_RANGE_PHONE.getPrice(highRevenueClient));
        assertEquals(900.0, ProductType.LAPTOP.getPrice(highRevenueClient));
    }

    @Test
    void testProductTypePricesForProfessionalLowRevenueClient() {
        ProfessionalClient lowRevenueClient = new ProfessionalClient("PRO002", "Small Corp", null, "BR456", 5000000.0);
        
        assertEquals(1150.0, ProductType.HIGH_END_PHONE.getPrice(lowRevenueClient));
        assertEquals(600.0, ProductType.MID_RANGE_PHONE.getPrice(lowRevenueClient));
        assertEquals(1000.0, ProductType.LAPTOP.getPrice(lowRevenueClient));
    }

    @Test
    void testGetIndividualPrices() {
        assertEquals(1500.0, ProductType.HIGH_END_PHONE.getIndividualPrice());
        assertEquals(800.0, ProductType.MID_RANGE_PHONE.getIndividualPrice());
        assertEquals(1200.0, ProductType.LAPTOP.getIndividualPrice());
    }

    @Test
    void testGetProfessionalHighRevenuePrices() {
        assertEquals(1000.0, ProductType.HIGH_END_PHONE.getProfessionalHighRevenuePrice());
        assertEquals(550.0, ProductType.MID_RANGE_PHONE.getProfessionalHighRevenuePrice());
        assertEquals(900.0, ProductType.LAPTOP.getProfessionalHighRevenuePrice());
    }

    @Test
    void testGetProfessionalLowRevenuePrices() {
        assertEquals(1150.0, ProductType.HIGH_END_PHONE.getProfessionalLowRevenuePrice());
        assertEquals(600.0, ProductType.MID_RANGE_PHONE.getProfessionalLowRevenuePrice());
        assertEquals(1000.0, ProductType.LAPTOP.getProfessionalLowRevenuePrice());
    }
}