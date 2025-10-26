package com.proptech.listing_ingestion.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/chatbot")
@CrossOrigin(origins = "*")
public class ChatbotController {

    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        log.info("Chatbot: {}", message);

        String response = getResponse(message);
        return ResponseEntity.ok(Map.of("response", response));
    }

    private String getResponse(String msg) {
        String m = msg.toLowerCase();

        if (m.contains("track") || m.contains("status")) {
            return "🔍 To track your complaint status, please provide your complaint number and email address. You can find this information in the confirmation email you received.";
        }
        if (m.contains("submit") || m.contains("complaint")) {
            return "📝 I can help you submit a complaint! Click the 'Submit Complaint' button to get started. You'll need to provide details about the issue, location, and optionally upload photos.";
        }
        if (m.contains("location") || m.contains("where")) {
            return "📍 Your location is automatically detected when you open the website. This helps us route your complaint to the correct department. You can also manually update your location using the 'Get My Current Location' button in the form.";
        }
        if (m.contains("image") || m.contains("photo")) {
            return "📸 You can upload multiple images (up to 5) to help us better understand the issue. Supported formats: JPG, PNG, GIF. Maximum size: 5MB per image.";
        }
        if (m.contains("help") || m.contains("what")) {
            return "🤖 I'm here to help with:\n• Submitting complaints\n• Tracking complaint status\n• Information about city services\n• General assistance\n\nWhat specific information do you need?";
        }
        if (m.contains("category") || m.contains("type")) {
            return "📋 We handle various types of complaints:\n• 🛣️ Potholes and Road Damage\n• 💡 Street Light Issues\n• 🗑️ Garbage Collection Problems\n• 💧 Water Supply Issues\n• 🚦 Traffic Signal Problems\n• 🌊 Drainage Issues\n• ❓ Other City Services\n\nWhich type of issue are you reporting?";
        }
        if (m.contains("hello") || m.contains("hi") || m.contains("hey")) {
            return "🤖 Hello! I'm your AI assistant for Improve My City!\n\nI can help you with:\n• 📝 **Submit Complaints:** Report city issues with photos and location\n• 🔍 **Track Status:** Check your complaint progress\n• 📍 **Auto-Location:** Get coordinates and address automatically\n• 💬 **General Help:** Information about city services\n\nHow can I help you today?";
        }
        if (m.contains("thank")) {
            return "😊 You're very welcome! I'm here whenever you need help with city services or complaints. Have a great day!";
        }
        if (m.contains("contact") || m.contains("support")) {
            return "📞 For urgent issues, please contact your local municipal office directly.\n\nFor technical support with this website, you can reach out through our feedback form or check the system status indicators.";
        }

        return "🤖 I'm your AI assistant for Improve My City! I can help you with:\n\n📝 **Submit Complaints:** Report city issues with photos and location\n🔍 **Track Status:** Check your complaint progress\n📍 **Auto-Location:** Get coordinates and address automatically\n💬 **General Help:** Information about city services\n\nWhat would you like to know?";
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP", "service", "Chatbot"));
    }
}
