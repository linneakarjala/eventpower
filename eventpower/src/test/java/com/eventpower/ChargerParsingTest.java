package com.eventpower;

import com.eventpower.entity.Charger;
import com.eventpower.service.implementation.HandleChargerData;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static com.eventpower.MockChargerData.getMockChargerData;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChargerParsingTest {
    
    @Test
    @DisplayName("Parse charger Title")
    void TestTitle() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("Mock Charging Plaza", firstCharger.getTitle());
    }

    @Test
    @DisplayName("Parse charger Address")
    void TestAddress() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("Testikatu 123", firstCharger.getAddress());
    }

    @Test
    @DisplayName("Parse charger Town")
    void TestTown() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("Mockville", firstCharger.getTown());
    }

    @Test
    @DisplayName("Parse charger Postcode")
    void TestPostcode() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("12345", firstCharger.getPostcode());
    } 

    @Test
    @DisplayName("Parse charger UsageType")
    void TestUsageType() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("Public - Membership Required", firstCharger.getUsageType());
    }

    @Test
    @DisplayName("Parse charger UsageCost")
    void TestUsageCost() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("DC: 0,50€/kWh, AC 2,00€/h", firstCharger.getUsageCost());
    }

    @Test
    @DisplayName("Parse charger ConnectionType")
    void TestConnectionType() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("CHAdeMO", firstCharger.getConnections().getFirst().getConnectionType());
    }

    @Test
    @DisplayName("Parse charger Level")
    void TestLevel() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("Level 3:  High (Over 40kW)", firstCharger.getConnections().getFirst().getLevel());
    }

    @Test
    @DisplayName("Parse charger PowerKW")
    void TestPowerKW() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals(50, firstCharger.getConnections().getFirst().getPowerKW());
    }

    @Test
    @DisplayName("Parse charger Quantity")
    void TestQuantity() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals("2", firstCharger.getConnections().getFirst().getQuantity());
    }

    @Test
    @DisplayName("Parse charger Longitude")
    void TestLongitude() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals(12.65432071685791, firstCharger.getLongitude());
    }

    @Test
    @DisplayName("Parse charger Latitude")
    void TestLatitude() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals(55.12345504760742, firstCharger.getLatitude());
    }

    @Test
    @DisplayName("Parse charger DistanceFromEvent")
    void TestDistanceFromEvent() {
        HandleChargerData handleChargerData = new HandleChargerData();
        List<Charger> result = handleChargerData.parseChargerData(getMockChargerData());
        Charger firstCharger = result.getFirst();
        assertEquals(1.2345000505447388, firstCharger.getDistanceFromEvent());
    }
}
