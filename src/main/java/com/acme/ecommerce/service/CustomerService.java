package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Customer;
import com.acme.ecommerce.dto.CustomerDto;
import com.acme.ecommerce.mapper.CustomerMapper;
import com.acme.ecommerce.repository.CustomerRepository;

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
public class CustomerService {

  private final CustomerRepository repository;
  private final CustomerMapper mapper;

  public Page<CustomerDto> findAll(Pageable pageable) {
    
    return repository.findAllByDeletedFalse(pageable).map(mapper::toDto);
  }

  public Optional<CustomerDto> findById(UUID id) {
    return repository.findByIdAndDeletedFalse(id).map(mapper::toDto);
  }

  @Transactional
  public CustomerDto create(CustomerDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<CustomerDto> update(UUID id, CustomerDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.findById(id).ifPresent(e -> { e.setDeleted(true); repository.save(e); });
    return true;
  }
}
