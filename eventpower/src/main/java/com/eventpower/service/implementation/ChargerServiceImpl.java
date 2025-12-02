package com.eventpower.service.implementation;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.dto.EventDTO;
import com.eventpower.entity.Charger;
import com.eventpower.repository.ChargerRepository;
import com.eventpower.service.ChargerService;
import com.eventpower.service.EventService;
import com.eventpower.utils.ApiClient;
import com.eventpower.utils.ChargerMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChargerServiceImpl implements ChargerService {

    private final ChargerRepository chargerRepository;
    private final EventService eventService;
    private final ApiClient apiClient;
    private final ChargerDataHandler chargerDataHandler;
    private final ChargerMapper chargerMapper;

    @Value("${openchargemap.api.key:}")
    private String apiKey;

    @Autowired
    public ChargerServiceImpl(ChargerRepository chargerRepository, EventService eventService, ApiClient apiClient) {
        this.chargerRepository = chargerRepository;
        this.eventService = eventService;
        this.apiClient = apiClient;
        this.chargerDataHandler = new ChargerDataHandler();
        this.chargerMapper = new ChargerMapper();
    }

    @Override
    public List<ChargerDTO> getAllChargers() {
        List<Charger> chargers = (List<Charger>) chargerRepository.findAll();
        return chargers.stream()
                .map(chargerMapper)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ChargerDTO> getChargerById(Long id) {
        return chargerRepository.findById(id)
                .map(chargerMapper);
    }

    @Override
    public void deleteCharger(Long id) {
        chargerRepository.deleteById(id);
    }

    @Override
    public List<ChargerDTO> fetchChargersFromOpenChargeMap(Long eventId) {

        Optional<EventDTO> eventOpt = eventService.getEventById(eventId);

        if (eventOpt.isEmpty()) {
            throw new RuntimeException("Event not found with id: " + eventId);
        }

        EventDTO event = eventOpt.get();

        String url = "https://api.openchargemap.io/v3/poi/?output=json" +
                "&countrycode=FI" +
                "&maxresults=10" +
                "&key=" + apiKey +
                "&latitude=" + event.getLatitude() +
                "&longitude=" + event.getLongitude() +
                "&distanceunit=km" +
                "&distance=0.5" +
                "&levelid=" +
                "&compact=false";


        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse chargers
        List<Charger> chargers = chargerDataHandler.parseChargerData(jsonResponse);

        System.out.println("Parsed " + chargers.size() + " chargers from OpenChargeMap");

        // Save all chargers directly to database
        List<Charger> savedChargers = new ArrayList<>();
        for (Charger charger : chargers) {
            Charger saved = chargerRepository.save(charger);
            savedChargers.add(saved);
        }

        System.out.println("Saved " + savedChargers.size() + " chargers to database");

        // Convert to DTOs and return
        ChargerMapper chargerMapper = new ChargerMapper();
        return savedChargers.stream()
                .map(chargerMapper)
                .collect(Collectors.toList());
    }

    @Override
    public List<ChargerDTO> fetchChargersByDistance(Long eventId, Float distance) {

        Optional<EventDTO> eventOpt = eventService.getEventById(eventId);

        if (eventOpt.isEmpty()) {
            throw new RuntimeException("Event not found with id: " + eventId);
        }

        EventDTO event = eventOpt.get();

        String url = "https://api.openchargemap.io/v3/poi/?output=json" +
                "&countrycode=FI" +
                "&maxresults=100" +
                "&key=" + apiKey +
                "&latitude=" + event.getLatitude() +
                "&longitude=" + event.getLongitude() +
                "&distanceunit=km" +
                "&distance=" + distance +
                "&levelid=" +
                "&compact=false";


        String jsonResponse = apiClient.fetchData(url);

        System.out.println("API Response received");

        // Parse chargers
        List<Charger> chargers = chargerDataHandler.parseChargerData(jsonResponse);

        System.out.println("Parsed " + chargers.size() + " chargers from OpenChargeMap");

        // Save all chargers directly to database
        List<Charger> savedChargers = new ArrayList<>();
        for (Charger charger : chargers) {
            Charger saved = chargerRepository.save(charger);
            savedChargers.add(saved);
        }

        System.out.println("Saved " + savedChargers.size() + " chargers to database");

        // Convert to DTOs and return
        ChargerMapper chargerMapper = new ChargerMapper();
        return savedChargers.stream()
                .map(chargerMapper)
                .collect(Collectors.toList());
    }

}