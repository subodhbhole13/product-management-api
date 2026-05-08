package productAPIs.dto.response;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

@Builder
@Data
public class PagedResponseDto<T> {
    private List<T> content;
    private int pageNumber;
    private int size;
    private long totalElements;
    private int totalPages;

    public static <T> PagedResponseDto<T> buildPage(Page<T> page){
        return PagedResponseDto.<T>builder()
                .content(page.getContent())
                .pageNumber(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalPages())
                .totalPages(page.getTotalPages())
                .build();
    }
}
