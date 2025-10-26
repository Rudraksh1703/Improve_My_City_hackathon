package com.proptech.listing_ingestion.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@Slf4j
public class WebController {

    /**
     * Main page - complaint submission form
     */
    @GetMapping("/")
    public String index(Model model) {
        log.info("🏠 Serving main page");
        model.addAttribute("title", "Improve My City - Complaint Management");
        return "index";
    }

    /**
     * Admin dashboard
     */
    @GetMapping("/admin")
    public String admin(Model model) {
        log.info("📊 Serving admin dashboard");
        model.addAttribute("title", "Admin Dashboard - Improve My City");
        return "admin";
    }

    /**
     * Complaint tracking page
     */
    @GetMapping("/track/{complaintNumber}")
    public String trackComplaint(@PathVariable String complaintNumber, Model model) {
        log.info("🔍 Serving complaint tracking page for: {}", complaintNumber);
        model.addAttribute("complaintNumber", complaintNumber);
        model.addAttribute("title", "Track Complaint - " + complaintNumber);
        return "track";
    }

    /**
     * About page
     */
    @GetMapping("/about")
    public String about(Model model) {
        log.info("📖 Serving about page");
        model.addAttribute("title", "About - Improve My City");
        return "about";
    }

    /**
     * API documentation page
     */
    @GetMapping("/api-docs")
    public String apiDocs(Model model) {
        log.info("📚 Serving API documentation");
        model.addAttribute("title", "API Documentation - Improve My City");
        return "api-docs";
    }
}
