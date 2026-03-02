package com.acme.ecommerce.repository;

import com.acme.ecommerce.domain.Customer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {
  Page<Customer> findAllByDeletedFalse(Pageable pageable);
  Optional<Customer> findByIdAndDeletedFalse(UUID id);
}
