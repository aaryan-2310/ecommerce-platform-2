package com.acme.ecommerce.dto;

import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDto {

  private java.util.UUID id;
  private String body;
  private Integer helpful;
  private Integer rating;
  private String title;
  private Boolean verified;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
