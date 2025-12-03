package cartservice.cartservice.Service;

import cartservice.cartservice.CartEntity.Cart_Entity;
import cartservice.cartservice.Exception_Handler.CustomException;
import cartservice.cartservice.FeignService.Product_Service_Client;
import cartservice.cartservice.MapStruct.Mapping_cart;
import cartservice.cartservice.Model.Product_resposne;
import cartservice.cartservice.Repo.CartRepo;
import cartservice.cartservice.requestdto.Cart_Req_Dto;
import cartservice.cartservice.responseDto.BaseResponse_Dto;
import cartservice.cartservice.responseDto.Cart_Res_Dto;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ServiceImpl implements cartservice.cartservice.Service.Service {
    private final CartRepo cartRepo;
    private final Mapping_cart mapping_cart;
    private final Product_Service_Client product_Service_Client;

    @Override
    public ResponseEntity<BaseResponse_Dto<Cart_Res_Dto>> addProductToCart(Cart_Req_Dto cart) {
        if (cart.getProductId() == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            // Call the product service via Feign
            ResponseEntity<Product_resposne> productResponse = product_Service_Client.getProductById(cart.getProductId());

            Cart_Entity entity = mapping_cart.cart_Req_DtoToCart(cart);
            entity.setCreatedAt(new Date());
            entity.setProductName(productResponse.getBody().name());
            entity.setQuantity(cart.getQuantity());
            entity.setProductId(cart.getProductId());
            log.info("Product added to cart: {}", entity);


            // Save to MongoDB
            log.info("Saving cart to MongoDB: {}", entity);
            Cart_Entity saved = cartRepo.save(entity);
            log.info("Cart saved to MongoDB: {}", saved);


            BaseResponse_Dto<Cart_Res_Dto> responsed = BaseResponse_Dto.<Cart_Res_Dto>builder()
                    .message("Product added to cart successfully")
                    .status(HttpStatus.OK.value())
                    .build();
            log.info("Response: {}", responsed);

            return ResponseEntity.status(HttpStatus.CREATED).body(responsed);
        }catch(FeignException.NotFound ex){
            throw new CustomException(HttpStatus.NOT_FOUND.value(),
                    "Product not found with productId:"  + cart.getProductId());

        }


    }
    @Override
    public ResponseEntity<BaseResponse_Dto<Cart_Res_Dto>> removeCart(String Id){
        Cart_Entity cart = cartRepo.findById(Id)
                .orElseThrow(() -> new CustomException(
                        HttpStatus.NOT_FOUND.value(),
                        "Product  not found with id: " + Id
                ));

        cartRepo.delete(cart);

        BaseResponse_Dto<Cart_Res_Dto> response = BaseResponse_Dto.<Cart_Res_Dto>builder()
                .message("Product removed successfully")
                .status(HttpStatus.OK.value())
                .build();

        return ResponseEntity.ok(response);
    }
    @Override
    public List<Cart_Res_Dto> getallcart(Cart_Res_Dto cart){
        List<Cart_Entity> entities=  cartRepo.findAll();
        return entities.stream().map(c->mapping_cart.Cart_Res_Dto(c)).collect(Collectors.toList());


    }

}
