package com.example.digitalstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductRequest {
    @NotBlank
    private String title;

    private String description;

    @NotNull
    private BigDecimal price;

    private String fileUrl;
    private String imageUrl;
    private Boolean isActive;

    @NotNull
    private Long categoryId;
}
