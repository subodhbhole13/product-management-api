package productAPIs.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import productAPIs.dto.request.ProductRequestDto;
import productAPIs.dto.request.UpdatePriceDto;
import productAPIs.dto.response.ProductResponseDto;
import productAPIs.entity.Product;
import productAPIs.exception.NotFoundException;
import productAPIs.mapper.ProductMapper;
import productAPIs.repository.ProductRepository;
import productAPIs.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    public final ProductRepository productRepository;
    public final ProductMapper productMapper;


    @Override
    public ProductResponseDto getProductById(Long id) {
        Product product=productRepository.findById(id)
                        .orElseThrow(()->new NotFoundException("Product Not Found "));
        return productMapper.toDto(product);

    }

    @Override
    public List<ProductResponseDto> getAllProduct() {
        List<Product> products =productRepository.findAll();
        return products.stream().map(productMapper::toDto).collect(Collectors.toList());
    }


    @Override
    public ProductResponseDto getByNameAndPrice(String name, Double price) {
        Product product = productRepository.findByNameAndPrice(name, price)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return productMapper.toDto(product);
    }

    @Override
    public ProductResponseDto getLatestProduct() {
        Product product=productRepository.findTopByOrderByCreatedAtDesc();
        if (product == null) {
            throw new RuntimeException("No product found");
        }
        return productMapper.toDto(product);
    }

    @Override
    public List<ProductResponseDto> searchProductByName(String keyword) {
        List<Product> products=productRepository.searchProductByName(keyword);
        return products.stream().map(productMapper::toDto).toList();
    }

    @Override
    public Page<ProductResponseDto> getProducts(Pageable p) {
        Page<Product> products=productRepository.findAll(p);
        return products.map(productMapper::toDto);
    }

    @Override
    public ProductResponseDto addProduct(ProductRequestDto productRequestDto) {
      Product product= productMapper.toEntity(productRequestDto);
      Product saved= productRepository.save(product);
      return productMapper.toDto(saved);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto productRequestDto) {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found with id " + id));
                productMapper.map(productRequestDto,product);
                Product saved= productRepository.save(product);
                return productMapper.toDto(saved);
    }

    @Override
    public ProductResponseDto updatePrice(Long id, UpdatePriceDto updatePriceDto) {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found with id " + id));
        product.setPrice(product.getPrice());
        Product updated= productRepository.save(product);
        return productMapper.toDto(updated);
    }
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
