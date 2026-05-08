package productAPIs.service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import productAPIs.dto.request.ProductRequestDto;
import productAPIs.dto.request.UpdatePriceDto;
import productAPIs.dto.response.ProductResponseDto;
import java.util.List;
public interface ProductService {

    // To get the product bt d
    ProductResponseDto getProductById(Long id);

    // To get all the product bt id
    List<ProductResponseDto> getAllProduct();

    // To get the product by name and price
    ProductResponseDto getByNameAndPrice(String name, Double price);

   // To get the latest product
    ProductResponseDto getLatestProduct();

    // To search product by matching case
   List<ProductResponseDto> searchProductByName(String keyword);

   //For Pagination
   public Page<ProductResponseDto> getProducts(Pageable p);

    // To add the Product
    ProductResponseDto addProduct(ProductRequestDto productRequestDto);

    // To update the Product
    ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto);

    // To partial Update
    ProductResponseDto updatePrice(Long id, UpdatePriceDto updatePriceDto);

    // To delete product
    void deleteProduct(Long id);

    //

}
