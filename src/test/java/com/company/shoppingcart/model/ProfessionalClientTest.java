package com.company.shoppingcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProfessionalClientTest {

    @Test
    void testProfessionalClientCreation() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", "VAT123", "BR456", 15000000.0);
        
        assertEquals("PRO001", client.getClientId());
        assertEquals("Tech Corp", client.getCompanyName());
        assertEquals("VAT123", client.getVatNumber());
        assertEquals("BR456", client.getBusinessRegistrationNumber());
        assertEquals(15000000.0, client.getAnnualRevenue());
        assertTrue(client.isProfessional());
    }

    @Test
    void testProfessionalClientHighRevenue() {
        ProfessionalClient highRevenueClient = new ProfessionalClient("PRO001", "Big Corp", null, "BR123", 15000000.0);
        ProfessionalClient lowRevenueClient = new ProfessionalClient("PRO002", "Small Corp", null, "BR456", 5000000.0);
        
        assertTrue(highRevenueClient.isHighRevenue());
        assertFalse(lowRevenueClient.isHighRevenue());
    }

    @Test
    void testProfessionalClientSetters() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", "VAT123", "BR456", 15000000.0);
        
        client.setClientId("PRO002");
        client.setCompanyName("New Corp");
        client.setVatNumber("VAT789");
        client.setBusinessRegistrationNumber("BR789");
        client.setAnnualRevenue(20000000.0);
        
        assertEquals("PRO002", client.getClientId());
        assertEquals("New Corp", client.getCompanyName());
        assertEquals("VAT789", client.getVatNumber());
        assertEquals("BR789", client.getBusinessRegistrationNumber());
        assertEquals(20000000.0, client.getAnnualRevenue());
    }

    @Test
    void testProfessionalClientToString() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", "VAT123", "BR456", 15000000.0);
        String result = client.toString();
        
        assertTrue(result.contains("ProfessionalClient"));
        assertTrue(result.contains("PRO001"));
        assertTrue(result.contains("Tech Corp"));
        assertTrue(result.contains("VAT123"));
        assertTrue(result.contains("BR456"));
        assertTrue(result.contains("1.5E7"));
    }

    @Test
    void testProfessionalClientWithNullVat() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Tech Corp", null, "BR456", 15000000.0);
        assertNull(client.getVatNumber());
        assertEquals("Tech Corp", client.getCompanyName());
    }
}