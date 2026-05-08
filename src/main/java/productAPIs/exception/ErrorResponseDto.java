package productAPIs.exception;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
@Builder
@Data
public class ErrorResponseDto {
    private int statusCode;
    private String error;
    private String message;
    private String path;
    private LocalDateTime localDateTime;
    public static ErrorResponseDto failure(
            int statusCode, String error, String message, HttpServletRequest request){
        return ErrorResponseDto.builder()
                .statusCode(statusCode)
                .error(error)
                .message(message)
                .path(request.getRequestURI())
                .localDateTime(LocalDateTime.now())
                .build();
    }
}
