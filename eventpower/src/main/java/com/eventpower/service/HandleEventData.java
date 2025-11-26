package com.eventpower.service;

import java.util.List;

import com.eventpower.entity.Event;
//import com.eventpower.dto.EventDTOs.EventRawDTO;

public interface HandleEventData {

    /**
     * Muuntaa EventRawDTO-listan Event-entiteeteiksi
     */
    //public List<Event> convert(List<EventRawDTO> rawList);

    /**
     * Tallentaa ladatut Eventit
     */
    public void saveEvents(List<Event> events);

    /**
     * Palauttaa tallennetut Eventit
     */
    public List<Event> getSaved();
}



