package com.company.shoppingcart.demo;

import com.company.shoppingcart.model.IndividualClient;
import com.company.shoppingcart.model.ProductType;
import com.company.shoppingcart.model.ProfessionalClient;
import com.company.shoppingcart.model.ShoppingCart;
import com.company.shoppingcart.service.ShoppingCartService;

public class DemoApplication {
    public static void main(String[] args) {
        System.out.println("=== Shopping Cart Calculator Demo ===\n");
        
        ShoppingCartService service = new ShoppingCartService();
        
        // Test Individual Client
        System.out.println("1. Individual Client Example:");
        IndividualClient individual = new IndividualClient("IND001", "John", "Doe");
        ShoppingCart individualCart = service.createShoppingCart(individual);
        
        service.addItemToCart(individualCart, ProductType.HIGH_END_PHONE, 1);
        service.addItemToCart(individualCart, ProductType.MID_RANGE_PHONE, 2);
        service.addItemToCart(individualCart, ProductType.LAPTOP, 1);
        
        System.out.println("Client: " + service.getClientTypeDescription(individual));
        System.out.println("Items: " + individualCart.getItems());
        System.out.println("Total: €" + individualCart.calculateTotal());
        System.out.println();
        
        // Test Professional Client (High Revenue)
        System.out.println("2. Professional Client (High Revenue) Example:");
        ProfessionalClient highRevenueProf = new ProfessionalClient("PRO001", "Big Tech Corp", "VAT123", "BR456", 15000000.0);
        ShoppingCart highRevenueCart = service.createShoppingCart(highRevenueProf);
        
        service.addItemToCart(highRevenueCart, ProductType.HIGH_END_PHONE, 2);
        service.addItemToCart(highRevenueCart, ProductType.LAPTOP, 3);
        
        System.out.println("Client: " + service.getClientTypeDescription(highRevenueProf));
        System.out.println("Items: " + highRevenueCart.getItems());
        System.out.println("Total: €" + highRevenueCart.calculateTotal());
        System.out.println();
        
        // Test Professional Client (Low Revenue)
        System.out.println("3. Professional Client (Low Revenue) Example:");
        ProfessionalClient lowRevenueProf = new ProfessionalClient("PRO002", "Small Business", null, "BR789", 5000000.0);
        ShoppingCart lowRevenueCart = service.createShoppingCart(lowRevenueProf);
        
        service.addItemToCart(lowRevenueCart, ProductType.MID_RANGE_PHONE, 5);
        
        System.out.println("Client: " + service.getClientTypeDescription(lowRevenueProf));
        System.out.println("Items: " + lowRevenueCart.getItems());
        System.out.println("Total: €" + lowRevenueCart.calculateTotal());
        System.out.println();
        
        // Show pricing differences
        System.out.println("4. Price Comparison for High-End Phone:");
        System.out.println("Individual: €" + ProductType.HIGH_END_PHONE.getIndividualPrice());
        System.out.println("Professional (High Revenue): €" + ProductType.HIGH_END_PHONE.getProfessionalHighRevenuePrice());
        System.out.println("Professional (Low Revenue): €" + ProductType.HIGH_END_PHONE.getProfessionalLowRevenuePrice());
    }
}