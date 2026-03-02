package com.acme.ecommerce.mapper;

import com.acme.ecommerce.domain.CustomerOrder;
import com.acme.ecommerce.dto.CustomerOrderDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CustomerOrderMapper {

  CustomerOrderDto toDto(CustomerOrder entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  CustomerOrder toEntity(CustomerOrderDto dto);
}
