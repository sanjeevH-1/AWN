package com.artwork.process_manager.controller;

import com.artwork.process_manager.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // URL: http://localhost:8080/dashboard?user=designer
    @GetMapping("/dashboard")
    public String showDashboard(@RequestParam(value = "user", defaultValue = "designer") String userId,
                                Model model) {

        var tasks = dashboardService.getTasksForUser(userId);

        model.addAttribute("tasks", tasks);
        model.addAttribute("currentUser", userId); // Show who is logged in

        return "dashboard";
    }
}
