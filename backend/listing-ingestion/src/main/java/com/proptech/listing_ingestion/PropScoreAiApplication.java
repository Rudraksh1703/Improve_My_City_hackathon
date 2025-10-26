package com.proptech.listing_ingestion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PropScoreAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PropScoreAiApplication.class, args);
        System.out.println("🚀 Improve My City Application Started Successfully!");
        System.out.println("📍 Access URL: http://localhost:8080");
        System.out.println("📊 Admin Panel: http://localhost:8080/admin");
    }
}
