package vtidtn2509usermng.execption;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import vtidtn2509usermng.common.BaseResponse;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<BaseResponse<Object>> handleException(ApplicationException e) {
        return ResponseEntity.status(e.getHttpStatus()).body(new BaseResponse<>(e.getCode(), null, e.getMessage()));
    }

   @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<BaseResponse<Object>> handleException(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new BaseResponse<>(500, null, "System Error"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        List<String> errorList = new ArrayList<>();
        for (FieldError fieldError : fieldErrors) {
            String field = fieldError.getField();
            String message = field + " " + fieldError.getDefaultMessage();
            errorList.add(message);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BaseResponse<>(400, null, errorList.toString()));
    }

}
