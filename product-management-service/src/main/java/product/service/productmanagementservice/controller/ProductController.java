package product.service.productmanagementservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import product.service.productmanagementservice.prodrequest.Product_reques;
import product.service.productmanagementservice.prodresponse.Product_response;
import product.service.productmanagementservice.service.ProductServiceimpls;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServiceimpls productServices;

    @GetMapping
    public ResponseEntity<List<Product_response>> getAllProducts() {
        List<Product_response> products = productServices.getAllProducts();
        return products.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product_response> getProductById(@PathVariable Long id) {
        return productServices.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product_response>> getProductsByCategory(@PathVariable String category) {
        List<Product_response> products = productServices.getProductsByCategory(category);
        return products.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(products);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product_response>> searchProducts(@RequestParam String name) {
        List<Product_response> products = productServices.searchProductsByName(name);
        return products.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(products);
    }

    @GetMapping("/active")
    public ResponseEntity<List<Product_response>> getActiveProducts() {
        List<Product_response> products = productServices.getActiveProducts();
        return products.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(products);
    }

    @PostMapping("/bulk")
    public ResponseEntity<String> createProducts(@Valid @RequestBody List<Product_reques> productRequests) {
        String responseMessage = productServices.createProduct(productRequests);

        if ("Product request is empty".equals(responseMessage)) {
            return ResponseEntity.badRequest().body(responseMessage);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(responseMessage);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product_response> updateProduct(@PathVariable Long id,
                                                          @Valid @RequestBody Product_reques productRequest) {
        return productServices.updateProduct(id, productRequest)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productServices.deleteProduct(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Product_response> deactivateProduct(@PathVariable Long id) {
        return productServices.deactivateProduct(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}