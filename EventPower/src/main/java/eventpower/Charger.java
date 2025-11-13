package eventpower;

import java.util.ArrayList;
import java.util.List;

public class Charger {

    // class attributes
    private String title;
    private String address;
    private String town;
    private String postcode;
    private String country;

    private String usageType;
    private String usageCost;

    private List<Connection> connections = new ArrayList<>();

    private float longitude;
    private float latitude;
    private float distanceFromEvent;

    // constructor
    public Charger() {

    }

    // setters for attributes
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setUsageType(String usageType) {
        this.usageType = usageType;
    }

    public void setusageCost(String usageCost) {
        this.usageCost = usageCost;
    }

    public void setConnections(Connection connection) {
        this.connections.add(connection);
    }

    public void setLocation(float longitude, float latitude) {
        this.longitude = longitude;
        this.latitude = latitude;
    }

    public void setDistanceFromEvent(float distance) {
        this.distanceFromEvent = distance;
    }

    // getters for attributes
    public String getTitle() {
        return title;
    }

    public String getAddress() {
        return address;
    }

    public String getTown() {
        return town;
    }

    public String getPostcode() {
        return postcode;
    }

    public String getCountry() {
        return country;
    }

    public String getUsageType() {
        return usageType;
    }

    public String getUsageCost() {
        return usageCost;
    }

    public List<Connection> getConnections() {
        return connections;
    }

    // pitäisiköhän olla yksi location get kummallekin?
    public float getLongitude() {
        return longitude;
    }

    public float getLatitude() {
        return latitude;
    }

    public float getDistanceFromEvent() {
        return distanceFromEvent;
    }
}
