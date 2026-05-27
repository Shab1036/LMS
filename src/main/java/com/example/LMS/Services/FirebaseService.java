package com.example.LMS.Services;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class FirebaseService {
    @PostConstruct
    public void initFirebase() {
        try {
            // Only initialize once
            if (FirebaseApp.getApps().isEmpty()) {

                InputStream serviceAccount =
                        getClass()
                                .getClassLoader()
                                .getResourceAsStream("serviceAccountKey.json");

                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(
                                GoogleCredentials.fromStream(serviceAccount)
                        )
                        .build();

                FirebaseApp.initializeApp(options);
                System.out.println("Firebase initialized successfully");
            }
        } catch (Exception e) {
            System.out.println("Firebase init failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void sendNotification(String deviceToken,
                                 String title,
                                 String body) {
        try {
            Message message = Message.builder()
                    .setToken(deviceToken)
                    .setNotification(
                            Notification.builder()
                                    .setTitle(title)
                                    .setBody(body)
                                    .build()
                    )
                    .build();

            String response = FirebaseMessaging
                    .getInstance()
                    .send(message);

            System.out.println("Notification sent: " + response);

        } catch (Exception e) {
            System.out.println("Notification failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
