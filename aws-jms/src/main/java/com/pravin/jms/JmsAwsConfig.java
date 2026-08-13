package com.example.jms.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;

@Configuration
public class SecretsManagerConfig {

    @Bean
    public MqCredentials mqCredentials() throws Exception {

        String secretName = System.getenv("MQ_SECRET_NAME");

        if (secretName == null || secretName.isBlank()) {
            throw new IllegalStateException(
                    "MQ_SECRET_NAME environment variable is not configured"
            );
        }

        String region = System.getenv()
                .getOrDefault("AWS_REGION", "ap-south-1");

        try (SecretsManagerClient client = SecretsManagerClient.builder()
                .region(Region.of(region))
                .build()) {

            GetSecretValueRequest request =
                    GetSecretValueRequest.builder()
                            .secretId(secretName)
                            .build();

            String secretString = client
                    .getSecretValue(request)
                    .secretString();

            ObjectMapper mapper = new ObjectMapper();

            JsonNode json = mapper.readTree(secretString);

            return new MqCredentials(
                    json.get("username").asText(),
                    json.get("password").asText()
            );
        }
    }

    public record MqCredentials(
            String username,
            String password
    ) {
    }
}