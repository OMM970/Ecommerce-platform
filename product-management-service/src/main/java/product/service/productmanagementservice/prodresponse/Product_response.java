package product.service.productmanagementservice.prodresponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product_response {
    private Long id;
    private String name;
    private String description;
    private String category;
    private String imageUrl;
    private boolean active;
}
