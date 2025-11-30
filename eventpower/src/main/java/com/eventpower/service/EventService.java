package com.eventpower.service;

import com.eventpower.dto.EventDTO;
import java.util.List;
import java.util.Optional;

public interface EventService {
    List<EventDTO> getAllEvents();
    List<EventDTO> getFavoriteEvents();
    List<EventDTO> getSuggestedEvents();
    Optional<EventDTO> getEventById(Long id);
    EventDTO saveEvent(EventDTO event);
    Optional<EventDTO> favoriteEvent(Long id);
    void deleteEvent(Long id);

    List<EventDTO> fetchEventsFromTicketmaster(String city);
    List<EventDTO> fetchEventsByKeyword(String keyword);
}