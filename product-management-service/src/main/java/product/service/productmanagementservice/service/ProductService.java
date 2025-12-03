package product.service.productmanagementservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import product.service.productmanagementservice.Entity.ProductEntity;
import product.service.productmanagementservice.Mapper.Product_Mapper;
import product.service.productmanagementservice.prodrequest.Product_reques;
import product.service.productmanagementservice.prodresponse.Product_response;
import product.service.productmanagementservice.repository.ProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductService implements  ProductServiceimpls {
    private final ProductRepository productRepository;
    private final Product_Mapper productMapper;

    // Get all products
    @Override
    public List<Product_response> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }

    // Get product by ID
    @Override
    public Optional<Product_response> getProductById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::toProductResponse);
    }

    // Get products by category
    @Override
    public List<Product_response> getProductsByCategory(String category) {
        return productRepository.findByCategory(category)
                .stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }

    // Search products by name
    @Override
    public List<Product_response> searchProductsByName(String name) {
        return productRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }

    // Get active products
    @Override
    public List<Product_response> getActiveProducts() {
        return productRepository.findByActive(true)
                .stream()
                .map(productMapper::toProductResponse)
                .collect(Collectors.toList());
    }

    // Create a new product
    @Override
    public String createProduct(List<Product_reques> productRequest) {
        if(productRequest==null || productRequest.isEmpty()){
            return "Product request is empty";

        }
        else{
            List<ProductEntity> entities = productRequest.stream().map(productMapper::toProductEntity).collect(Collectors.toList());
            productRepository.saveAll(entities);
            return "Product created successfully";
        }

    }

    // Update an existing product
    @Override
    public Optional<Product_response> updateProduct(Long id, Product_reques productRequest) {
        return productRepository.findById(id)
                .map(existing -> {
                    ProductEntity updatedEntity = productMapper.toProductEntity(productRequest);
                    updatedEntity.setId(existing.getId()); // preserve ID
                    ProductEntity saved = productRepository.save(updatedEntity);
                    return productMapper.toProductResponse(saved);
                });
    }

    // Delete a product
    @Override
    public boolean deleteProduct(Long id) {
        return productRepository.findById(id)
                .map(entity -> {
                    productRepository.delete(entity);
                    return true;
                })
                .orElse(false);
    }

    // Deactivate a product
    @Override
    public Optional<Product_response> deactivateProduct(Long id) {
        return productRepository.findById(id)
                .map(entity -> {
                    entity.setActive(false);
                    ProductEntity saved = productRepository.save(entity);
                    return productMapper.toProductResponse(saved);
                });
    }

}