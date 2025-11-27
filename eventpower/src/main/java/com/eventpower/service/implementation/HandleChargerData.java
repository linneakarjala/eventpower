package com.eventpower.service.implementation;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONObject;

import com.eventpower.entity.Charger;
import com.eventpower.entity.Connection;

public class HandleChargerData {

    private HashMap<Integer, String> usageTypeMap = new HashMap<>();
    private HashMap<Integer, String> countryMap = new HashMap<>();
    private HashMap<Integer, String> connectionTypeMap = new HashMap<>();
    private HashMap<Integer, String> levelMap = new HashMap<>();

    public HandleChargerData() {

        // fill all maps with required reference data
        fillUsageTypeMap();
        fillCountryMap();
        fillConnectionTypeMap();
        fillLevelMap();
    }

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
                    // Set country based on given country ID
                    charger.setCountry(countryMap.get(Integer.parseInt(address.optString("CountryID", "0"))));

                    charger.setLocation((float) address.optDouble("Longitude", 0.0), (float) address.optDouble("Latitude", 0.0));
                    charger.setDistanceFromEvent((float) address.optDouble("Distance", 0.0));
                }

                // Set usage type based on given usageType ID
                charger.setUsageType(usageTypeMap.get(Integer.parseInt(obj.optString("UsageTypeID", "0"))));
                charger.setUsageCost(obj.optString("UsageCost", "Unknown"));



                // debug print out
                System.out.println("--------------------------------");
                System.out.println("  Title: " + charger.getTitle());
                System.out.println("  Address: " + charger.getAddress());
                System.out.println("  Town: " + charger.getTown());
                System.out.println("  Postcode: " + charger.getPostcode());
                System.out.println("  Country: " + charger.getCountry());
                System.out.println("  Location: (" + charger.getLongitude() + ", " + charger.getLatitude() + ")");
                System.out.println("  UsageCost: " + charger.getUsageCost());
                System.out.println("  UsageType: " + charger.getUsageType());

                // go through Connections array
                JSONArray connections = obj.optJSONArray("Connections");
                if (connections != null) {
                    for (int j = 0; j < connections.length(); j++) {
                        JSONObject conn = connections.getJSONObject(j);
                        // create new Connection object
                        Connection c = new Connection(
                                // Get connection type based on given ID
                                connectionTypeMap.get(conn.optInt("ConnectionTypeID", 0)),
                                // Get level description based on given ID
                                levelMap.get(conn.optInt("LevelID", 0)),
                                (float) conn.optDouble("PowerKW", 0.0),
                                conn.optString("Quantity", "null")
                        );

                        //debug print out
                        System.out.println("  -> Connection #" + (j+1));
                        System.out.println("     Type: " + c.getConnectionType());
                        System.out.println("     " + c.getLevel());
                        System.out.println("     Power: " + c.getPowerKW() + " kW");
                        System.out.println("     Quantity: " + c.getQuantity());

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

    private void fillUsageTypeMap() {
        usageTypeMap.put(0, "Unknown");
        usageTypeMap.put(6, "Private - For Staff, Visitors or Customers");
        usageTypeMap.put(2, "Private - Restricted Access");
        usageTypeMap.put(3, "Privately Owned - Notice Required");
        usageTypeMap.put(1, "Public");
        usageTypeMap.put(4, "Public - Membership Required");
        usageTypeMap.put(7, "Public - Notice Required");
        usageTypeMap.put(5, "Public - Pay At Location");
    }

    private void fillCountryMap() {
        countryMap.put(0, "Unknown");
        countryMap.put(1, "United Kingdom");
        countryMap.put(2, "United States");
        countryMap.put(3, "Ireland");
        countryMap.put(4, "Hong Kong");
        countryMap.put(5, "Afghanistan");
        countryMap.put(6, "Aland Islands");
        countryMap.put(7, "Albania");
        countryMap.put(8, "Algeria");
        countryMap.put(9, "American Samoa");
        countryMap.put(10, "Andorra");
        countryMap.put(11, "Angola");
        countryMap.put(12, "Anguilla");
        countryMap.put(13, "Antarctica");
        countryMap.put(14, "Antigua And Barbuda");
        countryMap.put(15, "Argentina");
        countryMap.put(16, "Armenia");
        countryMap.put(17, "Aruba");
        countryMap.put(18, "Australia");
        countryMap.put(19, "Austria");
        countryMap.put(20, "Azerbaijan");
        countryMap.put(21, "Bahamas");
        countryMap.put(22, "Bahrain");
        countryMap.put(23, "Bangladesh");
        countryMap.put(24, "Barbados");
        countryMap.put(25, "Belarus");
        countryMap.put(26, "Belgium");
        countryMap.put(27, "Belize");
        countryMap.put(28, "Benin");
        countryMap.put(29, "Bermuda");
        countryMap.put(30, "Bhutan");
        countryMap.put(31, "Bolivia, Plurinational State Of");
        countryMap.put(32, "Bonaire, Saint Eustatius And Saba");
        countryMap.put(33, "Bosnia And Herzegovina");
        countryMap.put(34, "Botswana");
        countryMap.put(35, "Bouvet Island");
        countryMap.put(36, "Brazil");
        countryMap.put(37, "British Indian Ocean Territory");
        countryMap.put(38, "Brunei Darussalam");
        countryMap.put(39, "Bulgaria");
        countryMap.put(40, "Burkina Faso");
        countryMap.put(41, "Burundi");
        countryMap.put(42, "Cambodia");
        countryMap.put(43, "Cameroon");
        countryMap.put(44, "Canada");
        countryMap.put(45, "Cape Verde");
        countryMap.put(46, "Cayman Islands");
        countryMap.put(47, "Central African Republic");
        countryMap.put(48, "Chad");
        countryMap.put(49, "Chile");
        countryMap.put(50, "China");
        countryMap.put(51, "Christmas Island");
        countryMap.put(52, "Cocos (Keeling) Islands");
        countryMap.put(53, "Colombia");
        countryMap.put(54, "Comoros");
        countryMap.put(55, "Congo");
        countryMap.put(56, "Congo, Democratic Republic Of The");
        countryMap.put(57, "Cook Islands");
        countryMap.put(58, "Costa Rica");
        countryMap.put(59, "Cote D'Ivoire");
        countryMap.put(60, "Croatia");
        countryMap.put(61, "Cuba");
        countryMap.put(62, "Curacao");
        countryMap.put(63, "Cyprus");
        countryMap.put(64, "Czech Republic");
        countryMap.put(65, "Denmark");
        countryMap.put(66, "Djibouti");
        countryMap.put(67, "Dominica");
        countryMap.put(68, "Dominican Republic");
        countryMap.put(69, "Ecuador");
        countryMap.put(70, "Egypt");
        countryMap.put(71, "El Salvador");
        countryMap.put(72, "Equatorial Guinea");
        countryMap.put(73, "Eritrea");
        countryMap.put(74, "Estonia");
        countryMap.put(75, "Ethiopia");
        countryMap.put(76, "Falkland Islands (Malvinas)");
        countryMap.put(77, "Faroe Islands");
        countryMap.put(78, "Fiji");
        countryMap.put(79, "Finland");
        countryMap.put(80, "France");
        countryMap.put(81, "French Guiana");
        countryMap.put(82, "French Polynesia");
        countryMap.put(83, "French Southern Territories");
        countryMap.put(84, "Gabon");
        countryMap.put(85, "Gambia");
        countryMap.put(86, "Georgia");
        countryMap.put(87, "Germany");
        countryMap.put(88, "Ghana");
        countryMap.put(89, "Gibraltar");
        countryMap.put(90, "Greece");
        countryMap.put(91, "Greenland");
        countryMap.put(92, "Grenada");
        countryMap.put(93, "Guadeloupe");
        countryMap.put(94, "Guam");
        countryMap.put(95, "Guatemala");
        countryMap.put(96, "Guernsey");
        countryMap.put(97, "Guinea");
        countryMap.put(98, "Guinea-Bissau");
        countryMap.put(99, "Guyana");
        countryMap.put(100, "Haiti");
        countryMap.put(101, "Heard Island And Mcdonald Islands");
        countryMap.put(102, "Holy See (Vatican City State)");
        countryMap.put(103, "Honduras");
        countryMap.put(104, "Hungary");
        countryMap.put(105, "Iceland");
        countryMap.put(106, "India");
        countryMap.put(107, "Indonesia");
        countryMap.put(108, "Iran, Islamic Republic Of");
        countryMap.put(109, "Iraq");
        countryMap.put(110, "Isle Of Man");
        countryMap.put(111, "Israel");
        countryMap.put(112, "Italy");
        countryMap.put(113, "Jamaica");
        countryMap.put(114, "Japan");
        countryMap.put(115, "Jersey");
        countryMap.put(116, "Jordan");
        countryMap.put(117, "Kazakhstan");
        countryMap.put(118, "Kenya");
        countryMap.put(119, "Kiribati");
        countryMap.put(120, "Korea, Democratic People's Rep.");
        countryMap.put(121, "Korea, Republic Of");
        countryMap.put(122, "Kuwait");
        countryMap.put(123, "Kyrgyzstan");
        countryMap.put(124, "Lao People's Democratic Republic");
        countryMap.put(125, "Latvia");
        countryMap.put(126, "Lebanon");
        countryMap.put(127, "Lesotho");
        countryMap.put(128, "Liberia");
        countryMap.put(129, "Libyan Arab Jamahiriya");
        countryMap.put(130, "Liechtenstein");
        countryMap.put(131, "Lithuania");
        countryMap.put(132, "Luxembourg");
        countryMap.put(133, "Macao");
        countryMap.put(134, "Macedonia");
        countryMap.put(135, "Madagascar");
        countryMap.put(136, "Malawi");
        countryMap.put(137, "Malaysia");
        countryMap.put(138, "Maldives");
        countryMap.put(139, "Mali");
        countryMap.put(140, "Malta");
        countryMap.put(141, "Marshall Islands");
        countryMap.put(142, "Martinique");
        countryMap.put(143, "Mauritania");
        countryMap.put(144, "Mauritius");
        countryMap.put(145, "Mayotte");
        countryMap.put(146, "Mexico");
        countryMap.put(147, "Micronesia, Federated States Of");
        countryMap.put(148, "Moldova, Republic Of");
        countryMap.put(149, "Monaco");
        countryMap.put(150, "Mongolia");
        countryMap.put(151, "Montenegro");
        countryMap.put(152, "Montserrat");
        countryMap.put(153, "Morocco");
        countryMap.put(154, "Mozambique");
        countryMap.put(155, "Myanmar");
        countryMap.put(156, "Namibia");
        countryMap.put(157, "Nauru");
        countryMap.put(158, "Nepal");
        countryMap.put(159, "Netherlands");
        countryMap.put(160, "New Caledonia");
        countryMap.put(161, "New Zealand");
        countryMap.put(162, "Nicaragua");
        countryMap.put(163, "Niger");
        countryMap.put(164, "Nigeria");
        countryMap.put(165, "Niue");
        countryMap.put(166, "Norfolk Island");
        countryMap.put(167, "Northern Mariana Islands");
        countryMap.put(168, "Norway");
        countryMap.put(169, "Oman");
        countryMap.put(170, "Pakistan");
        countryMap.put(171, "Palau");
        countryMap.put(172, "Palestinian Territory, Occupied");
        countryMap.put(173, "Panama");
        countryMap.put(174, "Papua New Guinea");
        countryMap.put(175, "Paraguay");
        countryMap.put(176, "Peru");
        countryMap.put(177, "Philippines");
        countryMap.put(178, "Pitcairn");
        countryMap.put(179, "Poland");
        countryMap.put(180, "Portugal");
        countryMap.put(181, "Puerto Rico");
        countryMap.put(182, "Qatar");
        countryMap.put(183, "Reunion");
        countryMap.put(184, "Romania");
        countryMap.put(185, "Russian Federation");
        countryMap.put(186, "Rwanda");
        countryMap.put(187, "Saint Barthelemy");
        countryMap.put(188, "Saint Helena");
        countryMap.put(189, "Saint Kitts And Nevis");
        countryMap.put(190, "Saint Lucia");
        countryMap.put(191, "Saint Martin (French Part)");
        countryMap.put(192, "Saint Pierre And Miquelon");
        countryMap.put(193, "Saint Vincent And The Grenadines");
        countryMap.put(194, "Samoa");
        countryMap.put(195, "San Marino");
        countryMap.put(196, "Sao Tome And Principe");
        countryMap.put(197, "Saudi Arabia");
        countryMap.put(198, "Senegal");
        countryMap.put(199, "Serbia");
        countryMap.put(200, "Seychelles");
        countryMap.put(201, "Sierra Leone");
        countryMap.put(202, "Singapore");
        countryMap.put(203, "Sint Maarten (Dutch Part)");
        countryMap.put(204, "Slovakia");
        countryMap.put(205, "Slovenia");
        countryMap.put(206, "Solomon Islands");
        countryMap.put(207, "Somalia");
        countryMap.put(208, "South Africa");
        countryMap.put(209, "South Georgia");
        countryMap.put(210, "Spain");
        countryMap.put(211, "Sri Lanka");
        countryMap.put(212, "Sudan");
        countryMap.put(213, "Suriname");
        countryMap.put(214, "Svalbard And Jan Mayen");
        countryMap.put(215, "Swaziland");
        countryMap.put(216, "Sweden");
        countryMap.put(217, "Switzerland");
        countryMap.put(218, "Syrian Arab Republic");
        countryMap.put(219, "Taiwan, Province Of China");
        countryMap.put(220, "Tajikistan");
        countryMap.put(221, "Tanzania, United Republic Of");
        countryMap.put(222, "Thailand");
        countryMap.put(223, "Timor-Leste");
        countryMap.put(224, "Togo");
        countryMap.put(225, "Tokelau");
        countryMap.put(226, "Tonga");
        countryMap.put(227, "Trinidad And Tobago");
        countryMap.put(228, "Tunisia");
        countryMap.put(229, "Turkey");
        countryMap.put(230, "Turkmenistan");
        countryMap.put(231, "Turks And Caicos Islands");
        countryMap.put(232, "Tuvalu");
        countryMap.put(233, "Uganda");
        countryMap.put(234, "Ukraine");
        countryMap.put(235, "United Arab Emirates");
        countryMap.put(236, "United States Minor Outlying Islands");
        countryMap.put(237, "Uruguay");
        countryMap.put(238, "Uzbekistan");
        countryMap.put(239, "Vanuatu");
    }

    private void fillConnectionTypeMap() {
        connectionTypeMap.put(7, "Avcon Connector");
        connectionTypeMap.put(4, "Blue Commando (2P+E)");
        connectionTypeMap.put(3, "BS1363 3 Pin 13 Amp");
        connectionTypeMap.put(32, "CCS (Type 1)");
        connectionTypeMap.put(33, "CCS (Type 2)");
        connectionTypeMap.put(16, "CEE 3 Pin");
        connectionTypeMap.put(17, "CEE 5 Pin");
        connectionTypeMap.put(28, "CEE 7/4 - Schuko - Type F");
        connectionTypeMap.put(23, "CEE 7/5");
        connectionTypeMap.put(18, "CEE+ 7 Pin");
        connectionTypeMap.put(2, "CHAdeMO");
        connectionTypeMap.put(1044, "ChaoJi / CHAdeMO 3.x");
        connectionTypeMap.put(13, "Europlug 2-Pin (CEE 7/16)");
        connectionTypeMap.put(1038, "GB-T AC - GB/T 20234.2 (Socket)");
        connectionTypeMap.put(1039, "GB-T AC - GB/T 20234.2 (Tethered Cable)");
        connectionTypeMap.put(1040, "GB-T DC - GB/T 20234.3");
        connectionTypeMap.put(34, "IEC 60309 3-pin");
        connectionTypeMap.put(35, "IEC 60309 5-pin");
        connectionTypeMap.put(5, "LP Inductive");
        connectionTypeMap.put(27, "NACS / Tesla Supercharger");
        connectionTypeMap.put(10, "NEMA 14-30");
        connectionTypeMap.put(11, "NEMA 14-50");
        connectionTypeMap.put(22, "NEMA 5-15R");
        connectionTypeMap.put(9, "NEMA 5-20R");
        connectionTypeMap.put(15, "NEMA 6-15");
        connectionTypeMap.put(14, "NEMA 6-20");
        connectionTypeMap.put(1042, "NEMA TT-30R");
        connectionTypeMap.put(36, "SCAME Type 3A (Low Power)");
        connectionTypeMap.put(26, "SCAME Type 3C (Schneider-Legrand)");
        connectionTypeMap.put(6, "SP Inductive");
        connectionTypeMap.put(1037, "T13 - SEC1011 ( Swiss domestic 3-pin ) - Type J");
        connectionTypeMap.put(30, "Tesla (Model S/X)");
        connectionTypeMap.put(8, "Tesla (Roadster)");
        connectionTypeMap.put(31, "Tesla Battery Swap");
        connectionTypeMap.put(1041, "Three Phase 5-Pin (AS/NZ 3123)");
        connectionTypeMap.put(1, "Type 1 (J1772)");
        connectionTypeMap.put(25, "Type 2 (Socket Only)");
        connectionTypeMap.put(1036, "Type 2 (Tethered Connector)");
        connectionTypeMap.put(29, "Type I (AS 3112)");
        connectionTypeMap.put(1043, "Type M");
        connectionTypeMap.put(0, "Unknown");
        connectionTypeMap.put(24, "Wireless Charging");
        connectionTypeMap.put(21, "XLR Plug (4 pin)");
    }

    private void fillLevelMap() {
        levelMap.put(0, "Unknown");
        levelMap.put(1, "Level 1 : Low (Under 2kW)");
        levelMap.put(2, "Level 2 : Medium (Over 2kW)");
        levelMap.put(3, "Level 3:  High (Over 40kW)");
    }
}

