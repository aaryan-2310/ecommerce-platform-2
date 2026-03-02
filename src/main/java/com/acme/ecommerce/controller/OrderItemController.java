package com.acme.ecommerce.controller;

import com.acme.ecommerce.dto.OrderItemDto;
import com.acme.ecommerce.service.OrderItemService;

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
@RequestMapping("/api/order-items")
@RequiredArgsConstructor
@Tag(name = "OrderItem", description = "OrderItem CRUD operations")
public class OrderItemController {

  private final OrderItemService service;

  @GetMapping
  @Operation(summary = "List all OrderItem records")
  public Page<OrderItemDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find OrderItem by ID")
  public ResponseEntity<OrderItemDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new OrderItem")
  public ResponseEntity<OrderItemDto> create(@RequestBody OrderItemDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/order-items/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update OrderItem by ID")
  public ResponseEntity<OrderItemDto> update(
      @PathVariable UUID id, @RequestBody OrderItemDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete OrderItem by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
