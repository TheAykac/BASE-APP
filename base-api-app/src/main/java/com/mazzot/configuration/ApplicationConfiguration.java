package com.mazzot.configuration;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.mazzot.constants.ApplicationConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;

@Configuration
public class ApplicationConfiguration {
    private final RestTemplateBuilder restTemplateBuilder;

    @Autowired
    public ApplicationConfiguration(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplateBuilder = restTemplateBuilder;
    }

    @Bean
    public RestTemplate restTemplate() {
        return restTemplateBuilder.setConnectTimeout(Duration.ofMillis(ApplicationConstants.REST_TIMEOUT)).setReadTimeout(Duration.ofMillis(ApplicationConstants.REST_TIMEOUT)).build();
    }

    @Bean
    public FirebaseApp firebaseApp() throws IOException {

        InputStream serviceAccount = getClass().getClassLoader().getResourceAsStream("travel.json");


        FirebaseOptions options = new FirebaseOptions.Builder()
                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                .build();

        return FirebaseApp.initializeApp(options);
    }

}
