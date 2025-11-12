package eventpower;

public class Event {
    private String name;
    private String time;
    private String country;
    private String city;
    private String segment;
    private String genre;
    private String description;
    private String eventURL;
    private String externalLinks;
    private Float latitude;
    private Float longitude;

    public Event() {

    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDescription(String description) {
        this.genre = description;
    }

    public void setEventUrl(String eventURL) {
        this.eventURL = eventURL;
    }

    public void setExternalLinks(String externalLinks) {
        this.externalLinks = externalLinks;
    }

    public void setLatitude(Float latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(Float longitude) {
        this.longitude = longitude;
    }
}
