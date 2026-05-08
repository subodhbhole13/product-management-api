package productAPIs.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Exception handler methods
    //This method will be executed automatically when the specified exception occurs
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponseDto>  handleNotFound(NotFoundException exception, HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(
                        ErrorResponseDto.failure(
                                HttpStatus.NOT_FOUND.value(),
                                "NOT_FOUND",
                                exception.getMessage(),
                                request)

                );
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto>  handleGeneralException(Exception exception, HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(
                        ErrorResponseDto.failure(
                                500,
                                "INTERNAL_SERVER_ERROR",
                                exception.getMessage(),
                                request)

                );
    }

}
