package eventpower.service.implementation;

import java.util.ArrayList;
import java.util.List;

import eventpower.dto.EventDTOs.ClassificationRawDTO;
import eventpower.dto.EventDTOs.DatesRawDTO;
import eventpower.dto.EventDTOs.EmbeddedRawDTO;
import eventpower.dto.EventDTOs.EventRawDTO;
import eventpower.dto.EventDTOs.StartRawDTO;
import eventpower.dto.EventDTOs.VenueRawDTO;
import eventpower.entity.Event;
import eventpower.service.HandleEventData;

import org.springframework.stereotype.Service;


@Service
public class HandleEventDataImpl implements HandleEventData {

    private List<Event> savedEvents = new ArrayList<>();

    public HandleEventDataImpl() {}

    /**
     * Muuntaa EventRawDTO-listan Event-entiteeteiksi.
     */
    @Override
    public List<Event> convert(List<EventRawDTO> rawList) {
        
        // palautettava lista
        List<Event> result = new ArrayList<>();

        for (EventRawDTO raw : rawList) {

            Event event = new Event();

            // Basic info
            event.setName(raw.getName());
            event.setEventUrl(raw.getUrl());
            
            // Time info from dates.start
            DatesRawDTO dates = raw.getDates();
            if (dates != null && dates.getStart() != null) {
                StartRawDTO start = dates.getStart();
                String date = start.getLocalDate() != null ? start.getLocalDate() : "";
                String time = start.getLocalTime() != null ? start.getLocalTime() : "";
                event.setTime((time.isEmpty() ? date : date + " " + time));
            }
            
            // Description from info or pleaseNote
            event.setDescription(raw.getInfo());
            
            // Classifications (segment, genre)
            if (raw.getClassifications() != null && !raw.getClassifications().isEmpty()) {
                ClassificationRawDTO c = raw.getClassifications().get(0);

                if (c.getSegment() != null)
                    event.setSegment(c.getSegment().getName());

                if (c.getGenre() != null)
                    event.setGenre(c.getGenre().getName());
            }
            
            // Venue info (location, city, country)
            EmbeddedRawDTO emb = raw.getEmbedded();
            if (emb != null && emb.getVenues() != null && !emb.getVenues().isEmpty()) {

                VenueRawDTO venue = emb.getVenues().get(0);
                
                // City
                if (venue.getCity() != null)
                    event.setCity(venue.getCity().getName());

                // Country
                if (venue.getCountry() != null)
                    event.setCountry(venue.getCountry().getName());

                // Location (latitude, longitude)
                if (venue.getLocation() != null) {
                    event.setLatitude((float) venue.getLocation().getLatitude());
                    event.setLongitude((float) venue.getLocation().getLongitude());
                }
            }
                
                // External links from attractions
            if (emb != null && emb.getAttractions() != null && !emb.getAttractions().isEmpty()) {
                event.setExternalLinks(
                        emb.getAttractions().get(0).getExternalLinksJson()
                );
            }

            result.add(event);
        }

        return result;
    }

    @Override
    public void saveEvents(List<Event> events) {
        savedEvents = events;
    }

    @Override
    public List<Event> getSaved() {
        return savedEvents;
    }
}