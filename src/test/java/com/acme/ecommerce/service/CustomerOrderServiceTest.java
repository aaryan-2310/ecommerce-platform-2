package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.CustomerOrder;
import com.acme.ecommerce.dto.CustomerOrderDto;
import com.acme.ecommerce.mapper.CustomerOrderMapper;
import com.acme.ecommerce.repository.CustomerOrderRepository;
import com.acme.ecommerce.service.CustomerOrderService;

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
class CustomerOrderServiceTest {

  @Mock private CustomerOrderRepository repository;
  @Mock private CustomerOrderMapper mapper;
  @InjectMocks private CustomerOrderService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new CustomerOrder();
    var dto = new CustomerOrderDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
