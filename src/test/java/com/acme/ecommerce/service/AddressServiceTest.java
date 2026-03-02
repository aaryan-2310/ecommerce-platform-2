package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Address;
import com.acme.ecommerce.dto.AddressDto;
import com.acme.ecommerce.mapper.AddressMapper;
import com.acme.ecommerce.repository.AddressRepository;
import com.acme.ecommerce.service.AddressService;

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
class AddressServiceTest {

  @Mock private AddressRepository repository;
  @Mock private AddressMapper mapper;
  @InjectMocks private AddressService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Address();
    var dto = new AddressDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
