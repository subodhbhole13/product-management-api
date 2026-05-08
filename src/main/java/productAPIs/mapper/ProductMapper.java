package productAPIs.mapper;
import productAPIs.dto.request.ProductRequestDto;
import productAPIs.dto.response.ProductResponseDto;
import productAPIs.entity.Product;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    @Autowired
    private ModelMapper modelMapper;


    //Entity convert to Dto
    public ProductResponseDto toDto(Product product){
        return modelMapper.map(product, ProductResponseDto.class);
    }

    //Dto convert to Entity
    public Product toEntity(ProductRequestDto productRequestDto){
        return modelMapper.map(productRequestDto, Product.class);
    }

   //General method
    public void map(ProductRequestDto dto, Product p){
        modelMapper.map(dto, p);
    }
}
