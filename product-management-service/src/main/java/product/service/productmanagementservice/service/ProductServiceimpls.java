package product.service.productmanagementservice.service;

import product.service.productmanagementservice.prodrequest.Product_reques;
import product.service.productmanagementservice.prodresponse.Product_response;

import java.util.List;
import java.util.Optional;

public interface ProductServiceimpls {
    // Get all products
    List<Product_response> getAllProducts();

    // Get product by ID
    Optional<Product_response> getProductById(Long id);

    // Get products by category
    List<Product_response> getProductsByCategory(String category);

    // Search products by name
    List<Product_response> searchProductsByName(String name);

    // Get active products
    List<Product_response> getActiveProducts();

    // Create a new product
    public String createProduct(List<Product_reques> productRequest);

    // Update an existing product
    Optional<Product_response> updateProduct(Long id, Product_reques productRequest);

    // Delete a product
    boolean deleteProduct(Long id);

    // Deactivate a product
    Optional<Product_response> deactivateProduct(Long id);
}
