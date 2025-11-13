package eventpower;

public class Charger {

    // class attributes
    private String title;
    private String address;
    private String town;
    private String city;
    private String country;

    private String usageType;
    private String usageCost;

    private String connectionType;
    private String powerLevel;
    private String powerKW;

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

    public void setCity(String city) {
        this.city = city;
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

    public void setConnectionType(String connectionType) {
        this.connectionType = connectionType;
    }

    public void setPowerLevel(String powerLevel) {
        this.powerLevel = powerLevel;
    }

    public void setPowerKW(String powerKW) {
        this.powerKW = powerKW;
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

    public String getCity() {
        return city;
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

    public String getConnectionType() {
        return connectionType;
    }

    public String getPowerLevel() {
        return powerLevel;
    }

    public String getPowerKW() {
        return powerKW;
    }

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
