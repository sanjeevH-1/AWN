package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awpmchange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AwpmchangeRepository extends JpaRepository<Awpmchange, Integer> {
    // Find the change request associated with a specific Sales Order Item
    Optional<Awpmchange> findByAwfgid(Integer awfgid);
}
