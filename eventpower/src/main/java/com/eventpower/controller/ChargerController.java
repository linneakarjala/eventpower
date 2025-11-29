package com.eventpower.controller;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.service.ChargerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/chargers")
public class ChargerController {

    private final ChargerService chargerService;

    @Autowired
    public ChargerController(ChargerService chargerService) {
        this.chargerService = chargerService;
    }

    // Get all chargers from database
    @GetMapping
    public List<ChargerDTO> getAllChargers() {
        return chargerService.getAllChargers();
    }

    // Get charger by ID
    @GetMapping("/{id}")
    public ResponseEntity<ChargerDTO> getCharger(@PathVariable Long id) {
        Optional<ChargerDTO> charger = chargerService.getChargerById(id);
        return charger.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create new charger
    @PostMapping
    public ChargerDTO createCharger(@RequestBody ChargerDTO chargerDTO) {
        return chargerService.saveCharger(chargerDTO);
    }

    // Delete charger
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCharger(@PathVariable Long id) {
        chargerService.deleteCharger(id);
        return ResponseEntity.noContent().build();
    }

    // Fetch chargers for an event
    @GetMapping("/fetch/{eventId}")
    public List<ChargerDTO> fetchChargersFromOpenChargeMap(@PathVariable Long eventId) {
        System.out.println("Fetching chargers for event: " + eventId);
        List<ChargerDTO> chargers = chargerService.fetchChargersFromOpenChargeMap(eventId);
        System.out.println("Found " + chargers.size() + " chargers");
        return chargers;
    }

    // Fetch chargers for an event by distance
    @GetMapping("/fetch/{eventId}/distance/{distance}")
    public List<ChargerDTO> fetchChargersByDistance(@PathVariable Long eventId, @PathVariable Float distance) {
        System.out.println("Fetching chargers for event: " + eventId);
        List<ChargerDTO> chargers = chargerService.fetchChargersByDistance(eventId, distance);
        System.out.println("Found " + chargers.size() + " chargers in distance " + distance);
        return chargers;
    }
}