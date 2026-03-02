package com.acme.ecommerce.controller;

import com.acme.ecommerce.dto.CustomerOrderDto;
import com.acme.ecommerce.service.CustomerOrderService;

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
@RequestMapping("/api/customer-orders")
@RequiredArgsConstructor
@Tag(name = "CustomerOrder", description = "CustomerOrder CRUD operations")
public class CustomerOrderController {

  private final CustomerOrderService service;

  @GetMapping
  @Operation(summary = "List all CustomerOrder records")
  public Page<CustomerOrderDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find CustomerOrder by ID")
  public ResponseEntity<CustomerOrderDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new CustomerOrder")
  public ResponseEntity<CustomerOrderDto> create(@RequestBody CustomerOrderDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/customer-orders/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update CustomerOrder by ID")
  public ResponseEntity<CustomerOrderDto> update(
      @PathVariable UUID id, @RequestBody CustomerOrderDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete CustomerOrder by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
