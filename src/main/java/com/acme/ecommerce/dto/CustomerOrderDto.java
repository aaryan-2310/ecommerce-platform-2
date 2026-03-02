package com.acme.ecommerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import com.acme.ecommerce.domain.CustomerOrderStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOrderDto {

  private java.util.UUID id;
  private LocalDateTime deliveredAt;
  private String notes;
  private String orderNumber;
  private LocalDateTime placedAt;
  private BigDecimal shippingCost;
  private CustomerOrderStatus status;
  private BigDecimal subtotal;
  private BigDecimal taxAmount;
  private BigDecimal totalAmount;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
