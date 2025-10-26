package com.proptech.listing_ingestion.repository;
import com.proptech.listing_ingestion.model.Complaint;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ComplaintRepository extends MongoRepository<Complaint, String> {

    Optional<Complaint> findByComplaintNumber(String complaintNumber);

    List<Complaint> findByStatus(String status);

    List<Complaint> findByCategory(String category);
}