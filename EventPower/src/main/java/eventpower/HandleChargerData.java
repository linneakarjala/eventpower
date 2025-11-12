package eventpower;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class HandleChargerData {

    public HandleChargerData() {

    }

    private List<Charger> chargers = new ArrayList<>();

    public List<Charger> parseChargerData(String body) {
        List<Charger> chargerList = new ArrayList<>();

        // Tarkista että body ei ole tyhjä
        if (body == null || body.isEmpty()) {
            System.out.println("Tyhjä JSON-data.");
            return chargerList;
        }

        try {
            JSONArray jsonArray = new JSONArray(body);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                // luodaan uusi Charger objekti
                Charger charger = new Charger();

                // Käydään läpi AddressInfo
                JSONObject address = obj.optJSONObject("AddressInfo");
                if (address != null) {
                    charger.title = address.optString("Title", "N/A");
                    charger.address = address.optString("AddressLine1", "N/A");
                    charger.town = address.optString("Town", "N/A");
                    charger.postcode = address.optString("Postcode", "N/A");
                    charger.CountryID = address.optString("CountryID", "N/A");
                    charger.latitude = (float) address.optDouble("Latitude", 0.0);
                    charger.longitude = (float) address.optDouble("Longitude", 0.0);
                    charger.distanceFromEvent = (float) address.optDouble("Distance", 0.0);
                }

                // usageType ja cost
                charger.usageTypeID = obj.optInt("UsageTypeID", 0);
                charger.usageCost = obj.optString("UsageCost", "Unknown");


                // käydään läpi Connections
                JSONArray connections = obj.optJSONArray("Connections");
                if (connections != null) {
                    for (int j = 0; j < connections.length(); j++) {
                        JSONObject conn = connections.getJSONObject(j);
                        Connection c = new Connection(
                            conn.optInt("ConnectionTypeID", 0),
                            conn.optInt("LevelID", 0),
                            (float) conn.optDouble("PowerKW", 0.0)
                        );
                        charger.connections.add(c);
                    }
                }
                chargerList.add(charger); // lisää paluu-listaan
            }
        
    
        } catch (Exception e) {
            System.out.println("Virhe JSONin käsittelyssä: " + e.getMessage());
        }
        return chargerList;
    }

    // tallennus
    private void saveCharger(Charger data) {
        this.chargers.add(data);
    }

}

