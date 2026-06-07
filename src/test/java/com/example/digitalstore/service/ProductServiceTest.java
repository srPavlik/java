package com.example.digitalstore.service;

import com.example.digitalstore.entity.Product;
import com.example.digitalstore.repository.CategoryRepository;
import com.example.digitalstore.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldReturnProductById() {
        Product product = Product.builder()
                .id(1L)
                .title("Java Course")
                .price(BigDecimal.valueOf(1490))
                .build();

        Mockito.when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        Product result = productService.getById(1L);

        assertEquals("Java Course", result.getTitle());
        assertEquals(BigDecimal.valueOf(1490), result.getPrice());
    }
}
