package com.eventpower.dto;

import java.util.ArrayList;
import java.util.List;

public class ChargerDTO {
    // class attributes
    private String title;
    private String address;
    private String town;
    private String postcode;
    private String country;

    private String usageType;
    private String usageCost;

    private List<ConnectionDTO> connections = new ArrayList<>();

    private float longitude;
    private float latitude;
    private float distanceFromEvent;

    // default constructor
    public ChargerDTO() {}

    // constructor
    public ChargerDTO(String title,
        String address,
        String town,
        String postcode,
        String country,
        String usageType,
        String usageCost,
        List<ConnectionDTO> connections,
        float longitude,
        float latitude,
        float distanceFromEvent
    ) {
        this.title = title;
        this.address = address;
        this.town = town;
        this.postcode = postcode;
        this.country = country;
        this.usageType = usageType;
        this.usageCost = usageCost;
        this.connections = connections;
        this.longitude = longitude;
        this.latitude = latitude;
        this.distanceFromEvent = distanceFromEvent;
    }
    // getters for attributes
    public String getTitle() {return title;}
    public String getAddress() {return address;}
    public String getTown() {return town;}
    public String getPostcode() {return postcode;}
    public String getCountry() {return country;}
    public String getUsageType() {return usageType;}
    public String getUsageCost() {return usageCost;}
    public List<ConnectionDTO> getConnections() {return connections;}
    public float getLongitude() {return longitude;}
    public float getLatitude() {return latitude;}
    public float getDistanceFromEvent() {return distanceFromEvent;}

}
