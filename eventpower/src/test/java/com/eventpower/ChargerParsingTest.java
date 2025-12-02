package com.eventpower;

import com.eventpower.entity.Charger;
import com.eventpower.service.implementation.ChargerDataHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.eventpower.MockChargerData.getMockChargerData;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChargerParsingTest {
    ChargerDataHandler ChargerDataHandler = new ChargerDataHandler();
    List<Charger> result = ChargerDataHandler.parseChargerData(getMockChargerData());
    Charger firstCharger = result.getFirst();

    @Test
    @DisplayName("Parse charger Title")
    void TestTitle() {
        assertEquals("Mock Charging Plaza", firstCharger.getTitle());
    }

    @Test
    @DisplayName("Parse charger Address")
    void TestAddress() {
        assertEquals("Testikatu 123", firstCharger.getAddress());
    }

    @Test
    @DisplayName("Parse charger Town")
    void TestTown() {
        assertEquals("Mockville", firstCharger.getTown());
    }

    @Test
    @DisplayName("Parse charger Postcode")
    void TestPostcode() {
        assertEquals("12345", firstCharger.getPostcode());
    } 

    @Test
    @DisplayName("Parse charger UsageType")
    void TestUsageType() {
        assertEquals("Public - Membership Required", firstCharger.getUsageType());
    }

    @Test
    @DisplayName("Parse charger UsageCost")
    void TestUsageCost() {
        assertEquals("DC: 0,50€/kWh, AC 2,00€/h", firstCharger.getUsageCost());
    }

    @Test
    @DisplayName("Parse charger ConnectionType")
    void TestConnectionType() {
        assertEquals("CHAdeMO", firstCharger.getConnections().getFirst().getConnectionType());
    }

    @Test
    @DisplayName("Parse charger Level")
    void TestLevel() {
        assertEquals("Level 3:  High (Over 40kW)", firstCharger.getConnections().getFirst().getLevel());
    }

    @Test
    @DisplayName("Parse charger PowerKW")
    void TestPowerKW() {
        assertEquals(50, firstCharger.getConnections().getFirst().getPowerKW());
    }

    @Test
    @DisplayName("Parse charger Quantity")
    void TestQuantity() {
        assertEquals("2", firstCharger.getConnections().getFirst().getQuantity());
    }

    @Test
    @DisplayName("Parse charger Longitude")
    void TestLongitude() {
        assertEquals(12.65432071685791, firstCharger.getLongitude());
    }

    @Test
    @DisplayName("Parse charger Latitude")
    void TestLatitude() {
        assertEquals(55.12345504760742, firstCharger.getLatitude());
    }

    @Test
    @DisplayName("Parse charger DistanceFromEvent")
    void TestDistanceFromEvent() {
        assertEquals(1.2345000505447388, firstCharger.getDistanceFromEvent());
    }
}
