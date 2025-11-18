package com.example.demo.util;
    
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ApiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String fetchData(String url) {
        return restTemplate.getForObject(url, String.class);
    }

    // Add more helper methods as needed
}