package org.example.coursedashboard.services;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

import java.io.IOException;
import java.io.InputStream;

public class FirebaseConfig {

    private static boolean initialized = false;

    public static synchronized void initialize() throws IOException {
        if (initialized) return;

        InputStream serviceAccount =
                FirebaseConfig.class.getResourceAsStream("/serviceAccountKey.json");

        if (serviceAccount == null) {
            throw new IOException("serviceAccountKey.json not found in resources folder.");
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        FirebaseApp.initializeApp(options);
        initialized = true;

        System.out.println("Firebase connected successfully.");
    }
}