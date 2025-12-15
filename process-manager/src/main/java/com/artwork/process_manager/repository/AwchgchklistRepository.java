package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awchgchklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AwchgchklistRepository extends JpaRepository<Awchgchklist, Integer> {
    // Find checkboxes for a specific task
    List<Awchgchklist> findByAwpmchangedtid(Integer awpmchangedtid);
}
