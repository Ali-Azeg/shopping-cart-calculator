package com.company.shoppingcart.service;

import com.company.shoppingcart.model.*;
import org.springframework.stereotype.Service;

@Service
public class ShoppingCartService {

    public ShoppingCart createShoppingCart(Client client) {
        return new ShoppingCart(client);
    }

    public double calculateTotal(ShoppingCart shoppingCart) {
        if (shoppingCart == null) {
            throw new IllegalArgumentException("Shopping cart cannot be null");
        }
        return shoppingCart.calculateTotal();
    }

    public ShoppingCart addItemToCart(ShoppingCart shoppingCart, ProductType productType, int quantity) {
        if (shoppingCart == null) {
            throw new IllegalArgumentException("Shopping cart cannot be null");
        }
        if (productType == null) {
            throw new IllegalArgumentException("Product type cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        
        shoppingCart.addItem(productType, quantity);
        return shoppingCart;
    }

    public double getPriceForProduct(Client client, ProductType productType) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        if (productType == null) {
            throw new IllegalArgumentException("Product type cannot be null");
        }
        return productType.getPrice(client);
    }

    public String getClientTypeDescription(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        
        if (client.isProfessional()) {
            ProfessionalClient profClient = (ProfessionalClient) client;
            return String.format("Professional Client - %s (Revenue: €%,.2f%s)", 
                profClient.getCompanyName(), 
                profClient.getAnnualRevenue(),
                profClient.isHighRevenue() ? " - High Revenue (>€10M)" : " - Low Revenue (≤€10M)");
        } else {
            IndividualClient indClient = (IndividualClient) client;
            return String.format("Individual Client - %s %s", 
                indClient.getFirstName(), indClient.getLastName());
        }
    }
}