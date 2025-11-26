package eventpower.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import eventpower.dto.ChargerRawDTO;
import eventpower.entity.Charger;
import eventpower.service.ChargerMapper;
import eventpower.service.EventMapper;
import eventpower.service.HandleChargerData;
import jdk.jfr.Event;

@RestController
@RequestMapping("/chargers")
public class ChargerController {

    private final HandleChargerData chargerService;

    public ChargerController(HandleChargerData chargerService) {
        this.chargerService = chargerService;
    }

    @PostMapping("/parse")
    public List<Charger> parseChargerData(@RequestBody List<ChargerRawDTO> rawData) {
        List<Charger> chargers = chargerService.convert(rawData);
        chargerService.saveChargers(chargers);
        return chargers;
    }

    @GetMapping("/favourites")
    public List<EventDTO> getFavouriteEvents() {
        List<Event> favouriteEvents = repo_get_favourites; // emt miten toteutetaan
        return favouriteEvents.stream().map(EventMapper);
    }

    public List<EventDTO> getSearchEvents() {
        List<Event> searchEvents = repo_get_searchresults; // emt miten toteutetaan
        return searchEvents.stream().map(EventMapper);
    }

    public List<ChargerDTO> getChargers() {
        List<Charger> chargers = repo_get_chargers; // emt miten toteutetaan
        return chargers.stream().map(ChargerMapper);
    }
}
