package com.acme.ecommerce.dto;

import java.math.BigDecimal;
import java.util.UUID;
import com.acme.ecommerce.domain.ProductStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

  private java.util.UUID id;
  private BigDecimal comparePrice;
  private String description;
  private Boolean featured;
  private String name;
  private BigDecimal price;
  private String sku;
  private ProductStatus status;
  private Integer stockQuantity;
  private BigDecimal weight;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
