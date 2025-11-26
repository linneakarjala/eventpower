package com.eventpower.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.eventpower.dto.ChargerDTOs.ChargerRawDTO;
import com.eventpower.entity.Charger;
import com.eventpower.service.HandleChargerData;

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

    @GetMapping("/saved")
    public List<Charger> getSavedChargers() {
        return chargerService.getSaved();
    }
}

