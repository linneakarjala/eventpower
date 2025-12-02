package com.eventpower.service.implementation;

import com.eventpower.dto.EventDTO;
import com.eventpower.entity.Event;
import com.eventpower.repository.EventRepository;
import com.eventpower.repository.FavoriteEventRepository;
import com.eventpower.service.EventService;
import com.eventpower.utils.ApiClient;
import com.eventpower.utils.EventMapper;
import com.eventpower.utils.EventEntityMapper;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final FavoriteEventRepository favoriteEventRepository;
    private final ApiClient apiClient;
    private final HandleEventData eventDataHandler;
    private final EventMapper eventMapper;
    private final EventEntityMapper eventEntityMapper;

    @Value("${ticketmaster.api.key:}")
    private String apiKey;

    @Autowired
    public EventServiceImpl(EventRepository eventRepository, FavoriteEventRepository favoriteEventRepository, ApiClient apiClient) {
        this.eventRepository = eventRepository;
        this.favoriteEventRepository = favoriteEventRepository;
        this.apiClient = apiClient;
        this.eventDataHandler = new HandleEventData();
        this.eventMapper = new EventMapper();
        this.eventEntityMapper = new EventEntityMapper();
    }

    @Override
    public List<EventDTO> getAllEvents() {
        List<Event> events = (List<Event>) eventRepository.findAll();
        return events.stream()
                .map(eventMapper)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDTO> getFavoriteEvents() {
        List<Event> events = favoriteEventRepository.findByIsFavoriteTrue();
        return events.stream()
                .map(eventMapper)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EventDTO> getEventById(Long id) {
        return eventRepository.findById(id)
                .map(eventMapper);
    }

    @Override
    public EventDTO saveEvent(EventDTO eventDTO) {
        Event event = eventEntityMapper.apply(eventDTO);
        eventRepository.save(event);
        return eventDTO;
    }

    @Override
    public Optional<EventDTO> favoriteEvent(Long id) {
        Optional<Event> eventOpt = eventRepository.findById(id);
        if (eventOpt.isPresent()) {
            Event event = eventOpt.get();
            event.setFavorite(!event.getIsFavorite());
            Event saved = favoriteEventRepository.save(event);
            return Optional.of(eventMapper.apply(saved));
        }
        return Optional.empty();
    }

    @Override
    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    @Override
    public List<EventDTO> getSuggestedEvents() {
        String url = "https://app.ticketmaster.com/discovery/v2/suggest?countryCode=FI" +
                "&apikey=" + apiKey;

        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse events using your handler
        List<Event> events = eventDataHandler.parseEventData(jsonResponse);

        System.out.println("Parsed " + events.size() + " events from Ticketmaster");

        // Save all events directly to database
        List<Event> savedEvents = new ArrayList<>();
        for (Event event : events) {
            Event saved = eventRepository.save(event);
            savedEvents.add(saved);
        }

        System.out.println("Saved " + savedEvents.size() + " events to database");

        // Convert to DTOs and return
        return savedEvents.stream()
                .map(eventMapper)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDTO> fetchEventsFromTicketmaster(String city) {
        String url = "https://app.ticketmaster.com/discovery/v2/events?city=" + city +
                "&countryCode=FI&apikey=" + apiKey;

        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse events using your handler
        List<Event> events = eventDataHandler.parseEventData(jsonResponse);

        System.out.println("Parsed " + events.size() + " events from Ticketmaster");

        // Save all events directly to database
        List<Event> savedEvents = new ArrayList<>();
        for (Event event : events) {
            Event saved = eventRepository.save(event);
            savedEvents.add(saved);
        }

        System.out.println("Saved " + savedEvents.size() + " events to database");

        // Convert to DTOs and return
        EventMapper eventMapper = new EventMapper();
        return savedEvents.stream()
                .map(eventMapper)
                .collect(Collectors.toList());
    }

@Override
    public List<EventDTO> fetchEventsByKeyword(String keyword) {
        String url = "https://app.ticketmaster.com/discovery/v2/events?keyword=" + keyword +
                "&countryCode=FI&apikey=" + apiKey;

        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse events using your handler
        List<Event> events = eventDataHandler.parseEventData(jsonResponse);

        System.out.println("Parsed " + events.size() + " events from Ticketmaster");

        // Save all events directly to database
        List<Event> savedEvents = new ArrayList<>();
        for (Event event : events) {
            Event saved = eventRepository.save(event);
            savedEvents.add(saved);
        }

        System.out.println("Saved " + savedEvents.size() + " events to database");

        // Convert to DTOs and return
        return savedEvents.stream()
                .map(eventMapper)
                .collect(Collectors.toList());
    }

}