package com.acme.ecommerce.service;

import com.acme.ecommerce.domain.Review;
import com.acme.ecommerce.dto.ReviewDto;
import com.acme.ecommerce.mapper.ReviewMapper;
import com.acme.ecommerce.repository.ReviewRepository;
import com.acme.ecommerce.service.ReviewService;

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
class ReviewServiceTest {

  @Mock private ReviewRepository repository;
  @Mock private ReviewMapper mapper;
  @InjectMocks private ReviewService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Review();
    var dto = new ReviewDto();
    when(repository.findAllByDeletedFalse(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
