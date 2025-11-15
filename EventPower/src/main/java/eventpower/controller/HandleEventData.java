package eventpower.controller;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;
import org.json.JSONArray;

import eventpower.model.Event;

import java.lang.reflect.Type;
import java.sql.Connection;


public class HandleEventData {

    public HandleEventData(){}


    private List<Event> savedEvents = new ArrayList<>();

    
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
                event.name = eventObj.optString("name", "N/A");
                event.eventURL = eventObj.optString("url", "N/A");
                
                // Time info from dates.start
                JSONObject dates = eventObj.optJSONObject("dates");
                if (dates != null) {
                    JSONObject start = dates.optJSONObject("start");
                    if (start != null) {
                        String localDate = start.optString("localDate", "");
                        String localTime = start.optString("localTime", "");
                        event.time = localDate + (localTime.isEmpty() ? "" : " " + localTime);
                    }
                }
                
                // Description from info or pleaseNote
                event.description = eventObj.optString("info", 
                                eventObj.optString("pleaseNote", "N/A"));
                
                // Classifications (segment, genre)
                JSONArray classifications = eventObj.optJSONArray("classifications");
                if (classifications != null && classifications.length() > 0) {
                    JSONObject classification = classifications.getJSONObject(0);
                    
                    JSONObject segment = classification.optJSONObject("segment");
                    if (segment != null) {
                        event.segment = segment.optString("name", "N/A");
                    }
                    
                    JSONObject genre = classification.optJSONObject("genre");
                    if (genre != null) {
                        event.genre = genre.optString("name", "N/A");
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
                            event.city = city.optString("name", "N/A");
                        }
                        
                        // Country
                        JSONObject country = venue.optJSONObject("country");
                        if (country != null) {
                            event.country = country.optString("name", "N/A");
                        }
                        
                        // Location (latitude, longitude)
                        JSONObject location = venue.optJSONObject("location");
                        if (location != null) {
                            event.latitude = (float) location.optDouble("latitude", 0.0);
                            event.longitude = (float) location.optDouble("longitude", 0.0);
                        }
                    }
                    
                    // External links from attractions
                    JSONArray attractions = embeddedVenue.optJSONArray("attractions");
                    if (attractions != null && attractions.length() > 0) {
                        JSONObject attraction = attractions.getJSONObject(0);
                        JSONObject externalLinks = attraction.optJSONObject("externalLinks");
                        if (externalLinks != null) {
                            event.externalLinks = externalLinks; // Store the whole object
                            // Or extract specific links:
                            // event.homepage = externalLinks.optJSONArray("homepage")...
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

    public void saveEvent(Object event){
        savedEvents.add(event);
    }

    public void removeEvent(Object event){
        savedEvents.remove(event);
    }
}