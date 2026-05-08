package productAPIs.dto.response;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
@Data
@Builder
public class ApiResponseDto <T>{
    private T data;
    private int statusCode;
    private String message;

    private LocalDateTime localDateTime;
    // Builder Method
    public static <T>ApiResponseDto<T> success(int statusCode, String message, T data){
        return ApiResponseDto.<T>
                builder()
                .statusCode(statusCode)
                .message(message)
                .data(data)
                .localDateTime(LocalDateTime.now())
                .build();
    }
}
