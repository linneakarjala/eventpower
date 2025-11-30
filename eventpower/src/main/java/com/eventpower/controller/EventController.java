package com.eventpower.controller;

import com.eventpower.dto.EventDTO;
import com.eventpower.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // Get all events from database
    @GetMapping
    public List<EventDTO> getAllEvents() {
        return eventService.getAllEvents();
    }

    // Get favorite events from database
    @GetMapping("/favorites")
    public List<EventDTO> getFavoriteEvents() {
        return eventService.getFavoriteEvents();
    }

    // Suggest events
    @GetMapping("/suggest")
    public List<EventDTO> suggestEvents() {
        System.out.println("Fetching suggested events");
        List<EventDTO> events = eventService.getSuggestedEvents();
        System.out.println("Found " + events.size() + " events");
        return events;
    }

    // Get event by ID
    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEvent(@PathVariable Long id) {
        Optional<EventDTO> event = eventService.getEventById(id);
        return event.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create new event
    @PostMapping
    public EventDTO createEvent(@RequestBody EventDTO eventDTO) {
        return eventService.saveEvent(eventDTO);
    }

    @PostMapping("/favorite/{id}")
    public ResponseEntity<EventDTO> favoriteEvent(@PathVariable Long id) {
        Optional<EventDTO> event = eventService.favoriteEvent(id);
        return event.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete event
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    // Fetch events for a city
    @GetMapping("/fetch/{city}")
    public List<EventDTO> fetchEventsFromTicketmasterCity(@PathVariable String city) {
        System.out.println("Fetching events for city: " + city);
        List<EventDTO> events = eventService.fetchEventsFromTicketmaster(city);
        System.out.println("Found " + events.size() + " events");
        return events;
    }

    @GetMapping("/fetch/keyword/{keyword}")
    public List<EventDTO> fetchEventsByKeyword(@PathVariable String keyword) {
    System.out.println("Fetching events for keyword: " + keyword);
    List<EventDTO> events = eventService.fetchEventsByKeyword(keyword);
    System.out.println("Found " + events.size() + " events");
    return events;
}
}