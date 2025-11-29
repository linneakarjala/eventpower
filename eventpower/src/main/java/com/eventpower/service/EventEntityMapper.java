package com.eventpower.service;

import com.eventpower.dto.EventDTO;
import com.eventpower.entity.Event;
import java.util.function.Function;

public class EventEntityMapper implements Function<EventDTO, Event> {
    @Override
    public Event apply(EventDTO dto) {
        Event event = new Event(dto.getName());
        event.setTime(dto.getTime());
        event.setCountry(dto.getCountry());
        event.setCity(dto.getCity());
        event.setSegment(dto.getSegment());
        event.setGenre(dto.getGenre());
        event.setPriceRange(dto.getPriceRange());
        event.setDescription(dto.getDescription());
        event.setEventUrl(dto.getEventURL());
        event.setExternalLinks(dto.getExternalLinks());
        event.setLatitude(dto.getLatitude());
        event.setLongitude(dto.getLongitude());
        return event;
    }
}
