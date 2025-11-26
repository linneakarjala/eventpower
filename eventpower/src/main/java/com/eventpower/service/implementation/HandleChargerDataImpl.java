package com.eventpower.service.implementation;

import java.util.ArrayList;
import java.util.List;

import com.eventpower.entity.Charger;
import com.eventpower.entity.Connection;
import com.eventpower.utils.IdMap;
import com.eventpower.service.HandleChargerData;
import com.eventpower.dto.ChargerDTOs.AddressInfo;
import com.eventpower.dto.ChargerDTOs.ChargerRawDTO;
import com.eventpower.dto.ChargerDTOs.ConnectionRawDTO;

import org.springframework.stereotype.Service;

@Service
public class HandleChargerDataImpl implements HandleChargerData {

    // Saved charger list
    private List<Charger> savedChargers = new ArrayList<>();


    public List<Charger> convert(List<ChargerRawDTO> rawList) {
        // to be returned list
        List<Charger> result  = new ArrayList<>();


        for (ChargerRawDTO raw : rawList) {

            // create new Charger object
            Charger charger = new Charger();

            // go through AddressInfo
            AddressInfo ai = raw.getAddressInfo();
            if (ai != null) {
                charger.setTitle(ai.getTitle());
                charger.setAddress(ai.getAddress());
                charger.setTown(ai.getTown());
                charger.setPostcode(ai.getPostcode());
                charger.setLocation((float) ai.getLongitude(), (float) ai.getLatitude());
                charger.setDistanceFromEvent((float) ai.getDistance());
            }

            // Set usage type based on given usageType ID
            charger.setUsageType(IdMap.getUsageType(raw.getUsageTypeID()));
            charger.setUsageCost(raw.getUsageCost());

            // connections
            if (raw.getConnections() != null) {
                for (ConnectionRawDTO c : raw.getConnections()) {
                    Connection conn = new Connection(
                        IdMap.getConnectionType(c.getConnectionTypeID()),
                        IdMap.getLevel(c.getLevelID()),
                        c.getPowerKW() != null ? c.getPowerKW().floatValue() : 0f,
                        c.getQuantity()
                    );
                    charger.setConnections(conn);
                }
            }

            result.add(charger);
        }

        return result;
    }

    @Override
    public void saveChargers(List<Charger> chargers) {
        savedChargers = chargers;
    }

    @Override
    public List<Charger> getSaved() {
        return savedChargers;
    }
}



