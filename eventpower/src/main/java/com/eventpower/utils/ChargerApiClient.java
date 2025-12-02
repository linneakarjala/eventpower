package com.eventpower.utils;

import com.eventpower.dto.ChargerDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class ChargerApiClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "http://localhost:8080/api/chargers";

    public List<ChargerDTO> getCharger(Long eventId) {
        return restTemplate.exchange(
                baseUrl + "/fetch/" + eventId,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ChargerDTO>>() {}
        ).getBody();
    }

    public List<ChargerDTO> fetchChargersByDistance(Long eventId, Float distance) {
        return restTemplate.exchange(
                baseUrl + "/fetch/" + eventId + "/distance/" + distance,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<ChargerDTO>>() {}
        ).getBody();
    }
}