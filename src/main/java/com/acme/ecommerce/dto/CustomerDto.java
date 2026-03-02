package com.acme.ecommerce.dto;

import java.math.BigDecimal;
import java.util.UUID;
import com.acme.ecommerce.domain.CustomerTier;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

  private java.util.UUID id;
  private String email;
  private String firstName;
  private String lastName;
  private String phone;
  private CustomerTier tier;
  private Integer totalOrders;
  private BigDecimal totalSpent;
  private Boolean verified;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
