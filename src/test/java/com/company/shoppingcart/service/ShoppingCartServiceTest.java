package com.company.shoppingcart.service;

import com.company.shoppingcart.model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ShoppingCartServiceTest {

    @InjectMocks
    private ShoppingCartService shoppingCartService;

    @Test
    void testCreateShoppingCart() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = shoppingCartService.createShoppingCart(client);
        
        assertNotNull(cart);
        assertEquals(client, cart.getClient());
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void testCalculateTotal() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        cart.addItem(ProductType.HIGH_END_PHONE, 1);
        cart.addItem(ProductType.MID_RANGE_PHONE, 2);
        
        double total = shoppingCartService.calculateTotal(cart);
        assertEquals(3100.0, total); // 1500 + (800 * 2)
    }

    @Test
    void testCalculateTotalWithNullCart() {
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.calculateTotal(null);
        });
    }

    @Test
    void testAddItemToCart() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        ShoppingCart result = shoppingCartService.addItemToCart(cart, ProductType.HIGH_END_PHONE, 3);
        
        assertEquals(cart, result);
        assertEquals(3, cart.getItems().get(ProductType.HIGH_END_PHONE).intValue());
    }

    @Test
    void testAddItemToCartWithNullCart() {
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.addItemToCart(null, ProductType.HIGH_END_PHONE, 1);
        });
    }

    @Test
    void testAddItemToCartWithNullProductType() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.addItemToCart(cart, null, 1);
        });
    }

    @Test
    void testAddItemToCartWithInvalidQuantity() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart cart = new ShoppingCart(client);
        
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.addItemToCart(cart, ProductType.HIGH_END_PHONE, 0);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.addItemToCart(cart, ProductType.HIGH_END_PHONE, -1);
        });
    }

    @Test
    void testGetPriceForProduct() {
        IndividualClient individual = new IndividualClient("IND001", "John", "Doe");
        ProfessionalClient highRevenueClient = new ProfessionalClient("PRO001", "Big Corp", null, "BR123", 15000000.0);
        ProfessionalClient lowRevenueClient = new ProfessionalClient("PRO002", "Small Corp", null, "BR456", 5000000.0);
        
        // Individual client prices
        assertEquals(1500.0, shoppingCartService.getPriceForProduct(individual, ProductType.HIGH_END_PHONE));
        assertEquals(800.0, shoppingCartService.getPriceForProduct(individual, ProductType.MID_RANGE_PHONE));
        assertEquals(1200.0, shoppingCartService.getPriceForProduct(individual, ProductType.LAPTOP));
        
        // High revenue professional client prices
        assertEquals(1000.0, shoppingCartService.getPriceForProduct(highRevenueClient, ProductType.HIGH_END_PHONE));
        assertEquals(550.0, shoppingCartService.getPriceForProduct(highRevenueClient, ProductType.MID_RANGE_PHONE));
        assertEquals(900.0, shoppingCartService.getPriceForProduct(highRevenueClient, ProductType.LAPTOP));
        
        // Low revenue professional client prices
        assertEquals(1150.0, shoppingCartService.getPriceForProduct(lowRevenueClient, ProductType.HIGH_END_PHONE));
        assertEquals(600.0, shoppingCartService.getPriceForProduct(lowRevenueClient, ProductType.MID_RANGE_PHONE));
        assertEquals(1000.0, shoppingCartService.getPriceForProduct(lowRevenueClient, ProductType.LAPTOP));
    }

    @Test
    void testGetPriceForProductWithNullClient() {
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.getPriceForProduct(null, ProductType.HIGH_END_PHONE);
        });
    }

    @Test
    void testGetPriceForProductWithNullProductType() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.getPriceForProduct(client, null);
        });
    }

    @Test
    void testGetClientTypeDescriptionForIndividual() {
        IndividualClient client = new IndividualClient("IND001", "John", "Doe");
        String description = shoppingCartService.getClientTypeDescription(client);
        
        assertEquals("Individual Client - John Doe", description);
    }

    @Test
    void testGetClientTypeDescriptionForProfessionalHighRevenue() {
        ProfessionalClient client = new ProfessionalClient("PRO001", "Big Corp", "VAT123", "BR456", 15000000.0);
        String description = shoppingCartService.getClientTypeDescription(client);
        
        assertTrue(description.contains("Professional Client"));
        assertTrue(description.contains("Big Corp"));
        assertTrue(description.contains("15,000,000.00"));
        assertTrue(description.contains("High Revenue"));
    }

    @Test
    void testGetClientTypeDescriptionForProfessionalLowRevenue() {
        ProfessionalClient client = new ProfessionalClient("PRO002", "Small Corp", null, "BR789", 5000000.0);
        String description = shoppingCartService.getClientTypeDescription(client);
        
        assertTrue(description.contains("Professional Client"));
        assertTrue(description.contains("Small Corp"));
        assertTrue(description.contains("5,000,000.00"));
        assertTrue(description.contains("Low Revenue"));
    }

    @Test
    void testGetClientTypeDescriptionWithNullClient() {
        assertThrows(IllegalArgumentException.class, () -> {
            shoppingCartService.getClientTypeDescription(null);
        });
    }
}