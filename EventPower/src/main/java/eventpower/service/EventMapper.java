package eventpower.service;

import java.util.function.Function;

import eventpower.entity.Event;

public class EventMapper implements Function<Event, EventDTO> {
    @Override
    public EventDTO apply(Event event) {
        return new EventDTO(
            event.getName(),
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
            event.getLongitude());
    }
}
