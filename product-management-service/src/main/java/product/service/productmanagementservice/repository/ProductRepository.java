package product.service.productmanagementservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import product.service.productmanagementservice.Entity.ProductEntity;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    
    List<ProductEntity> findByCategory(String category);
    
    List<ProductEntity> findByNameContainingIgnoreCase(String name);
    
    List<ProductEntity> findByActive(boolean active);
}