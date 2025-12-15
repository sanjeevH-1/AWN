package com.artwork.process_manager.controller;

import com.artwork.process_manager.service.AwfgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AwfgController {

    @Autowired
    private AwfgService service;

    // This handles the URL: http://localhost:8080/artwork/initiation
    @GetMapping("/artwork/initiation")
    public String showInitiationPage(Model model) {
        // Fetch data from DB
        var items = service.getAllItems();

        // Put data into the "Model" so HTML can use it
        model.addAttribute("fgItems", items);

        // Return the name of the HTML file (without .html)
        return "initiation";
    }
    // Add this new method inside the class
    @PostMapping("/artwork/initiate")
    public String initiateArtwork(@RequestParam("itemCd") String itemCd) {
        // Call the service
        service.initiateArtwork(itemCd);

        // Redirect back to the list page so the user sees the updated status
        return "redirect:/artwork/initiation";
    }
}
