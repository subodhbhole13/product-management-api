package productAPIs.dto.request;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Data
public class ProductRequestDto {
    private String name;
    private String description;
    private Double price;
    private Long quantity;


}
