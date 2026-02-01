package com.company.shoppingcart;

import com.company.shoppingcart.model.*;
import com.company.shoppingcart.service.ShoppingCartService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ShoppingCartApplicationTests {

    @Autowired
    private ShoppingCartService shoppingCartService;

    @Test
    void contextLoads() {
        // This test verifies that the Spring context loads successfully
        assertNotNull(shoppingCartService);
    }

    @Test
    void testFullShoppingCartFlow() {
        // Test the complete flow: create client, create cart, add items, calculate total
        IndividualClient client = new IndividualClient("TEST001", "Test", "User");
        ShoppingCart cart = shoppingCartService.createShoppingCart(client);
        
        // Add items
        shoppingCartService.addItemToCart(cart, ProductType.HIGH_END_PHONE, 1);
        shoppingCartService.addItemToCart(cart, ProductType.MID_RANGE_PHONE, 2);
        shoppingCartService.addItemToCart(cart, ProductType.LAPTOP, 1);
        
        // Calculate total
        double total = shoppingCartService.calculateTotal(cart);
        
        // Expected: 1500 + (800 * 2) + 1200 = 4300
        assertEquals(4300.0, total);
        
        // Verify client description
        String description = shoppingCartService.getClientTypeDescription(client);
        assertEquals("Individual Client - Test User", description);
    }

    @Test
    void testProfessionalClientPricing() {
        ProfessionalClient highRevenueClient = new ProfessionalClient("PRO_TEST001", "Big Company", null, "BR123", 15000000.0);
        ShoppingCart cart = shoppingCartService.createShoppingCart(highRevenueClient);
        
        shoppingCartService.addItemToCart(cart, ProductType.HIGH_END_PHONE, 2);
        shoppingCartService.addItemToCart(cart, ProductType.LAPTOP, 3);
        
        // Expected: (1000 * 2) + (900 * 3) = 2000 + 2700 = 4700
        assertEquals(4700.0, shoppingCartService.calculateTotal(cart));
        
        String description = shoppingCartService.getClientTypeDescription(highRevenueClient);
        assertTrue(description.contains("High Revenue"));
    }
}