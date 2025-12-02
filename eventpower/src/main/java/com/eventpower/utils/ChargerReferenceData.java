package com.eventpower.utils;

import java.util.HashMap;

public class ChargerReferenceData {

    private static final HashMap<Integer, String> usageTypeMap = new HashMap<>();
    private static final HashMap<Integer, String> connectionTypeMap = new HashMap<>();
    private static final HashMap<Integer, String> levelMap = new HashMap<>();

    // static block → executed only once when the class is loaded
    static {
        fillUsageTypeMap();
        fillConnectionTypeMap();
        fillLevelMap();
    }

    public static String getUsageType(int id) {
        return usageTypeMap.getOrDefault(id, "Unknown");
    }

    public static  String getConnectionType(int id) {
        return connectionTypeMap.getOrDefault(id, "Unknown");
    }

    public static  String getLevel(int id) {
        return levelMap.getOrDefault(id, "Unknown");
    }
    
    private static void fillUsageTypeMap() {
        usageTypeMap.put(0, "Unknown");
        usageTypeMap.put(6, "Private - For Staff, Visitors or Customers");
        usageTypeMap.put(2, "Private - Restricted Access");
        usageTypeMap.put(3, "Privately Owned - Notice Required");
        usageTypeMap.put(1, "Public");
        usageTypeMap.put(4, "Public - Membership Required");
        usageTypeMap.put(7, "Public - Notice Required");
        usageTypeMap.put(5, "Public - Pay At Location");
    }


    private static void fillConnectionTypeMap() {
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

    private static void fillLevelMap() {
        levelMap.put(0, "Unknown");
        levelMap.put(1, "Level 1 : Low (Under 2kW)");
        levelMap.put(2, "Level 2 : Medium (Over 2kW)");
        levelMap.put(3, "Level 3:  High (Over 40kW)");
    }
}


