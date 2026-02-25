package kr.co.hanbit.product_management.application;

import kr.co.hanbit.product_management.domain.EntityNotFoundException;
import kr.co.hanbit.product_management.domain.Product;
import kr.co.hanbit.product_management.domain.ProductRepository;
import kr.co.hanbit.product_management.presentation.ProductDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SimpleProductServiceUnitTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ValidationService validationService;

    @InjectMocks
    private SimpleProductService simpleProductService;

    @Test
    @DisplayName("상품 추가 후에는 추가된 상품이 반환되어야 한다.")
    void productAddTest() {
        ProductDto productDto = new ProductDto("연필", 300, 20);
        Long PRODUCT_ID = 1L;

        Product product = ProductDto.toEntity(productDto);
        product.setId(PRODUCT_ID);
        when(productRepository.add(any())).thenReturn(product);

        ProductDto savedProductDto = simpleProductService.add(productDto);

        assertTrue(savedProductDto.getId().equals(PRODUCT_ID));
        assertTrue(savedProductDto.getName().equals(productDto.getName()));
        assertTrue(savedProductDto.getPrice().equals(productDto.getPrice()));
        assertTrue(savedProductDto.getAmount().equals(productDto.getAmount()));
    }

    @Test
    @DisplayName("아이디를 입력하면 상품이 반환되어야 한다.")
    void findProductByIdTest() {
        Long PRODUCT_ID = 1L;
        ProductDto productDto = new ProductDto(1L, "연필", 300, 20);

        Product product = ProductDto.toEntity(productDto);
        when(productRepository.findById(any())).thenReturn(product);

        ProductDto foundProductDto = simpleProductService.findById(PRODUCT_ID);

        assertTrue(foundProductDto.getId().equals(PRODUCT_ID));
        assertTrue(foundProductDto.getName().equals(productDto.getName()));
        assertTrue(foundProductDto.getPrice().equals(productDto.getPrice()));
        assertTrue(foundProductDto.getAmount().equals(productDto.getAmount()));
    }

    @Test
    @DisplayName("존재하지 않는 상품 id로 조회하면 Repository가 넘겨준 EntityNotFoundException을 그대로 넘겨줘야 한다.")
    void findProductNotExistIdTest() {
        Long notExistId = -1L;
        when(productRepository.findById(notExistId)).thenThrow(new EntityNotFoundException("Product를 찾지 못했습니다."));

        assertThrows(EntityNotFoundException.class, () -> simpleProductService.findById(notExistId));
    }

    @Test
    @DisplayName("전체 상품 목록이 조회되어야 한다.")
    void findAllProductTest() {
        List<ProductDto> productDtos = new ArrayList<>();
        productDtos.add(new ProductDto(1L, "연필", 10, 300));
        productDtos.add(new ProductDto(2L, "지우개", 20, 500));
        productDtos.add(new ProductDto(3L, "공책", 5, 1000));

        List<Product> products = new ArrayList<>();
        products.add(ProductDto.toEntity(productDtos.get(0)));
        products.add(ProductDto.toEntity(productDtos.get(1)));
        products.add(ProductDto.toEntity(productDtos.get(2)));
        when(productRepository.findAll()).thenReturn(products);

        List<ProductDto> foundProductDtos = simpleProductService.findAll();

        assertEquals(3, foundProductDtos.size());
        assertEquals(productDtos.get(0), foundProductDtos.get(0));
        assertEquals(productDtos.get(1), foundProductDtos.get(1));
        assertEquals(productDtos.get(2), foundProductDtos.get(2));

        verify(productRepository, times(1)).findAll();
    }
}
