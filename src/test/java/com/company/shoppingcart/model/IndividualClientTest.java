package com.company.shoppingcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IndividualClientTest {

    @Test
    void testIndividualClientCreation() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        
        assertEquals("IND001", client.getClientId());
        assertEquals("John", client.getFirstName());
        assertEquals("Doe", client.getLastName());
        assertFalse(client.isProfessional());
    }

    @Test
    void testIndividualClientSetters() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        
        client.setClientId("IND002");
        client.setFirstName("Jane");
        client.setLastName("Smith");
        
        assertEquals("IND002", client.getClientId());
        assertEquals("Jane", client.getFirstName());
        assertEquals("Smith", client.getLastName());
    }

    @Test
    void testIndividualClientToString() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        String result = client.toString();
        
        assertTrue(result.contains("IndividualClient"));
        assertTrue(result.contains("IND001"));
        assertTrue(result.contains("John"));
        assertTrue(result.contains("Doe"));
    }
}