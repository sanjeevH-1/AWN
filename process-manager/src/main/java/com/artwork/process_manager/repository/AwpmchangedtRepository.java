package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awpmchangedt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AwpmchangedtRepository extends JpaRepository<Awpmchangedt, Integer> {
    // Later we will use this for the Dashboard
    List<Awpmchangedt> findByUseridAndStatus(String userid, Integer status);
    // Find the NEXT step: Same Project, Higher Level ID, Order by Level ID (to get the immediate next)
    Awpmchangedt findFirstByAwpmchangeidAndAwlevelIdGreaterThanOrderByAwlevelIdAsc(Integer awpmchangeid, Integer currentLevelId);

    // Find all tasks for a specific change request (useful for checking status)
    List<Awpmchangedt> findByAwpmchangeid(Integer awpmchangeid);

    // Find the PREVIOUS step: Same Project, Lower Level ID, Order by Level ID Descending (to get immediate previous)
    Awpmchangedt findFirstByAwpmchangeidAndAwlevelIdLessThanOrderByAwlevelIdDesc(Integer awpmchangeid, Integer currentLevelId);
}
