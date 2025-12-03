package cartservice.cartservice.MapStruct;

import cartservice.cartservice.CartEntity.Cart_Entity;
import cartservice.cartservice.requestdto.Cart_Req_Dto;
import cartservice.cartservice.responseDto.Cart_Res_Dto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface Mapping_cart {
    Cart_Res_Dto Cart_Res_Dto(Cart_Entity cartEntity);
    Cart_Entity cart_Req_DtoToCart(Cart_Req_Dto cart_req_dto);

}
