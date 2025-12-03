package cartservice.cartservice.Controller;

import cartservice.cartservice.Service.Service;
import cartservice.cartservice.requestdto.Cart_Req_Dto;
import cartservice.cartservice.responseDto.BaseResponse_Dto;
import cartservice.cartservice.responseDto.Cart_Res_Dto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class Cart_controler {
    private final Service service;

    @PostMapping("/addtocart")
    public ResponseEntity<BaseResponse_Dto<Cart_Res_Dto>> createCart(@RequestBody Cart_Req_Dto cart_req_dto){
        return service.addProductToCart(cart_req_dto);
    }
    @DeleteMapping("/remove/{Id}")
    public ResponseEntity<BaseResponse_Dto<Cart_Res_Dto>> deleteCart(@PathVariable String Id){
        return service.removeCart(Id);
    }
    @GetMapping("getallcart")
    public List<Cart_Res_Dto> getcart( Cart_Res_Dto cart){
       return service.getallcart(cart);
    }

}
