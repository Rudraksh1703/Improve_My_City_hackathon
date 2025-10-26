package com.proptech.listing_ingestion.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:improve.my.cityy@gmail.com}")
    private String fromAddress;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendComplaintConfirmation(String toEmail, String complaintId) {
        if (toEmail == null || toEmail.isEmpty()) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setFrom(fromAddress);
        message.setSubject("Complaint Submission Status");
        message.setText("Dear user,\n\nYour complaint (ID: " + complaintId + ") has been successfully submitted.\nOur team will look into it soon.\n\nThank you,\nMunicipal Corporation");

        mailSender.send(message);
    }

    public void sendComplaintFailure(String toEmail) {
        if (toEmail == null || toEmail.isEmpty()) return;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setFrom(fromAddress);
        message.setSubject("Complaint Submission Failed");
        message.setText("Dear user,\n\nWe are sorry. Your complaint could not be registered at this time. Please try again later.\n\nThank you,\nMunicipal Corporation");

        mailSender.send(message);
    }
}
