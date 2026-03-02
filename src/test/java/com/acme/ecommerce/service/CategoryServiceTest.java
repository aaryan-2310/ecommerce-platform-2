package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Category;
import com.acme.ecommerce.dto.CategoryDto;
import com.acme.ecommerce.mapper.CategoryMapper;
import com.acme.ecommerce.repository.CategoryRepository;
import com.acme.ecommerce.service.CategoryService;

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
class CategoryServiceTest {

  @Mock private CategoryRepository repository;
  @Mock private CategoryMapper mapper;
  @InjectMocks private CategoryService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Category();
    var dto = new CategoryDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
