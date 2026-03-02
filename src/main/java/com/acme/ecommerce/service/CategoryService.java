package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Category;
import com.acme.ecommerce.dto.CategoryDto;
import com.acme.ecommerce.mapper.CategoryMapper;
import com.acme.ecommerce.repository.CategoryRepository;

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
public class CategoryService {

  private final CategoryRepository repository;
  private final CategoryMapper mapper;

  public Page<CategoryDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<CategoryDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public CategoryDto create(CategoryDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<CategoryDto> update(UUID id, CategoryDto dto) {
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
