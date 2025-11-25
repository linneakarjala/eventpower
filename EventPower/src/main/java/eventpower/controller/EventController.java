package eventpower.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import eventpower.dto.EventDTOs.EventRawDTO;
import eventpower.entity.Event;
import eventpower.service.HandleEventData;

@RestController
@RequestMapping("/events")
public class EventController {

    private final HandleEventData eventService;

    public EventController(HandleEventData eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/parse")
    public List<Event> parseEventData(@RequestBody List<EventRawDTO> rawData) {
        List<Event> events = eventService.convert(rawData);
        eventService.saveEvents(events);
        return events;
    }

    @GetMapping("/saved")
    public List<Event> getSavedEvents() {
        return eventService.getSaved();
    }
}

