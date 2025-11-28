package com.eventpower.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class EventDTO {
    private Long id;

    // attributes
    private String name;
    private String time;
    private String country;
    private String city;
    private String segment;
    private String genre;
    private String priceRange;
    private String description;
    private String eventURL;
    private String externalLinks;
    private Float latitude;
    private Float longitude;

    // default constructor
    public EventDTO() {}

    // constructor
    public EventDTO(String name,
        String time,
        String country,
        String city,
        String segment,
        String genre,
        String priceRange,
        String description,
        String eventURL,
        String externalLinks,
        float latitude,
        float longitude
    ) {
        this.name = name;
        this.time = time;
        this.country = country;
        this.city = city;
        this.segment = segment;
        this.genre = genre;
        this.priceRange = priceRange;
        this.description = description;
        this.eventURL = eventURL;
        this.externalLinks = externalLinks;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public EventDTO(Long id, String name, String time, String country, String city, String segment, String genre, String priceRange, String description, String eventURL, String externalLinks, Float latitude, Float longitude) {
        this.id = id;
        this.name = name;
        this.time = time;
        this.country = country;
        this.city = city;
        this.segment = segment;
        this.genre = genre;
        this.priceRange = priceRange;
        this.description = description;
        this.eventURL = eventURL;
        this.externalLinks = externalLinks;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // getters
    public Long getId() {return id;}
    public String getName() {return name;}
    public String getTime() {return time;}
    public String getCountry() {return country;}
    public String getCity() {return city;}
    public String getSegment() {return segment;}
    public String getGenre() {return genre;}
    public String getPriceRange() {return priceRange;}
    public String getDescription() {return description;}
    public String getEventURL() {return eventURL;}
    public String getExternalLinks() {return externalLinks;}
    public Float getLatitude() {return latitude;}
    public Float getLongitude() {return longitude;}

}
