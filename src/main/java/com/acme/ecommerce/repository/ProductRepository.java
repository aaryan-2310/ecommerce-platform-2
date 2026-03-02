package com.acme.ecommerce.repository;

import com.acme.ecommerce.domain.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
  Page<Product> findAllByDeletedFalse(Pageable pageable);
  Optional<Product> findByIdAndDeletedFalse(UUID id);
}
