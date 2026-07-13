package com.example.ats.service;

import org.springframework.stereotype.Service;
import org.springframework.scheduling.annotation.Async;
@Service
public class NotificationService {
    @Async
    public void sendJobAlerts(String jobTitle){
        System.out.println("📧 [ASYNC] Preparing to send alerts for: " + jobTitle + " on thread: " + Thread.currentThread().getName());
        try{
            Thread.sleep(5000);
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        System.out.println("✅ [ASYNC] Finished sending 500 emails for: " + jobTitle);
    }
}
