package com.acme.ecommerce.controller;

import com.acme.ecommerce.dto.CustomerDto;
import com.acme.ecommerce.service.CustomerService;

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
@RequestMapping("/api/customers")
@RequiredArgsConstructor
@Tag(name = "Customer", description = "Customer CRUD operations")
public class CustomerController {

  private final CustomerService service;

  @GetMapping
  @Operation(summary = "List all Customer records")
  public Page<CustomerDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Customer by ID")
  public ResponseEntity<CustomerDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Customer")
  public ResponseEntity<CustomerDto> create(@RequestBody CustomerDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/customers/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Customer by ID")
  public ResponseEntity<CustomerDto> update(
      @PathVariable UUID id, @RequestBody CustomerDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Customer by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
