package com.eventpower.dto.EventDTOs;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class AttractionRawDTO {

    @JsonProperty("externalLinks")
    private Map<String, Object> externalLinks;

    public AttractionRawDTO() {}

    public Map<String, Object> getExternalLinks() { return externalLinks; }
    public void setExternalLinks(Map<String, Object> externalLinks) { this.externalLinks = externalLinks; }

    // Palautetaan JSON Stringinä helpottamaan käsittelyä
    public String getExternalLinksJson() {
        return externalLinks != null ? externalLinks.toString() : null;
    }
}

