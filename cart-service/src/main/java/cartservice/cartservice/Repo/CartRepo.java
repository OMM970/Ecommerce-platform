package cartservice.cartservice.Repo;

import cartservice.cartservice.CartEntity.Cart_Entity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepo extends MongoRepository<Cart_Entity,String> {
}
