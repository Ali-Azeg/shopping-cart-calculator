package com.company.shoppingcart.model;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Client client;
    private Map<ProductType, Integer> items;

    public ShoppingCart(Client client) {
        this.client = client;
        this.items = new HashMap<>();
    }

    public void addItem(ProductType productType, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        items.put(productType, items.getOrDefault(productType, 0) + quantity);
    }

    public void removeItem(ProductType productType) {
        items.remove(productType);
    }

    public void updateItemQuantity(ProductType productType, int quantity) {
        if (quantity <= 0) {
            items.remove(productType);
        } else {
            items.put(productType, quantity);
        }
    }

    public Map<ProductType, Integer> getItems() {
        return new HashMap<>(items);
    }

    public Client getClient() {
        return client;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Map.Entry<ProductType, Integer> entry : items.entrySet()) {
            ProductType productType = entry.getKey();
            int quantity = entry.getValue();
            double price = productType.getPrice(client);
            total += price * quantity;
        }
        return total;
    }

    public int getTotalItems() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public void clear() {
        items.clear();
    }

    @Override
    public String toString() {
        return "ShoppingCart{" +
                "client=" + client +
                ", items=" + items +
                ", total=" + calculateTotal() +
                '}';
    }
}