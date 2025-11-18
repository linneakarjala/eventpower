package eventpower.controller;

import java.util.List;
import java.util.ArrayList;

import org.json.JSONObject;
import org.json.JSONArray;

import eventpower.model.Event;

// FEEDBACK: This class mixes data handling logic that should be in backend services/repositories.

public class HandleEventData {

    public HandleEventData(){}


    // FEEDBACK: This is in-memory storage. Should be replaced with persistent storage (e.g., database/repository in backend).
    private List<Event> savedEvents = new ArrayList<>();

    // FEEDBACK: Parsing logic should be moved to a service layer in backend. Controller should only handle HTTP requests.
    public List<Event> parseEventData(String body) {
        // palautettava lista
        List<Event> eventList = new ArrayList<>();

        // Tarkista että body ei ole tyhjä
        if (body == null || body.isEmpty()) {
            System.out.println("Tyhjä JSON-data.");
            return eventList;
        }

        try {
            JSONObject root = new JSONObject(body);
            JSONObject embedded = root.optJSONObject("_embedded");
            
            if (embedded == null) {
                System.out.println("Ei _embedded-kenttää.");
                return eventList;
            }
            
            JSONArray events = embedded.optJSONArray("events");
            if (events == null) {
                System.out.println("Ei events-taulukkoa.");
                return eventList;
            }
            
            for (int i = 0; i < events.length(); i++) {
                JSONObject eventObj = events.getJSONObject(i);
                Event event = new Event();
                
                // Basic info
                event.setName(eventObj.optString("name", "N/A"));
                event.setEventUrl(eventObj.optString("url", "N/A"));
                
                // Time info from dates.start
                JSONObject dates = eventObj.optJSONObject("dates");
                if (dates != null) {
                    JSONObject start = dates.optJSONObject("start");
                    if (start != null) {
                        String localDate = start.optString("localDate", "");
                        String localTime = start.optString("localTime", "");
                        event.setTime(localDate + (localTime.isEmpty() ? "" : " " + localTime));
                    }
                }
                
                // Description from info or pleaseNote
                event.setDescription(eventObj.optString("info", "N/A"));
                
                // Classifications (segment, genre)
                JSONArray classifications = eventObj.optJSONArray("classifications");
                if (classifications != null && classifications.length() > 0) {
                    JSONObject classification = classifications.getJSONObject(0);
                    
                    JSONObject segment = classification.optJSONObject("segment");
                    if (segment != null) {
                        event.setSegment(segment.optString("name", "N/A"));
                    }
                    
                    JSONObject genre = classification.optJSONObject("genre");
                    if (genre != null) {
                        event.setGenre(genre.optString("name", "N/A"));
                    }
                }
                
                // Venue info (location, city, country)
                JSONObject embeddedVenue = eventObj.optJSONObject("_embedded");
                if (embeddedVenue != null) {
                    JSONArray venues = embeddedVenue.optJSONArray("venues");
                    if (venues != null && venues.length() > 0) {
                        JSONObject venue = venues.getJSONObject(0);
                        
                        // City
                        JSONObject city = venue.optJSONObject("city");
                        if (city != null) {
                            event.setCity(city.optString("name", "N/A"));
                        }
                        
                        // Country
                        JSONObject country = venue.optJSONObject("country");
                        if (country != null) {
                            event.setCountry(country.optString("name", "N/A"));
                        }
                        
                        // Location (latitude, longitude)
                        JSONObject location = venue.optJSONObject("location");
                        if (location != null) {
                            event.setLatitude((float) location.optDouble("latitude", 0.0));
                            event.setLongitude((float) location.optDouble("longitude", 0.0));
                        }
                    }
                    
                    // External links from attractions
                    JSONArray attractions = embeddedVenue.optJSONArray("attractions");
                    if (attractions != null && attractions.length() > 0) {
                        JSONObject attraction = attractions.getJSONObject(0);
                        JSONObject externalLinks = attraction.optJSONObject("externalLinks");
                        if (externalLinks != null) {
                            event.setExternalLinks(externalLinks.toString()); 
                        }
                    }
                }
                
                eventList.add(event);
            }
        
    } catch (Exception e) {
        System.out.println("Virhe JSONin käsittelyssä: " + e.getMessage());
        e.printStackTrace();
    }
    
    return eventList;
}

    // FEEDBACK: Saving should be handled by a repository/service, not directly in controller logic.
    public void saveEvent(Event event){
        savedEvents.add(event);
    }

    // FEEDBACK: Removing should be handled by a repository/service, not directly in controller logic.
    public void removeEvent(Event event){
        savedEvents.remove(event);
    }
}