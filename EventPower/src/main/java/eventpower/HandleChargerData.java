package eventpower;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class HandleChargerData {

    public HandleChargerData() {

    }

    public List<Charger> parseChargerData(String body) {
        List<Charger> chargerList = new ArrayList<>();

        // Tarkista että body ei ole tyhjä
        if (body == null || body.isEmpty()) {
            System.out.println("Tyhjä JSON-data.");
            return chargerList;
        }

        try {
            JSONArray chargers = new JSONArray(body);
            for (int i = 0; i < chargers.length(); i++) {
                JSONObject charger = chargers.getJSONObject(i);

                // Käydään läpi AddressInfo
                JSONObject address = charger.optJSONObject("AddressInfo");
                String title = address.optString("Title", "N/A");
                String addressLine1 = address.optString("AddressLine1", "N/A");
                String town = address.optString("Town", "N/A");
                String postcode = address.optString("Postcode", "N/A");
                float longitude = (float) address.optDouble("Longitude", 0.0);
                float latitude = (float) address.optDouble("Latitude", 0.0);
                float distanceFromEvent = (float) address.optDouble("Distance", 0.0);

                // usageType ja cost
                int usageTypeID = charger.optInt("UsageTypeID", 0);
                String usageCost = charger.optString("UsageCost", "Unknown");

                // luodaan Charger objekti
                Charger c = new Charger(title, addressLine1, town, postcode,
                        latitude, longitude, distanceFromEvent, usageTypeID, usageCost);


                // käydään läpi Connections
                JSONArray connections = charger.optJSONArray("Connections");
                for (int j = 0; j < connections.length(); j++) {
                    JSONObject IterConn = connections.getJSONObject(j);
                    int connectionTypeID = IterConn.optInt("ConnectionTypeID", 0);
                    int levelID = IterConn.optInt("LevelID", 0);
                    int powerKW = IterConn.optInt("PowerKW", 0);
                    c.addConnection(new Connection(connectionTypeID, levelID, powerKW));
                }   
                chargerList.add(c);

                // Debug tulostus
                System.out.println("------");
                System.out.println("Title: " + title);
                System.out.println("Address: " + addressLine1 + ", " + town + " (" + postcode + ")");
                System.out.println("Latitude: " + latitude + ", Longitude: " + longitude);
                System.out.println("Distance: " + distanceFromEvent + " km");
                System.out.println("UsageTypeID: " + usageTypeID + ", UsageCost: " + usageCost);
            }

        } catch (Exception e) {
            System.out.println("Virhe JSONin käsittelyssä: " + e.getMessage());
        }
        return chargerList;
    }

    private static void saveCharger(String data) {
        
    }

}

