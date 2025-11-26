package com.eventpower.dto.EventDTOs;

import java.util.List;

public class EmbeddedRawDTO {

    private List<VenueRawDTO> venues;
    private List<AttractionRawDTO> attractions;

    public EmbeddedRawDTO() {}

    public List<VenueRawDTO> getVenues() { return venues; }
    public void setVenues(List<VenueRawDTO> venues) { this.venues = venues; }

    public List<AttractionRawDTO> getAttractions() { return attractions; }
    public void setAttractions(List<AttractionRawDTO> attractions) { this.attractions = attractions; }
}

