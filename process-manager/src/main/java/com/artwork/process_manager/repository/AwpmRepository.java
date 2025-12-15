package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awpm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AwpmRepository extends JpaRepository<Awpm, Integer> {
    // Find the master record by Item Code
    Optional<Awpm> findByItemCd(String itemCd);
}
