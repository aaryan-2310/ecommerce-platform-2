package com.acme.ecommerce.controller;

import com.acme.ecommerce.dto.CategoryDto;
import com.acme.ecommerce.service.CategoryService;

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
@RequestMapping("/api/categorys")
@RequiredArgsConstructor
@Tag(name = "Category", description = "Category CRUD operations")
public class CategoryController {

  private final CategoryService service;

  @GetMapping
  @Operation(summary = "List all Category records")
  public Page<CategoryDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Category by ID")
  public ResponseEntity<CategoryDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Category")
  public ResponseEntity<CategoryDto> create(@RequestBody CategoryDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/categorys/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Category by ID")
  public ResponseEntity<CategoryDto> update(
      @PathVariable UUID id, @RequestBody CategoryDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Category by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
