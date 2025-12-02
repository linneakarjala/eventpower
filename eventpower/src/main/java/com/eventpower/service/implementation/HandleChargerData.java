package com.eventpower.service.implementation;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import com.eventpower.entity.Charger;
import com.eventpower.entity.Connection;
import com.eventpower.utils.ChargerReferenceData;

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
                charger.setUsageType(ChargerReferenceData.getUsageType(obj.optInt("UsageTypeID", 0)));
                charger.setUsageCost(obj.optString("UsageCost", "Unknown"));


                // debug print out
                /* 
                System.out.println("--------------------------------");
                System.out.println("  Title: " + charger.getTitle());
                System.out.println("  Address: " + charger.getAddress());
                System.out.println("  Town: " + charger.getTown());
                System.out.println("  Postcode: " + charger.getPostcode());
                System.out.println("  Country: " + charger.getCountry());
                System.out.println("  Location: (" + charger.getLongitude() + ", " + charger.getLatitude() + ")");
                System.out.println("  UsageCost: " + charger.getUsageCost());
                System.out.println("  UsageType: " + charger.getUsageType()); */

                // go through Connections array
                JSONArray connections = obj.optJSONArray("Connections");
                if (connections != null) {
                    for (int j = 0; j < connections.length(); j++) {
                        JSONObject conn = connections.getJSONObject(j);
                        // create new Connection object
                        Connection c = new Connection(
                                // Get connection type based on given ID
                                ChargerReferenceData.getConnectionType(conn.optInt("ConnectionTypeID", 0)),
                                // Get level description based on given ID
                                ChargerReferenceData.getLevel(conn.optInt("LevelID", 0)),
                                (float) conn.optDouble("PowerKW", 0.0),
                                conn.optString("Quantity", "null")
                        );

                        //debug print out
                        /* 
                        System.out.println("  -> Connection #" + (j+1));
                        System.out.println("     Type: " + c.getConnectionType());
                        System.out.println("     " + c.getLevel());
                        System.out.println("     Power: " + c.getPowerKW() + " kW");
                        System.out.println("     Quantity: " + c.getQuantity()); */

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


