package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Product;
import com.acme.ecommerce.dto.ProductDto;
import com.acme.ecommerce.mapper.ProductMapper;
import com.acme.ecommerce.repository.ProductRepository;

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
public class ProductService {

  private final ProductRepository repository;
  private final ProductMapper mapper;

  public Page<ProductDto> findAll(Pageable pageable) {
    
    return repository.findAllByDeletedFalse(pageable).map(mapper::toDto);
  }

  public Optional<ProductDto> findById(UUID id) {
    return repository.findByIdAndDeletedFalse(id).map(mapper::toDto);
  }

  @Transactional
  public ProductDto create(ProductDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<ProductDto> update(UUID id, ProductDto dto) {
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
