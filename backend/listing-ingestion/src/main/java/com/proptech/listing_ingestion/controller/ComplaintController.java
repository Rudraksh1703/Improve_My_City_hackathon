package com.proptech.listing_ingestion.controller;

import com.proptech.listing_ingestion.model.Complaint;
import com.proptech.listing_ingestion.service.ComplaintService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, Object>> submitComplaint(
            @RequestParam("userId") String userId,
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("phone") String phone,
            @RequestParam("category") String category,
            @RequestParam("description") String description,
            @RequestParam(value = "latitude", required = false) Double latitude,
            @RequestParam(value = "longitude", required = false) Double longitude,
            @RequestParam(value = "image", required = false) MultipartFile image) {

        log.info("Received complaint from: {}", name);

        try {
            Complaint complaint = new Complaint();
            complaint.setUserId(userId);
            complaint.setName(name);
            complaint.setEmail(email);
            complaint.setPhone(phone);
            complaint.setCategory(category);
            complaint.setIssueType(category); // Set issueType for frontend compatibility
            complaint.setDescription(description);
            complaint.setRawAddress(description); // Set rawAddress for frontend compatibility

            Complaint saved = complaintService.submitComplaint(complaint, image);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("complaintNumber", saved.getComplaintNumber());
            response.put("message", "Complaint submitted successfully");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Error submitting complaint", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping("/{complaintNumber}")
    public ResponseEntity<Complaint> getComplaint(@PathVariable String complaintNumber) {
        return complaintService.getComplaintByNumber(complaintNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Complaint>> getAllComplaints() {
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Complaint>> getComplaintsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(complaintService.getComplaintsByStatus(status));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Complaint>> getComplaintsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(complaintService.getComplaintsByCategory(category));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "Complaints"));
    }
}
