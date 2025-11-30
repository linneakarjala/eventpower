package com.eventpower.service;

import com.eventpower.dto.EventDTO;
import com.eventpower.entity.Event;
import java.util.function.Function;

public class EventMapper implements Function<Event, EventDTO> {
    @Override
    public EventDTO apply(Event event) {
        return new EventDTO(
            event.getId(),
            event.getName(),
            event.getIsFavorite(),
            event.getTime(),
            event.getCountry(),
            event.getCity(),
            event.getSegment(),
            event.getGenre(),
            event.getPriceRange(),
            event.getDescription(),
            event.getEventURL(),
            event.getExternalLinks(),
            event.getLatitude(),
            event.getLongitude(),
            event.getImage());
    }
}
