package com.example.digitalstore.service;

import com.example.digitalstore.dto.ProductRequest;
import com.example.digitalstore.entity.Category;
import com.example.digitalstore.entity.Product;
import com.example.digitalstore.repository.CategoryRepository;
import com.example.digitalstore.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public List<Product> getAll() {
        log.info("Получение списка товаров");
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        log.info("Получение товара id={}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Товар не найден"));
    }

    public Product create(ProductRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Категория не найдена"));

        Product product = Product.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .fileUrl(request.getFileUrl())
                .imageUrl(request.getImageUrl())
                .isActive(request.getIsActive())
                .category(category)
                .build();

        log.info("Создание товара {}", request.getTitle());
        return productRepository.save(product);
    }

    public Product update(Long id, ProductRequest request) {
        Product product = getById(id);
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Категория не найдена"));

        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setFileUrl(request.getFileUrl());
        product.setImageUrl(request.getImageUrl());
        product.setIsActive(request.getIsActive());
        product.setCategory(category);

        log.info("Обновление товара id={}", id);
        return productRepository.save(product);
    }

    public void delete(Long id) {
        log.info("Удаление товара id={}", id);
        productRepository.deleteById(id);
    }
}
