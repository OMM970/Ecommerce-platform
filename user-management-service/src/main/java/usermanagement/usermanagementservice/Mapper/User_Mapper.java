package usermanagement.usermanagementservice.Mapper;

import org.mapstruct.Mapper;
import usermanagement.usermanagementservice.Entity.UserEntity;
import usermanagement.usermanagementservice.RequestDto.Requestdto;
import usermanagement.usermanagementservice.ResponseDto.ResponseDto;

@Mapper(componentModel = "spring")
public interface User_Mapper {
    UserEntity maptoreqDto(Requestdto requestdto);
    ResponseDto toResponseDto(UserEntity userEntity);
}
