package com.eventpower;

import java.util.List;

import com.eventpower.dto.ChargerDTOs.AddressInfo;
import com.eventpower.dto.ChargerDTOs.ChargerRawDTO;
import com.eventpower.dto.ChargerDTOs.ConnectionRawDTO;
import com.eventpower.entity.Charger;
import com.eventpower.service.HandleChargerData;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ChargerDataDebugTest {

    @Autowired
    private HandleChargerData handleChargerData;

    @Test
    void debugPrintChargers() {
        // Rakenna esimerkkidata
        AddressInfo ai = new AddressInfo();
        ai.setTitle("Test Charger");
        ai.setAddress("Test street 1");
        ai.setTown("Testtown");
        ai.setPostcode("12345");
        ai.setLatitude(60.0);
        ai.setLongitude(24.0);
        ai.setDistance(1.2);

        ConnectionRawDTO conn = new ConnectionRawDTO();
        conn.setConnectionTypeID(1);
        conn.setLevelID(2);
        conn.setPowerKW(22.0);
        conn.setQuantity("1");

        ChargerRawDTO raw = new ChargerRawDTO();
        raw.setAddressInfo(ai);
        raw.setUsageTypeID(2);
        raw.setUsageCost("Free");
        raw.setConnections(List.of(conn));

        List<ChargerRawDTO> rawList = List.of(raw);

        // Konvertoi, tallenna ja hae takaisin
        List<Charger> chargers = handleChargerData.convert(rawList);
        System.out.println("Converted chargers:");
        chargers.forEach(System.out::println);

        handleChargerData.saveChargers(chargers);

        List<Charger> saved = handleChargerData.getSaved();
        System.out.println("Saved chargers from DB:");
        saved.forEach(System.out::println);
    }
}
