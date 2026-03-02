package com.acme.ecommerce.mapper;

import com.acme.ecommerce.domain.OrderItem;
import com.acme.ecommerce.dto.OrderItemDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OrderItemMapper {

  OrderItemDto toDto(OrderItem entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  OrderItem toEntity(OrderItemDto dto);
}
