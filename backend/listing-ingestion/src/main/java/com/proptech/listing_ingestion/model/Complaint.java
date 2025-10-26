package com.proptech.listing_ingestion.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "complaints")
public class Complaint {
    @Id
    private String id;
    private String complaintNumber;
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String category;
    private String issueType; // Added for frontend compatibility
    private String description;
    private String rawAddress; // Added for frontend compatibility
    private String status;
    private Double latitude;
    private Double longitude;
    private String imagePath;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate; // Added for frontend compatibility
}
