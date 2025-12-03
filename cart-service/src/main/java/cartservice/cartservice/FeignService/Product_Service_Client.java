package cartservice.cartservice.FeignService;


import cartservice.cartservice.Model.Product_resposne;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-management-service",url = "http://localhost:8082")
public interface Product_Service_Client {
    @GetMapping("/api/products/{id}")
    ResponseEntity<Product_resposne> getProductById(@PathVariable Long id);
}
