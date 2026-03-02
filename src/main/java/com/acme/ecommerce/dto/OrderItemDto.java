package com.acme.ecommerce.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {

  private java.util.UUID id;
  private Integer quantity;
  private BigDecimal totalPrice;
  private BigDecimal unitPrice;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
