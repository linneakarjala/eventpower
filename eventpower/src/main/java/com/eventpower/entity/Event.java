package com.eventpower.entity;

import jakarta.persistence.*;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

    private String name;
    private Boolean isFavorite = false;
    private String time;
    private String country;
    private String city;
    private String segment;
    private String genre;
    private String priceRange;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String eventURL;

    @Column(columnDefinition = "TEXT")
    private String externalLinks;
    private Float latitude;
    private Float longitude;

    private String image;

    protected Event() {}

    public Event(String name) {
        this.name = name;
    }
    // getters
    public Long getId() {return id;}
    public String getName() {return name;}
    public Boolean getIsFavorite() {return isFavorite;}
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
    public String getImage() {return image;}
    // setters
    public void setName(String name) {this.name = name;}
    public void setFavorite(Boolean isFavorite) {  this.isFavorite = isFavorite;}
    public void setTime(String time) {this.time = time;}
    public void setCity(String city) {this.city = city;}
    public void setCountry(String country) {this.country = country;}
    public void setSegment(String segment) {this.segment = segment;}
    public void setGenre(String genre) {this.genre = genre;}
    public void setPriceRange(String priceRange) {this.priceRange = priceRange;}
    public void setDescription(String description) {this.description = description;}
    public void setEventUrl(String eventURL) {this.eventURL = eventURL;}
    public void setExternalLinks(String externalLinks) {this.externalLinks = externalLinks;}
    public void setLatitude(Float latitude) {this.latitude = latitude;}
    public void setLongitude(Float longitude) {this.longitude = longitude;}
    public void setImage(String image) {this.image = image;}

}
