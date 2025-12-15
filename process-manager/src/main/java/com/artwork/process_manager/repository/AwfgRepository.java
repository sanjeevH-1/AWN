package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awfg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AwfgRepository extends JpaRepository<Awfg, Integer> {
    // Custom queries can go here later, for example:
    // Optional<Awfg> findByItemCd(String itemCd);

    boolean existsByItemCd(String itemCd);

    Optional<Awfg> findByItemCd(String itemCd);
}
