package com.example.leavemanagement.controller;

import com.example.leavemanagement.entity.LeaveRequest;
import com.example.leavemanagement.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LeaveController {

    @Autowired
    private LeaveService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("leave", new LeaveRequest());
        model.addAttribute("leaveList", service.getAllLeaves());
        return "index";
    }

    @PostMapping("/apply")
    public String applyLeave(@ModelAttribute LeaveRequest leaveRequest) {

        leaveRequest.setStatus("Pending");
        service.saveLeave(leaveRequest);

        return "redirect:/";
    }

    @GetMapping("/approve/{id}")
    public String approveLeave(@PathVariable int id) {
        service.updateStatus(id, "Approved");
        return "redirect:/";
    }

    @GetMapping("/reject/{id}")
    public String rejectLeave(@PathVariable int id) {
        service.updateStatus(id, "Rejected");
        return "redirect:/";
    }
}
