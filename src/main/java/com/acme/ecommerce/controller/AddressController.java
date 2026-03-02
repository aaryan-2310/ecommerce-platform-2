package com.acme.ecommerce.controller;

import com.acme.ecommerce.dto.AddressDto;
import com.acme.ecommerce.service.AddressService;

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
@RequestMapping("/api/addresss")
@RequiredArgsConstructor
@Tag(name = "Address", description = "Address CRUD operations")
public class AddressController {

  private final AddressService service;

  @GetMapping
  @Operation(summary = "List all Address records")
  public Page<AddressDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Address by ID")
  public ResponseEntity<AddressDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Address")
  public ResponseEntity<AddressDto> create(@RequestBody AddressDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/addresss/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Address by ID")
  public ResponseEntity<AddressDto> update(
      @PathVariable UUID id, @RequestBody AddressDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Address by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
