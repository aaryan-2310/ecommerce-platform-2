package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.CustomerOrder;
import com.acme.ecommerce.dto.CustomerOrderDto;
import com.acme.ecommerce.mapper.CustomerOrderMapper;
import com.acme.ecommerce.repository.CustomerOrderRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerOrderService {

  private final CustomerOrderRepository repository;
  private final CustomerOrderMapper mapper;

  public Page<CustomerOrderDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<CustomerOrderDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public CustomerOrderDto create(CustomerOrderDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<CustomerOrderDto> update(UUID id, CustomerOrderDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
}
