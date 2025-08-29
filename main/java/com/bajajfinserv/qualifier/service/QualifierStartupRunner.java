package com.bajajfinserv.qualifier.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class QualifierStartupRunner implements CommandLineRunner {

    private final RestTemplate restTemplate;
    private final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private final String TEST_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/testWebhook/JAVA";

    public QualifierStartupRunner() {
        this.restTemplate = new RestTemplate();
    }

    @Override
    public void run(String... args) throws Exception {
        try {
            // Step 1: Generate webhook
            System.out.println("Step 1: Generating webhook...");
            JsonNode webhookResponse = generateWebhook();

            if (webhookResponse != null) {
                String webhookUrl = webhookResponse.get("webhook").asText();
                String accessToken = webhookResponse.get("accessToken").asText();

                System.out.println("Webhook URL: " + webhookUrl);
                System.out.println("Access Token received");

                // Step 2: Solve SQL problem (already solved)
                System.out.println("Step 2: SQL problem solved");
                String finalQuery = getSqlSolution();

                // Step 3: Submit solution
                System.out.println("Step 3: Submitting solution...");
                submitSolution(finalQuery, accessToken);

            } else {
                System.err.println("Failed to generate webhook");
            }

        } catch (Exception e) {
            System.err.println("Error in startup process: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private JsonNode generateWebhook() {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("name", "John Doe");
            requestBody.put("regNo", "REG12347");  // Odd number - should get Question 1
            requestBody.put("email", "john@example.com");

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<JsonNode> response = restTemplate.exchange(
                GENERATE_WEBHOOK_URL,
                HttpMethod.POST,
                entity,
                JsonNode.class
            );

            if (response.getStatusCode() == HttpStatus.OK) {
                System.out.println("Webhook generated successfully");
                return response.getBody();
            } else {
                System.err.println("Failed to generate webhook. Status: " + response.getStatusCode());
                return null;
            }

        } catch (Exception e) {
            System.err.println("Error generating webhook: " + e.getMessage());
            return null;
        }
    }

    private String getSqlSolution() {
        // This is the SQL solution for Question 1
        return "SELECT p.AMOUNT AS SALARY, CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, d.DEPARTMENT_NAME FROM PAYMENTS p JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID WHERE DAY(p.PAYMENT_TIME) != 1 ORDER BY p.AMOUNT DESC LIMIT 1;";
    }

    private void submitSolution(String finalQuery, String accessToken) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);  // JWT token in Authorization header

            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("finalQuery", finalQuery);

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(
                TEST_WEBHOOK_URL,
                HttpMethod.POST,
                entity,
                String.class
            );

            System.out.println("Solution submission response: " + response.getStatusCode());
            System.out.println("Response body: " + response.getBody());

        } catch (Exception e) {
            System.err.println("Error submitting solution: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
