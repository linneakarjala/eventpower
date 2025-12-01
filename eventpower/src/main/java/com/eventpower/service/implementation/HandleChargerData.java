package com.eventpower.service.implementation;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import com.eventpower.entity.Charger;
import com.eventpower.entity.Connection;
import com.eventpower.utils.IdMap;

public class HandleChargerData {

    // Saved charger list
    public List<Charger> savedChargers = new ArrayList<>();


    public List<Charger> parseChargerData(String body) {
        // to be returned list
        List<Charger> chargerList = new ArrayList<>();

        // check for empty data
        if (body == null || body.isEmpty()) {
            System.out.println("Tyhjä JSON-data.");
            return chargerList;
        }

        try {
            JSONArray jsonArray = new JSONArray(body);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                // create new Charger object
                Charger charger = new Charger();

                // go through AddressInfo
                JSONObject address = obj.optJSONObject("AddressInfo");
                if (address != null) {
                    charger.setTitle(address.optString("Title", "N/A"));
                    charger.setAddress(address.optString("AddressLine1", "N/A"));
                    charger.setTown(address.optString("Town", "N/A"));
                    charger.setPostcode(address.optString("Postcode", "N/A"));
                    charger.setLocation((float) address.optDouble("Longitude", 0.0), (float) address.optDouble("Latitude", 0.0));
                    charger.setDistanceFromEvent((float) address.optDouble("Distance", 0.0));
                }

                // Set usage type based on given usageType ID
                charger.setUsageType(IdMap.getUsageType(obj.optInt("UsageTypeID", 0)));
                charger.setUsageCost(obj.optString("UsageCost", "Unknown"));

                // go through Connections array
                JSONArray connections = obj.optJSONArray("Connections");
                if (connections != null) {
                    for (int j = 0; j < connections.length(); j++) {
                        JSONObject conn = connections.getJSONObject(j);
                        // create new Connection object
                        Connection c = new Connection(
                                // Get connection type based on given ID
                                IdMap.getConnectionType(conn.optInt("ConnectionTypeID", 0)),
                                // Get level description based on given ID
                                IdMap.getLevel(conn.optInt("LevelID", 0)),
                                (float) conn.optDouble("PowerKW", 0.0),
                                conn.optString("Quantity", "null")
                        );
                        charger.addConnection(c);
                    }
                }
                chargerList.add(charger); // add charger to list
            }


        } catch (Exception e) {
            System.out.println("Virhe JSONin käsittelyssä: " + e.getMessage());
        }
        return chargerList;
    }

    // save chargers to the class variable
    public void saveChargers(List<Charger> chargers) {
        savedChargers = chargers;
    }

}


