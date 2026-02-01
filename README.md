# Shopping Cart Calculator - Spring Boot Application

## Overview
This Spring Boot application calculates shopping cart totals for an online product sales company. The system handles two types of clients (individual and professional) with different pricing structures for three product types.

## Features
- **Client Management**: Supports both individual and professional clients
- **Dynamic Pricing**: Different prices based on client type and professional client revenue
- **Shopping Cart**: Add/remove items, calculate totals
- **REST API**: Full HTTP API for cart operations
- **Comprehensive Testing**: 52 unit and integration tests

## Product Pricing

### Individual Clients
- High-end phone: €1500
- Mid-range phone: €800
- Laptop: €1200

### Professional Clients
**High Revenue (≥ €10M annual revenue):**
- High-end phone: €1000
- Mid-range phone: €550
- Laptop: €900

**Low Revenue (< €10M annual revenue):**
- High-end phone: €1150
- Mid-range phone: €600
- Laptop: €1000

## Project Structure
```
src/
├── main/
│   ├── java/com/company/shoppingcart/
│   │   ├── ShoppingCartApplication.java          # Main application class
│   │   ├── controller/
│   │   │   └── ShoppingCartController.java       # REST API endpoints
│   │   ├── dto/
│   │   │   ├── AddItemRequest.java               # Add item request DTO
│   │   │   ├── CartResponse.java                 # Cart response DTO
│   │   │   └── ClientRequest.java                # Client request DTO
│   │   ├── model/
│   │   │   ├── Client.java                       # Abstract client class
│   │   │   ├── IndividualClient.java             # Individual client implementation
│   │   │   ├── ProfessionalClient.java           # Professional client implementation
│   │   │   ├── ProductType.java                  # Product enum with pricing
│   │   │   └── ShoppingCart.java                 # Shopping cart implementation
│   │   └── service/
│   │       └── ShoppingCartService.java          # Business logic service
│   └── resources/
└── test/
    └── java/com/company/shoppingcart/
        ├── ShoppingCartApplicationTests.java     # Spring context tests
        ├── controller/
        │   └── ShoppingCartControllerIntegrationTest.java  # API integration tests
        ├── model/
        │   ├── IndividualClientTest.java
        │   ├── ProfessionalClientTest.java
        │   ├── ProductTypeTest.java
        │   └── ShoppingCartTest.java
        └── service/
            └── ShoppingCartServiceTest.java
```

## API Endpoints

### Create Cart for Client
```
POST /api/cart/client
Content-Type: application/json

{
  "clientType": "individual",
  "clientId": "IND001",
  "firstName": "John",
  "lastName": "Doe"
}
```

OR for professional client:
```json
{
  "clientType": "professional",
  "clientId": "PRO001",
  "companyName": "Tech Corp",
  "vatNumber": "VAT123",
  "businessRegistrationNumber": "BR456",
  "annualRevenue": 15000000.0
}
```

### Add Item to Cart
```
POST /api/cart/{clientId}/items
Content-Type: application/json

{
  "productType": "HIGH_END_PHONE",
  "quantity": 2
}
```

Available product types: `HIGH_END_PHONE`, `MID_RANGE_PHONE`, `LAPTOP`

### Get Cart Total
```
GET /api/cart/{clientId}/total
```

### Get Cart Items
```
GET /api/cart/{clientId}/items
```

### Clear Cart
```
DELETE /api/cart/{clientId}
```

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Build and Run
```bash
# Build the project
mvn clean package

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Running Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn -Dtest=ShoppingCartServiceTest test
```

## Example Usage

### Individual Client Example
```bash
# Create individual client cart
curl -X POST http://localhost:8080/api/cart/client \
  -H "Content-Type: application/json" \
  -d '{
    "clientType": "individual",
    "clientId": "IND001",
    "firstName": "John",
    "lastName": "Doe"
  }'

# Add items
curl -X POST http://localhost:8080/api/cart/IND001/items \
  -H "Content-Type: application/json" \
  -d '{
    "productType": "HIGH_END_PHONE",
    "quantity": 1
  }'

# Get total
curl http://localhost:8080/api/cart/IND001/total
```

### Professional Client Example
```bash
# Create professional client cart (high revenue)
curl -X POST http://localhost:8080/api/cart/client \
  -H "Content-Type: application/json" \
  -d '{
    "clientType": "professional",
    "clientId": "PRO001",
    "companyName": "Big Corp",
    "businessRegistrationNumber": "BR123",
    "annualRevenue": 15000000.0
  }'

# Add items (professional pricing applies)
curl -X POST http://localhost:8080/api/cart/PRO001/items \
  -H "Content-Type: application/json" \
  -d '{
    "productType": "LAPTOP",
    "quantity": 3
  }'

# Get total (should be €2700 = 3 × €900)
curl http://localhost:8080/api/cart/PRO001/total
```

## Test Results
All tests pass successfully:
- Unit tests: 35 tests
- Integration tests: 17 tests
- Total: 52 tests

## Technologies Used
- **Spring Boot 3.2.0**
- **Java 17**
- **Maven**
- **JUnit 5**
- **Mockito**
- **Spring Test**

## Design Patterns
- **Service Layer**: Business logic separated from controller
- **DTO Pattern**: Data Transfer Objects for API requests/responses
- **Strategy Pattern**: Product pricing based on client type
- **Factory Pattern**: Client creation based on type

## Error Handling
The application includes proper error handling for:
- Invalid client types
- Invalid product types
- Non-existent carts
- Invalid quantities (must be positive)
- Null parameter validation