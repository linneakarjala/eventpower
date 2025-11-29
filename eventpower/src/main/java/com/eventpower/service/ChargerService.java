package com.eventpower.service;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.entity.Event;

import java.util.List;
import java.util.Optional;

public interface ChargerService {
    List<ChargerDTO> getAllChargers();
    Optional<ChargerDTO> getChargerById(Long id);
    ChargerDTO saveCharger(ChargerDTO event);
    void deleteCharger(Long id);

    List<ChargerDTO> fetchChargersFromOpenChargeMap(Long eventId);
    List<ChargerDTO> fetchChargersByDistance(Long eventId, Float distance);
}