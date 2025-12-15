package com.artwork.process_manager.controller;
import com.artwork.process_manager.service.AwpmchangeService; // Import this
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.multipart.MultipartFile;
import com.artwork.process_manager.entity.Awfg;
import com.artwork.process_manager.entity.Awpmchange;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import com.artwork.process_manager.service.AwfgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AwpmchangeController {

    @Autowired
    private AwfgService awfgService;

    // Inject the new service
    @Autowired
    private AwpmchangeService awpmchangeService;

    @GetMapping("/artwork/generate-process")
    public String showProcessForm(@RequestParam("awfgid") Integer awfgid, Model model) {
        // 1. Fetch the existing Item details to show on screen
        Awfg item = awfgService.getItemById(awfgid);

        // 2. Create a blank object for the form to fill
        Awpmchange changeRequest = new Awpmchange();
        changeRequest.setAwfgid(item.getAwfgid());
        changeRequest.setItemCd(item.getItemCd()); // Pre-fill Item Code

        // 3. Send data to HTML
        model.addAttribute("item", item);
        model.addAttribute("changeRequest", changeRequest);



        return "process_form";
    }

    @PostMapping("/artwork/save-process")
    public String saveProcess(@ModelAttribute Awpmchange changeRequest,
                              @RequestParam("file") MultipartFile file) {
        try {
            // Call the service to save form + file
            awpmchangeService.saveChangeRequest(changeRequest, file);

            // On success, go back to the main list
            return "redirect:/artwork/initiation";

        } catch (Exception e) {
            e.printStackTrace();
            return "error"; // You can make a simple error.html later if needed
        }
    }

    @GetMapping("/artwork/download/{id}")

    public ResponseEntity<byte[]> downloadFile(@PathVariable Integer id) {
        Awpmchange header = awpmchangeService.findById(id);

        if (header == null || header.getAttachment() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + header.getAttachName() + "\"")
                .body(header.getAttachment());
    }


}
