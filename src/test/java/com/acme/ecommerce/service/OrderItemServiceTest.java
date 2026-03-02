package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.OrderItem;
import com.acme.ecommerce.dto.OrderItemDto;
import com.acme.ecommerce.mapper.OrderItemMapper;
import com.acme.ecommerce.repository.OrderItemRepository;
import com.acme.ecommerce.service.OrderItemService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderItemServiceTest {

  @Mock private OrderItemRepository repository;
  @Mock private OrderItemMapper mapper;
  @InjectMocks private OrderItemService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new OrderItem();
    var dto = new OrderItemDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
