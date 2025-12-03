package cartservice.cartservice.Service;

import cartservice.cartservice.requestdto.Cart_Req_Dto;
import cartservice.cartservice.responseDto.BaseResponse_Dto;
import cartservice.cartservice.responseDto.Cart_Res_Dto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface Service {
    ResponseEntity<BaseResponse_Dto<Cart_Res_Dto>> addProductToCart(Cart_Req_Dto cart);
    ResponseEntity<BaseResponse_Dto<Cart_Res_Dto>> removeCart(String Id);
    List<Cart_Res_Dto> getallcart(Cart_Res_Dto cart);
}
