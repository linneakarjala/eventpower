package com.example.demo.controller;

import com.example.dto.EventDTO;
import com.example.model.Event;
import com.example.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public List<EventDTO> getAllEvents() {
        return eventService.getAllEvents().stream()
            .map(event -> new EventDTO(/* map fields */))
            .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public EventDTO getEvent(@PathVariable Long id) {
        Event event = eventService.getEventById(id);
        // ...map to DTO...
        return new EventDTO(/* map fields */);
    }

    // ...other endpoints...
}