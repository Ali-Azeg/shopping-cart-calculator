package com.company.shoppingcart.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void testShoppingCartCreation() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        assertEquals(client, cart.getClient());
        assertTrue(cart.getItems().isEmpty());
        assertEquals(0.0, cart.calculateTotal());
    }

    @Test
    void testAddItem() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 2);
        assertEquals(1, cart.getItems().size());
        assertEquals(2, cart.getItems().get(ProductType.HIGH_END_PHONE).intValue());
    }

    @Test
    void testAddMultipleItems() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        cart.addItem(ProductType.MID_RANGE_PHONE, 3);
        cart.addItem(ProductType.LAPTOP, 2);
        
        assertEquals(3, cart.getItems().size());
        assertEquals(1, cart.getItems().get(ProductType.HIGH_END_PHONE).intValue());
        assertEquals(3, cart.getItems().get(ProductType.MID_RANGE_PHONE).intValue());
        assertEquals(2, cart.getItems().get(ProductType.LAPTOP).intValue());
    }

    @Test
    void testAddItemWithInvalidQuantity() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        assertThrows(IllegalArgumentException.class, () -> {
            cart.addItem(ProductType.HIGH_END_PHONE, 0);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            cart.addItem(ProductType.HIGH_END_PHONE, -1);
        });
    }

    @Test
    void testCalculateTotalForIndividualClient() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1); // €1500
        cart.addItem(ProductType.MID_RANGE_PHONE, 2); // €800 * 2 = €1600
        cart.addItem(ProductType.LAPTOP, 1); // €1200
        
        assertEquals(4300.0, cart.calculateTotal());
    }

    @Test
    void testCalculateTotalForProfessionalHighRevenueClient() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Big Corp", null, "BR123", 15000000.0);
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1); // €1000
        cart.addItem(ProductType.MID_RANGE_PHONE, 2); // €550 * 2 = €1100
        cart.addItem(ProductType.LAPTOP, 1); // €900
        
        assertEquals(3000.0, cart.calculateTotal());
    }

    @Test
    void testCalculateTotalForProfessionalLowRevenueClient() {
        ProfessionalClient client = new ProfessionalClient("PRO002", "Small Corp", null, "BR456", 5000000.0);
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1); // €1150
        cart.addItem(ProductType.MID_RANGE_PHONE, 2); // €600 * 2 = €1200
        cart.addItem(ProductType.LAPTOP, 1); // €1000
        
        assertEquals(3350.0, cart.calculateTotal());
    }

    @Test
    void testUpdateItemQuantity() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        assertEquals(1, cart.getItems().get(ProductType.HIGH_END_PHONE).intValue());
        
        cart.updateItemQuantity(ProductType.HIGH_END_PHONE, 5);
        assertEquals(5, cart.getItems().get(ProductType.HIGH_END_PHONE).intValue());
        
        cart.updateItemQuantity(ProductType.HIGH_END_PHONE, 0);
        assertFalse(cart.getItems().containsKey(ProductType.HIGH_END_PHONE));
    }

    @Test
    void testRemoveItem() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        assertTrue(cart.getItems().containsKey(ProductType.HIGH_END_PHONE));
        
        cart.removeItem(ProductType.HIGH_END_PHONE);
        assertFalse(cart.getItems().containsKey(ProductType.HIGH_END_PHONE));
    }

    @Test
    void testGetTotalItems() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        cart.addItem(ProductType.MID_RANGE_PHONE, 3);
        cart.addItem(ProductType.LAPTOP, 2);
        
        assertEquals(6, cart.getTotalItems());
    }

    @Test
    void testClearCart() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        cart.addItem(ProductType.MID_RANGE_PHONE, 2);
        assertFalse(cart.getItems().isEmpty());
        
        cart.clear();
        assertTrue(cart.getItems().isEmpty());
        assertEquals(0.0, cart.calculateTotal());
    }

    @Test
    void testToString() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        
        String result = cart.toString();
        assertTrue(result.contains("ShoppingCart"));
        assertTrue(result.contains("IND001"));
        assertTrue(result.contains("HIGH_END_PHONE"));
        assertTrue(result.contains("1500.0"));
    }
}