package com.eventpower.utils;

import com.eventpower.dto.EventDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class EventApiClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String baseUrl = "http://localhost:8080/api/events";

    public List<EventDTO> getSuggestedEvents() {
        return restTemplate.exchange(
                baseUrl + "/suggest",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<EventDTO>>() {}
        ).getBody();
    }

    public List<EventDTO> getAllEvents() {
        return restTemplate.exchange(
                baseUrl,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<EventDTO>>() {}
        ).getBody();
    }

    public EventDTO getEventById(Long id) {
        return restTemplate.getForObject(baseUrl + "/" + id, EventDTO.class);
    }

    public List<EventDTO> getEventsByKeyword(String keyword) {
        return restTemplate.exchange(
                baseUrl + "/fetch/keyword/" + keyword ,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<EventDTO>>() {}
        ).getBody();
    }

    public List<EventDTO> getFavoriteEvents() {
        return restTemplate.exchange(
                baseUrl + "/favorites",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<EventDTO>>() {}
        ).getBody();
    }

    public void favoriteEvent(Long eventId) {
        restTemplate.postForObject(
                baseUrl + "/favorite/" + eventId,
                null,
                EventDTO.class
        );
    }
}