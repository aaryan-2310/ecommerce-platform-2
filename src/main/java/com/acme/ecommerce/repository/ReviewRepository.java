package com.acme.ecommerce.repository;

import com.acme.ecommerce.domain.Review;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
  Page<Review> findAllByDeletedFalse(Pageable pageable);
  Optional<Review> findByIdAndDeletedFalse(UUID id);
}
