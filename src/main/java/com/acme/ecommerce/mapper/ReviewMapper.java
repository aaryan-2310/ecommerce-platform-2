package com.acme.ecommerce.mapper;

import com.acme.ecommerce.domain.Review;
import com.acme.ecommerce.dto.ReviewDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ReviewMapper {

  ReviewDto toDto(Review entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Review toEntity(ReviewDto dto);
}
