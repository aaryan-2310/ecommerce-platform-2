package com.acme.ecommerce.dto;

import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {

  private java.util.UUID id;
  private Boolean active;
  private String description;
  private String name;
  private String slug;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
