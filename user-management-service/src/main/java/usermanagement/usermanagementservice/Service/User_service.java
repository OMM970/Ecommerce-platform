package usermanagement.usermanagementservice.Service;

import usermanagement.usermanagementservice.RequestDto.Requestdto;
import usermanagement.usermanagementservice.ResponseDto.ResponseDto;

import java.util.List;
import java.util.Map;

public interface User_service {
    String create(Requestdto requestdto);
    String update(String id,Requestdto requestdto);
    String delete(String id);
    List<usermanagement.usermanagementservice.ResponseDto.ResponseDto> getAll();
    ResponseDto login(Map<String,String> credentials);
}
