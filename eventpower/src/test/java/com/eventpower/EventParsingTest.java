package com.eventpower;

import com.eventpower.entity.Event;
import com.eventpower.service.implementation.HandleEventData;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.eventpower.MockEventData.getSuggestedEvents;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class EventParsingTest {

    @Test
    @DisplayName("Parses event name correctly")
    void parsesEventName() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("Galactic Jazz Odyssey 2077", firstEvent.getName());
    }

    @Test
    @DisplayName("Parses event city correctly")
    void parsesEventCity() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("Nova Harbor", firstEvent.getCity());
    }

    @Test
    @DisplayName("Parses event time correctly")
    void parsesEventTime() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("2077-07-15 19:30:00", firstEvent.getTime());
    }

    @Test
    @DisplayName("Parses event country correctly")
    void parsesEventCountry() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("United States", firstEvent.getCountry());
    }

    @Test
    @DisplayName("Parses event segment correctly")
    void parsesEventSegment() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("Music", firstEvent.getSegment());
    }

    @Test
    @DisplayName("Parses event genre correctly")
    void parsesEventGenre() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("Jazz", firstEvent.getGenre());
    }

    @Test
    @DisplayName("Parses event price range correctly")
    void parsesEventPriceRange() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertNull(firstEvent.getPriceRange());
    }

    @Test
    @DisplayName("Parses event description correctly")
    void parsesEventDescription() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("N/A", firstEvent.getDescription());
    }

    @Test
    @DisplayName("Parses event url correctly")
    void parsesEventURL() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("https://www.ticketmaster.example/event/galactic-jazz-odyssey-2077", firstEvent.getEventURL());
    }

    @Test
    @DisplayName("Parses event external links correctly")
    void parsesEventExternalLinks() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertNull(firstEvent.getExternalLinks());
    }

    @Test
    @DisplayName("Parses event latitude correctly")
    void parsesEventLatitude() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals(40.7661f, firstEvent.getLatitude());
    }

    @Test
    @DisplayName("Parses event longitude correctly")
     void parsesEventLongitude() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals(-73.9876f, firstEvent.getLongitude());
    }

    @Test
    @DisplayName("Parses event image url correctly")
    void parsesEventImageURL() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();

        assertEquals("https://example.com/images/galactic_jazz_main.jpg", firstEvent.getImage());
    }
}
