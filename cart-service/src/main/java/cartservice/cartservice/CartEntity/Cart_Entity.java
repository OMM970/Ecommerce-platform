package cartservice.cartservice.CartEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "cart_db")

public class Cart_Entity {
    @Id
    private String id;

    private Long productId;
    private String productName;
    private int quantity;
    private Date createdAt = new Date();

}

