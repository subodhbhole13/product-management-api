package productAPIs.controller;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import productAPIs.dto.request.ProductRequestDto;
import productAPIs.dto.request.UpdatePriceDto;
import productAPIs.dto.response.ApiResponseDto;
import productAPIs.dto.response.PagedResponseDto;
import productAPIs.dto.response.ProductResponseDto;
import productAPIs.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor

public class ProductController {

    public final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(),
                        "Product fetched Successfully",
                        productService.getProductById(id))
        );
    }

    @GetMapping("/pagination")
    public ResponseEntity<ApiResponseDto<PagedResponseDto<ProductResponseDto>>> getProducts(@ParameterObject Pageable pageable){
        Page<ProductResponseDto> products =productService.getProducts(pageable);
        return ResponseEntity.ok(
                ApiResponseDto.success(
                        200,
                        "product fetched successfully",
                        PagedResponseDto.buildPage(products)
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponseDto<List<ProductResponseDto>>> getAllProduct() {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(),
                        "Product fetched Successfully",
                        productService.getAllProduct())
        );
    }


    @GetMapping("/name-price")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> getByNameAndPrice(@RequestParam  String name, @RequestParam Double price) {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(),
                        "Product fetched successfully ",
                        productService.getByNameAndPrice(name, price))
        );
    }

    @GetMapping("/latest")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> getLatestProduct() {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(), "Product fetched successfully",
                        productService.getLatestProduct())
        );
    }

    @GetMapping("/search-by-name")
    public ResponseEntity<ApiResponseDto<List<ProductResponseDto>>> searchProductByName(@RequestParam String keyword) {
        return  ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(), "Product fetched successfully",
                        productService.searchProductByName(keyword))
        );
    }

    @PostMapping("/{id}")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> addProduct(@RequestBody ProductRequestDto productRequestDto) {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.CREATED.value(), "Product added successfully ",
                        productService.addProduct(productRequestDto))

        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<ProductResponseDto>> updateProduct(@PathVariable Long id, @RequestBody ProductRequestDto requestDto) {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(),
                        "Product updated successfully",
                        productService.updateProduct(id, requestDto))
        );
    }

    @PatchMapping("/{id}/price")
    public  ResponseEntity<ApiResponseDto<ProductResponseDto>> updatePrice(@PathVariable Long id, @RequestBody UpdatePriceDto updatePriceDto) {
        return ResponseEntity.ok(
                ApiResponseDto.success(HttpStatus.OK.value(), "Product price updated successfully" ,productService.updatePrice(id, updatePriceDto))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(
                "Product deleted successfully"
        );
    }
}

