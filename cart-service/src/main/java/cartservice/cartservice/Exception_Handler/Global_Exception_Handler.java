package cartservice.cartservice.Exception_Handler;

import cartservice.cartservice.responseDto.BaseResponse_Dto;
import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class Global_Exception_Handler {
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<BaseResponse_Dto<?>> handleFeignException(FeignException ex) {
        BaseResponse_Dto<?> response = BaseResponse_Dto.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Error calling external service: " + ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse_Dto<?>> handleGeneralException(Exception ex) {
        BaseResponse_Dto<?> response = BaseResponse_Dto.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Internal server error: " + ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<BaseResponse_Dto<?>> handleCustomException(CustomException ex) {
        log.error("Custom Exception: ", ex);

        BaseResponse_Dto<?> response = BaseResponse_Dto.builder()
                .status(ex.getStatus())
                .message(ex.getMessage())
                .build();

        return ResponseEntity.status(ex.getStatus()).body(response);
    }
}
