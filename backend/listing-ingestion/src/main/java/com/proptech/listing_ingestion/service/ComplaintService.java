package com.proptech.listing_ingestion.service;

import com.proptech.listing_ingestion.model.Complaint;
import com.proptech.listing_ingestion.repository.ComplaintRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ComplaintService {
    private final ComplaintRepository complaintRepository;

    public Complaint submitComplaint(Complaint complaint, MultipartFile image) {

        // Generate complaint number
        String complaintNumber = generateComplaintNumber();
        complaint.setComplaintNumber(complaintNumber);
        complaint.setStatus("PENDING");
        complaint.setCreatedDate(LocalDateTime.now());
        complaint.setUpdatedDate(LocalDateTime.now()); // Set updatedDate for frontend compatibility
        complaint.setIssueType(complaint.getCategory()); // Set issueType for frontend compatibility
        complaint.setRawAddress(complaint.getDescription()); // Set rawAddress for frontend compatibility

        // Save image if present
        if (image != null && !image.isEmpty()) {
            try {
                String imagePath = saveImage(image, complaintNumber);
                complaint.setImagePath(imagePath);
            } catch (IOException e) {
                log.error("Failed to save image", e);
            }
        }

        // Save to MongoDB
        Complaint saved = null;
        try {
            saved = complaintRepository.save(complaint);
            log.info("Complaint saved: {}", complaintNumber);
            return saved;
        } catch (Exception ex) {
            log.error("Failed to save complaint: {}", ex.getMessage());
            throw ex;
        }
    }

    private String generateComplaintNumber() {
        String datePrefix = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();

        // Count complaints created today using findAll and filter
        List<Complaint> allComplaints = complaintRepository.findAll();
        long count = allComplaints.stream()
                .filter(complaint -> complaint.getCreatedDate() != null && complaint.getCreatedDate().isAfter(startOfDay))
                .count();

        return String.format("CMP%s%03d", datePrefix, count + 1);
    }

    private String saveImage(MultipartFile image, String complaintNumber) throws IOException {
        String uploadDir = "uploads/complaints/";
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String filename = complaintNumber + "_" + image.getOriginalFilename();
        Path filePath = uploadPath.resolve(filename);
        Files.copy(image.getInputStream(), filePath);

        return filePath.toString();
    }

    public Optional<Complaint> getComplaintByNumber(String complaintNumber) {
        return complaintRepository.findByComplaintNumber(complaintNumber);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public List<Complaint> getComplaintsByStatus(String status) {
        return complaintRepository.findByStatus(status);
    }

    public List<Complaint> getComplaintsByCategory(String category) {
        return complaintRepository.findByCategory(category);
    }
}