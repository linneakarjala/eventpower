package com.eventpower.dto.EventDTOs;

public class VenueRawDTO {

    private CityRawDTO city;
    private CountryRawDTO country;
    private LocationRawDTO location;

    public VenueRawDTO() {}

    public CityRawDTO getCity() { return city; }
    public void setCity(CityRawDTO city) { this.city = city; }

    public CountryRawDTO getCountry() { return country; }
    public void setCountry(CountryRawDTO country) { this.country = country; }

    public LocationRawDTO getLocation() { return location; }
    public void setLocation(LocationRawDTO location) { this.location = location; }
}

