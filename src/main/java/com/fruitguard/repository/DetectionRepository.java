package com.fruitguard.repository;

import com.fruitguard.entity.Detection;
import com.fruitguard.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DetectionRepository
        extends JpaRepository<Detection, UUID> {

    List<Detection> findAllByUserOrderByCreatedAtDesc(User user);

    Optional<Detection> findByIdAndUser(UUID id, User user);

    long countByUser(User user);
}