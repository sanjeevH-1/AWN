package com.artwork.process_manager.repository;

import com.artwork.process_manager.entity.Awlevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AwlevelRepository extends JpaRepository<Awlevel, Integer> {
    // We will use findAll() to get the list of levels
}
