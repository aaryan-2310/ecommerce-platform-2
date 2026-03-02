package com.acme.ecommerce.dto;

import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressDto {

  private java.util.UUID id;
  private String city;
  private String country;
  private Boolean isDefault;
  private String line1;
  private String line2;
  private String postalCode;
  private String state;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
