package eventpower.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import eventpower.dto.ChargerDTOs.ChargerRawDTO;
import eventpower.entity.Charger;
import eventpower.service.HandleChargerData;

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
