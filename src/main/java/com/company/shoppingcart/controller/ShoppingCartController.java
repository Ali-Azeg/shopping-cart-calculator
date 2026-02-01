package com.company.shoppingcart.controller;

import com.company.shoppingcart.dto.AddItemRequest;
import com.company.shoppingcart.dto.CartResponse;
import com.company.shoppingcart.dto.ClientRequest;
import com.company.shoppingcart.model.*;
import com.company.shoppingcart.service.ShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;

    private final Map<String, ShoppingCart> activeCarts = new ConcurrentHashMap<>();

    @PostMapping("/client")
    public ResponseEntity<CartResponse> createCartForClient(@RequestBody ClientRequest clientRequest) {
        try {
            Client client = createClientFromRequest(clientRequest);
            ShoppingCart cart = shoppingCartService.createShoppingCart(client);
            activeCarts.put(client.getClientId(), cart);
            
            CartResponse response = createCartResponse(cart);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{clientId}/items")
    public ResponseEntity<CartResponse> addItemToCart(@PathVariable String clientId, 
                                                     @RequestBody AddItemRequest request) {
        try {
            ShoppingCart cart = activeCarts.get(clientId);
            if (cart == null) {
                return ResponseEntity.notFound().build();
            }

            ProductType productType = ProductType.valueOf(request.getProductType().toUpperCase());
            shoppingCartService.addItemToCart(cart, productType, request.getQuantity());
            
            CartResponse response = createCartResponse(cart);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{clientId}/total")
    public ResponseEntity<CartResponse> getCartTotal(@PathVariable String clientId) {
        ShoppingCart cart = activeCarts.get(clientId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        
        CartResponse response = createCartResponse(cart);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{clientId}")
    public ResponseEntity<Void> clearCart(@PathVariable String clientId) {
        activeCarts.remove(clientId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{clientId}/items")
    public ResponseEntity<Map<String, Object>> getCartItems(@PathVariable String clientId) {
        ShoppingCart cart = activeCarts.get(clientId);
        if (cart == null) {
            return ResponseEntity.notFound().build();
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("clientId", clientId);
        response.put("items", cart.getItems());
        response.put("total", cart.calculateTotal());
        response.put("totalItems", cart.getTotalItems());
        
        return ResponseEntity.ok(response);
    }

    private Client createClientFromRequest(ClientRequest request) {
        if ("individual".equalsIgnoreCase(request.getClientType())) {
            return new IndividualClient(
                request.getClientId(),
                request.getFirstName(),
                request.getLastName()
            );
        } else if ("professional".equalsIgnoreCase(request.getClientType())) {
            return new ProfessionalClient(
                request.getClientId(),
                request.getCompanyName(),
                request.getVatNumber(),
                request.getBusinessRegistrationNumber(),
                request.getAnnualRevenue()
            );
        } else {
            throw new IllegalArgumentException("Invalid client type: " + request.getClientType());
        }
    }

    private CartResponse createCartResponse(ShoppingCart cart) {
        Map<String, Integer> itemsMap = new HashMap<>();
        cart.getItems().forEach((productType, quantity) -> 
            itemsMap.put(productType.name(), quantity)
        );
        
        return new CartResponse(
            cart.getClient().getClientId(),
            shoppingCartService.getClientTypeDescription(cart.getClient()),
            itemsMap,
            cart.calculateTotal()
        );
    }
}