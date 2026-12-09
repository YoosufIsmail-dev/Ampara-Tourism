package com.ampara.tourism.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.messaging.FirebaseMessaging;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStream;

@Configuration
@ConditionalOnProperty(
        name = "app.firebase.enabled",
        havingValue = "true"
)
public class FirebaseConfig {

    @Value("${firebase.credential.path}")
    private Resource credentialResource;

    @PostConstruct
    void validate() {
        if (credentialResource == null || !credentialResource.exists()) {
            throw new IllegalStateException(
                    "Firebase credential file not found. " +
                    "Check that 'firebase.credential.path' points to a valid JSON file " +
                    "(e.g. classpath:serviceAccountKey.json)."
            );
        }
    }

    @Bean
    public FirebaseApp firebaseApp() throws IOException {

        GoogleCredentials credentials;
        try (InputStream serviceAccount = credentialResource.getInputStream()) {
            credentials = GoogleCredentials.fromStream(serviceAccount);
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to parse Firebase service account JSON. " +
                    "Ensure the file at 'firebase.credential.path' is a valid service account key.", e);
        }

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(credentials)
                .build();

        if (FirebaseApp.getApps().isEmpty()) {
            return FirebaseApp.initializeApp(options);
        }
        return FirebaseApp.getInstance();
    }

    @Bean
    public FirebaseMessaging firebaseMessaging(FirebaseApp firebaseApp) {
        return FirebaseMessaging.getInstance(firebaseApp);
    }
}