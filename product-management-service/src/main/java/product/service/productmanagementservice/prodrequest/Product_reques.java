package product.service.productmanagementservice.prodrequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product_reques {
    private String name;
    private BigDecimal price;
    private String category;
    private Integer stockQuantity;
    private String imageUrl;
    private boolean active ;
    private String description;
}
