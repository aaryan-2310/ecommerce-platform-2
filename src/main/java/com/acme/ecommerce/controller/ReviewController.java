package com.acme.ecommerce.controller;

import com.acme.ecommerce.dto.ReviewDto;
import com.acme.ecommerce.service.ReviewService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@Tag(name = "Review", description = "Review CRUD operations")
public class ReviewController {

  private final ReviewService service;

  @GetMapping
  @Operation(summary = "List all Review records")
  public Page<ReviewDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Review by ID")
  public ResponseEntity<ReviewDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Review")
  public ResponseEntity<ReviewDto> create(@RequestBody ReviewDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/reviews/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Review by ID")
  public ResponseEntity<ReviewDto> update(
      @PathVariable UUID id, @RequestBody ReviewDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Review by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
