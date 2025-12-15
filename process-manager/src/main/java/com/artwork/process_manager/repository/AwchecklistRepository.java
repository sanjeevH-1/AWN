package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awchecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AwchecklistRepository extends JpaRepository<Awchecklist, Integer> {
    // Find questions for a specific level
    List<Awchecklist> findByAwlevelid(Integer awlevelid);
}
