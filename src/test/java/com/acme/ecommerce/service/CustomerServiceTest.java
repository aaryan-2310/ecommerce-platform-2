package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Customer;
import com.acme.ecommerce.dto.CustomerDto;
import com.acme.ecommerce.mapper.CustomerMapper;
import com.acme.ecommerce.repository.CustomerRepository;
import com.acme.ecommerce.service.CustomerService;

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
class CustomerServiceTest {

  @Mock private CustomerRepository repository;
  @Mock private CustomerMapper mapper;
  @InjectMocks private CustomerService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Customer();
    var dto = new CustomerDto();
    when(repository.findAllByDeletedFalse(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
