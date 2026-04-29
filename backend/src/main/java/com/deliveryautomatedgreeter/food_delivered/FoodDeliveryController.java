package com.deliveryautomatedgreeter.food_delivered;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/delivery")
public class FoodDeliveryController {
    private long lastDeliveryTime = 0;
    private boolean isDelivered = false;
    private final long OPEN_WINDOW = 60000; // 1 minute

    @PostMapping("/notify")
    public ResponseEntity<String> receiveNotification(@RequestBody String body) {
        if (body.contains("delivered")) {
            this.lastDeliveryTime = System.currentTimeMillis();
            this.isDelivered = true;
            System.out.println("Status: Waiting for delivery person at the door...");
            return ResponseEntity.ok("Delivery Successful");
        } else {
            System.out.println("Status: false alarm");
            return ResponseEntity.ok("Delivery failed");
        }
    }

    @GetMapping("/send-audio")
    public String sendAudio() {
        long now = System.currentTimeMillis();
        if (isDelivered && (now - lastDeliveryTime) < OPEN_WINDOW) {
            isDelivered = false; // Reset to ensure the audio only plays once per delivery
            return "PLAY_THANK_YOU";
        }
        return "PLAY_NOTHING";
    }
}
