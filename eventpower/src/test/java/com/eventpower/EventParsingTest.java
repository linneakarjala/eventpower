package com.eventpower;

import com.eventpower.entity.Event;
import com.eventpower.service.implementation.EventDataHandler;
import com.eventpower.service.implementation.HandleEventData;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.eventpower.MockEventData.getSuggestedEvents;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EventParsingTest {
    EventDataHandler handleEventData = new EventDataHandler();
    List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
    Event firstEvent = result.getFirst();

    @Test
    @DisplayName("Parses event name correctly")
    void parsesEventName() {
        assertEquals("Galactic Jazz Odyssey 2077", firstEvent.getName());
    }

    @Test
    @DisplayName("Parses event city correctly")
    void parsesEventCity() {
        assertEquals("Nova Harbor", firstEvent.getCity());
    }

    @Test
    @DisplayName("Parses event time correctly")
    void parsesEventTime() {
        Event firstEvent = result.getFirst();

        assertEquals("2077-07-15 19:30:00", firstEvent.getTime());
    }

    @Test
    @DisplayName("Parses event country correctly")
    void parsesEventCountry() {
        assertEquals("United States", firstEvent.getCountry());
    }

    @Test
    @DisplayName("Parses event segment correctly")
    void parsesEventSegment() {
        assertEquals("Music", firstEvent.getSegment());
    }

    @Test
    @DisplayName("Parses event genre correctly")
    void parsesEventGenre() {
        assertEquals("Jazz", firstEvent.getGenre());
    }

    @Test
    @DisplayName("Parses event price range correctly")
    void parsesEventPriceRange() {
        assertNull(firstEvent.getPriceRange());
    }

    @Test
    @DisplayName("Parses event description correctly")
    void parsesEventDescription() {
        assertEquals("N/A", firstEvent.getDescription());
    }

    @Test
    @DisplayName("Parses event url correctly")
    void parsesEventURL() {
        assertEquals("https://www.ticketmaster.example/event/galactic-jazz-odyssey-2077", firstEvent.getEventURL());
    }

    @Test
    @DisplayName("Parses event external links correctly")
    void parsesEventExternalLinks() {
        assertNull(firstEvent.getExternalLinks());
    }

    @Test
    @DisplayName("Parses event latitude correctly")
    void parsesEventLatitude() {
        assertEquals(40.7661f, firstEvent.getLatitude());
    }

    @Test
    @DisplayName("Parses event longitude correctly")
     void parsesEventLongitude() {
        assertEquals(-73.9876f, firstEvent.getLongitude());
    }

    @Test
    @DisplayName("Parses event image url correctly")
    void parsesEventImageURL() {
        assertEquals("https://example.com/images/galactic_jazz_main.jpg", firstEvent.getImage());
    }
}
