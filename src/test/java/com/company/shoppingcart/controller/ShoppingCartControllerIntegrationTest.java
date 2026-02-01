package com.company.shoppingcart.controller;

import com.company.shoppingcart.dto.AddItemRequest;
import com.company.shoppingcart.dto.CartResponse;
import com.company.shoppingcart.dto.ClientRequest;
import com.company.shoppingcart.model.IndividualClient;
import com.company.shoppingcart.model.ProductType;
import com.company.shoppingcart.model.ProfessionalClient;
import com.company.shoppingcart.model.ShoppingCart;
import com.company.shoppingcart.service.ShoppingCartService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
class ShoppingCartControllerIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ShoppingCartService shoppingCartService;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testCreateCartForIndividualClient() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("individual");
        clientRequest.setClientId("IND001");
        clientRequest.setFirstName("John");
        clientRequest.setLastName("Doe");

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value("IND001"))
                .andExpect(jsonPath("$.clientDescription").value("Individual Client - John Doe"))
                .andExpect(jsonPath("$.total").value(0.0))
                .andExpect(jsonPath("$.currency").value("EUR"));
    }

    @Test
    void testCreateCartForProfessionalClient() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("professional");
        clientRequest.setClientId("PRO001");
        clientRequest.setCompanyName("Tech Corp");
        clientRequest.setBusinessRegistrationNumber("BR123");
        clientRequest.setAnnualRevenue(15000000.0);

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value("PRO001"))
                .andExpect(jsonPath("$.clientDescription").value("Professional Client - Tech Corp (Revenue: €15,000,000.00 - High Revenue (>€10M))"))
                .andExpect(jsonPath("$.total").value(0.0));
    }

    @Test
    void testAddItemToCart() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // First create a client and cart
        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("individual");
        clientRequest.setClientId("IND002");
        clientRequest.setFirstName("Jane");
        clientRequest.setLastName("Smith");

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson));

        // Add items to cart
        AddItemRequest addItemRequest = new AddItemRequest();
        addItemRequest.setProductType("HIGH_END_PHONE");
        addItemRequest.setQuantity(2);

        String addItemJson = objectMapper.writeValueAsString(addItemRequest);

        mockMvc.perform(post("/api/cart/IND002/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(addItemJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value("IND002"))
                .andExpect(jsonPath("$.total").value(3000.0)) // 2 * 1500
                .andExpect(jsonPath("$.items.HIGH_END_PHONE").value(2));
    }

    @Test
    void testGetCartTotal() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create client and cart
        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("professional");
        clientRequest.setClientId("PRO002");
        clientRequest.setCompanyName("Small Business");
        clientRequest.setBusinessRegistrationNumber("BR456");
        clientRequest.setAnnualRevenue(5000000.0);

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson));

        // Add items
        AddItemRequest addItemRequest = new AddItemRequest();
        addItemRequest.setProductType("LAPTOP");
        addItemRequest.setQuantity(3);

        String addItemJson = objectMapper.writeValueAsString(addItemRequest);

        mockMvc.perform(post("/api/cart/PRO002/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(addItemJson));

        // Get cart total
        mockMvc.perform(get("/api/cart/PRO002/total"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value("PRO002"))
                .andExpect(jsonPath("$.total").value(3000.0)) // 3 * 1000
                .andExpect(jsonPath("$.clientDescription").value("Professional Client - Small Business (Revenue: €5,000,000.00 - Low Revenue (≤€10M))"));
    }

    @Test
    void testGetCartItems() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create client and cart
        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("individual");
        clientRequest.setClientId("IND003");
        clientRequest.setFirstName("Bob");
        clientRequest.setLastName("Johnson");

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson));

        // Add multiple items
        AddItemRequest addItem1 = new AddItemRequest("HIGH_END_PHONE", 1);
        AddItemRequest addItem2 = new AddItemRequest("MID_RANGE_PHONE", 2);
        AddItemRequest addItem3 = new AddItemRequest("LAPTOP", 1);

        mockMvc.perform(post("/api/cart/IND003/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addItem1)));

        mockMvc.perform(post("/api/cart/IND003/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addItem2)));

        mockMvc.perform(post("/api/cart/IND003/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addItem3)));

        // Get cart items
        mockMvc.perform(get("/api/cart/IND003/items"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value("IND003"))
                .andExpect(jsonPath("$.total").value(4300.0)) // 1500 + 1600 + 1200
                .andExpect(jsonPath("$.totalItems").value(4))
                .andExpect(jsonPath("$.items.HIGH_END_PHONE").value(1))
                .andExpect(jsonPath("$.items.MID_RANGE_PHONE").value(2))
                .andExpect(jsonPath("$.items.LAPTOP").value(1));
    }

    @Test
    void testClearCart() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create client and cart
        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("individual");
        clientRequest.setClientId("IND004");
        clientRequest.setFirstName("Alice");
        clientRequest.setLastName("Brown");

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson));

        // Add items
        AddItemRequest addItemRequest = new AddItemRequest("HIGH_END_PHONE", 1);
        mockMvc.perform(post("/api/cart/IND004/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addItemRequest)));

        // Clear cart
        mockMvc.perform(delete("/api/cart/IND004"))
                .andExpect(status().isNoContent());

        // Try to get cleared cart
        mockMvc.perform(get("/api/cart/IND004/total"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testInvalidClientType() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("invalid");
        clientRequest.setClientId("INV001");

        String clientJson = objectMapper.writeValueAsString(clientRequest);

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(clientJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testInvalidProductType() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        // Create client first
        ClientRequest clientRequest = new ClientRequest();
        clientRequest.setClientType("individual");
        clientRequest.setClientId("IND005");
        clientRequest.setFirstName("Test");
        clientRequest.setLastName("User");

        mockMvc.perform(post("/api/cart/client")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(clientRequest)));

        // Try to add invalid product
        AddItemRequest addItemRequest = new AddItemRequest("INVALID_PRODUCT", 1);

        mockMvc.perform(post("/api/cart/IND005/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(addItemRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testNonExistentCart() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();

        mockMvc.perform(get("/api/cart/NONEXISTENT/total"))
                .andExpect(status().isNotFound());

        mockMvc.perform(post("/api/cart/NONEXISTENT/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new AddItemRequest("LAPTOP", 1))))
                .andExpect(status().isNotFound());
    }
}