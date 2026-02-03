package com.smart.app.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class IFSCVerificationService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public boolean verifyIFSC(String ifscCode) {
        // Basic IFSC format validation
        if (ifscCode == null || ifscCode.length() != 11) {
            return false;
        }
        
        // IFSC format: First 4 chars are alphabets, 5th is 0, last 6 are alphanumeric
        String pattern = "^[A-Z]{4}0[A-Z0-9]{6}$";
        if (!ifscCode.matches(pattern)) {
            return false;
        }
        
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            String url = "https://ifsc.razorpay.com/" + ifscCode;
            var response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            
            if (response.getBody() != null) {
                JsonNode jsonNode = objectMapper.readTree(response.getBody());
                return jsonNode.has("BANK") && jsonNode.has("BRANCH");
            }
            return true; // If API fails, allow registration with format validation
        } catch (Exception e) {
            // If API fails, allow registration with basic format validation
            return true;
        }
    }

    public String getBankName(String ifscCode) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            HttpEntity<String> entity = new HttpEntity<>(headers);
            
            String url = "https://ifsc.razorpay.com/" + ifscCode;
            var response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            
            if (response.getBody() != null) {
                JsonNode jsonNode = objectMapper.readTree(response.getBody());
                return jsonNode.get("BANK").asText();
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}