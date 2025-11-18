package com.example.demo.service;
    
import com.example.model.Event;
import com.example.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

public interface EventService {

    List<Event> getAllEvents();
    Optional<Event> getEventById(Long id);
    Event saveEvent(Event event);
    void deleteEvent(Long id);
    // Add more business logic as needed

}