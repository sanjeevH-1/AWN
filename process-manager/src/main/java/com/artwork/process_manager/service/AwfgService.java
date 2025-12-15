package com.artwork.process_manager.service;

import java.util.Optional;
import com.artwork.process_manager.entity.Awfg;
import com.artwork.process_manager.repository.AwfgRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AwfgService {

    @Autowired
    private AwfgRepository repository;

    public List<Awfg> getAllItems() {
        return repository.findAll();
    }

    // Add this new method inside the class
    public void initiateArtwork(String itemCd) {
        // 1. Find the item
        Awfg item = repository.findByItemCd(itemCd)
                .orElseThrow(() -> new RuntimeException("Item not found: " + itemCd));

        // 2. Logic: If exists, update Status to 3
        item.setStatus(3); // 3 = Change Initiated

        // 3. Save changes
        repository.save(item);
    }

    // Add this inside the class
    public Awfg getItemById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
    }
}
