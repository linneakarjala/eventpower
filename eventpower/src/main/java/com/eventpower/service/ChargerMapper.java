package com.eventpower.service;

import com.eventpower.dto.ChargerDTO;
import com.eventpower.entity.Charger;
import java.util.function.Function;

public class ChargerMapper implements Function<Charger, ChargerDTO> {

    private ConnectionMapper connectionMapper = new ConnectionMapper();
   
    public ChargerDTO apply(Charger charger) {
        return new ChargerDTO(
            charger.getTitle(),
            charger.getAddress(),
            charger.getTown(),
            charger.getPostcode(),
            charger.getCountry(),
            charger.getUsageType(),
            charger.getUsageCost(),
            charger.getConnections().stream().map(connectionMapper).toList(),
            charger.getLongitude(),
            charger.getLatitude(),
            charger.getDistanceFromEvent());
    }
}

