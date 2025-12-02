package com.eventpower;

import com.eventpower.entity.Event;
import com.eventpower.service.implementation.HandleEventData;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.eventpower.MockEventData.getSuggestedEvents;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EventpowerApplicationTests {

    @Test
    @DisplayName("Parses event")
    void handlesEventData() {
        HandleEventData handleEventData = new HandleEventData();
        List<Event> result = handleEventData.parseEventData(getSuggestedEvents());
        Event firstEvent = result.getFirst();
        assertEquals("Galactic Jazz Odyssey 2077", firstEvent.getName());
    }

}
