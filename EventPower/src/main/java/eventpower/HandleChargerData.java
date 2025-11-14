package eventpower;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class HandleChargerData {

    public HandleChargerData() {

    }

    // tallennetut latauspisteet
    public List<Charger> savedChargers = new ArrayList<>();


    public List<Charger> parseChargerData(String body) {
        // palautettava lista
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
                    charger.setTitle(address.optString("Title", "N/A"));
                    charger.setAddress(address.optString("AddressLine1", "N/A"));
                    charger.setTown(address.optString("Town", "N/A"));
                    charger.setPostcode(address.optString("Postcode", "N/A"));
                    // NEEDS ID CONVERSION
                    charger.setCountry(address.optString("CountryID", "N/A")); 
                    charger.setLocation((float) address.optDouble("Longitude", 0.0), (float) address.optDouble("Latitude", 0.0));
                    charger.setDistanceFromEvent((float) address.optDouble("Distance", 0.0));
                }

                //debug print out
                System.out.println("--------------------------------");
                System.out.println("  Title: " + charger.getTitle());
                System.out.println("  Address: " + charger.getAddress());
                System.out.println("  Town: " + charger.getTown());
                System.out.println("  Postcode: " + charger.getPostcode());
                System.out.println("  CountryID: " + charger.getCountry());
                System.out.println("  Location: (" + charger.getLongitude() + ", " + charger.getLatitude() + ")");
                System.out.println("  UsageCost: " + obj.optString("UsageCost", "Unknown"));

                // usageType ja cost
                // NEEDS ID CONVERSION
                //charger.setUsageType(obj.optInt("UsageTypeID", 0));
                charger.setusageCost(obj.optString("UsageCost", "Unknown"));


                // käydään läpi Connections
                JSONArray connections = obj.optJSONArray("Connections");
                if (connections != null) {
                    for (int j = 0; j < connections.length(); j++) {
                        JSONObject conn = connections.getJSONObject(j);
                        // luodaan Connection objekti
                        Connection c = new Connection(
                            // NEEDS ID CONVERSION
                            conn.optInt("ConnectionTypeID", 0),
                            // NEEDS ID CONVERSION
                            conn.optInt("LevelID", 0),
                            (float) conn.optDouble("PowerKW", 0.0),
                            conn.optString("Quantity", "null")
                            );

                        //debug print out
                        System.out.println("  -> Connection #" + (j+1));
                        System.out.println("     TypeID: " + conn.optInt("ConnectionTypeID", 0));
                        System.out.println("     LevelID: " + conn.optInt("LevelID", 0));
                        System.out.println("     Power: " + (float) conn.optDouble("PowerKW", 0.0) + " kW");
                        System.out.println("     Quantity: " + conn.optString("Quantity", "null"));

                        charger.setConnections(c);
                    }
                }
                chargerList.add(charger); // lisää paluu-listaan
            }
        
    
        } catch (Exception e) {
            System.out.println("Virhe JSONin käsittelyssä: " + e.getMessage());
        }
        return chargerList;
    }

    // Chargerlistan tallennus luokkaan
    public void saveChargers(List<Charger> chargers) {
        savedChargers = chargers;
    }

}

