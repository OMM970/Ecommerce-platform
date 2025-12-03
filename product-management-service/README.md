# Product Management Service

A RESTful service for managing productEntities in an e-commerce platform.

## Features

- Create, read, update, and delete productEntities
- Search productEntities by name
- Filter productEntities by category
- Get active productEntities
- Deactivate productEntities

## Technologies Used

- Java 17
- Spring Boot 3.1.5
- Spring Data JPA
- H2 Database
- Lombok
- Maven

## API Endpoints

### Get All Products
```
GET /api/productEntities
```

### Get Product by ID
```
GET /api/productEntities/{id}
```

### Get Products by Category
```
GET /api/productEntities/category/{category}
```

### Search Products by Name
```
GET /api/productEntities/search?name={name}
```

### Get Active Products
```
GET /api/productEntities/active
```

### Create Product
```
POST /api/productEntities
Content-Type: application/json

{
  "name": "Product Name",
  "description": "Product Description",
  "price": 99.99,
  "category": "Category",
  "stockQuantity": 100,
  "imageUrl": "https://example.com/image.jpg",
  "active": true
}
```

### Update Product
```
PUT /api/productEntities/{id}
Content-Type: application/json

{
  "name": "Updated Product Name",
  "description": "Updated Product Description",
  "price": 149.99,
  "category": "Updated Category",
  "stockQuantity": 50,
  "imageUrl": "https://example.com/updated-image.jpg",
  "active": true
}
```

### Delete Product
```
DELETE /api/productEntities/{id}
```

### Deactivate Product
```
PATCH /api/productEntities/{id}/deactivate
```

## Database Schema

The productEntity entity has the following attributes:

- id (Long): Primary key
- name (String): Product name (required)
- description (String): Product description
- price (BigDecimal): Product price (required, positive)
- category (String): Product category
- stockQuantity (Integer): Available stock
- imageUrl (String): URL to productEntity image
- active (boolean): Product status (default: true)

## Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run `mvn spring-boot:run`
4. The application will start on port 8080
5. Access the H2 console at http://localhost:8080/h2-console
   - JDBC URL: jdbc:h2:mem:productdb
   - Username: sa
   - Password: password

## Sample Data

The application is pre-loaded with sample productEntity data for testing purposes.