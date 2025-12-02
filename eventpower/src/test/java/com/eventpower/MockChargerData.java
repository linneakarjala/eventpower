package com.eventpower;

public class MockChargerData {
    
    public static String getMockChargerData() {
        return """
[
    {
        "DataProvider": {
            "WebsiteURL": "https://example-charge.org",
            "Comments": "Mock provider for testing",
            "DataProviderStatusType": {
                "IsProviderEnabled": true,
                "ID": 99,
                "Title": "Mock Data Source"
            },
            "IsRestrictedEdit": false,
            "IsOpenDataLicensed": false,
            "IsApprovedImport": false,
            "License": "Mock License Only",
            "DateLastImported": "2024-01-10T10:15:00Z",
            "ID": 99,
            "Title": "Mock Charge Contributors"
        },
        "OperatorInfo": {
            "WebsiteURL": "https://fake-operator.test",
            "Comments": "Operator mock data",
            "PhonePrimaryContact": "+1234567890",
            "PhoneSecondaryContact": null,
            "IsPrivateIndividual": false,
            "AddressInfo": null,
            "BookingURL": null,
            "ContactEmail": "support@fake-operator.test",
            "FaultReportEmail": "fault@fake-operator.test",
            "IsRestrictedEdit": false,
            "ID": 5544,
            "Title": "TestCharge Co."
        },
        "UsageType": {
            "IsPayAtLocation": false,
            "IsMembershipRequired": true,
            "IsAccessKeyRequired": true,
            "ID": 4,
            "Title": "Public - Membership Required"
        },
        "StatusType": {
            "IsOperational": true,
            "IsUserSelectable": true,
            "ID": 50,
            "Title": "Operational"
        },
        "SubmissionStatus": {
            "IsLive": true,
            "ID": 500,
            "Title": "Mock Imported and Published"
        },
        "UserComments": null,
        "PercentageSimilarity": null,
        "MediaItems": null,
        "IsRecentlyVerified": true,
        "DateLastVerified": "2025-01-15T08:45:00Z",
        "ID": 99999,
        "UUID": "AAAA1111-BBBB-2222-CCCC-3333DDDD4444",
        "ParentChargePointID": null,
        "DataProviderID": 99,
        "DataProvidersReference": "2346",
        "OperatorID": 3354,
        "OperatorsReference": "OP-MOCK-22",
        "UsageTypeID": 4,
        "UsageCost": "DC: 0,50€/kWh, AC 2,00€/h",
        "AddressInfo": {
            "ID": 123456,
            "Title": "Mock Charging Plaza",
            "AddressLine1": "Testikatu 123",
            "AddressLine2": "Rakennus B",
            "Town": "Mockville",
            "StateOrProvince": "Testimaa",
            "Postcode": "12345",
            "CountryID": 100,
            "Country": {
                "ISOCode": "XX",
                "ContinentCode": "NA",
                "ID": 100,
                "Title": "Fakeland"
            },
            "Latitude": 55.123456,
            "Longitude": 12.654321,
            "ContactTelephone1": "+987654321",
            "ContactTelephone2": null,
            "ContactEmail": "info@mockcharge.test",
            "AccessComments": "Vain testikäyttöön",
            "RelatedURL": "https://mock-charge.test",
            "Distance": 1.2345,
            "DistanceUnit": 1
        },
        "Connections": [
            {
                "ID": 102607,
                "ConnectionTypeID": 2,
                "ConnectionType": {
                    "FormalName": "IEC 62196-3 Configuration AA",
                    "IsDiscontinued": null,
                    "IsObsolete": null,
                    "ID": 2,
                    "Title": "CHAdeMO"
                },
                "Reference": "2",
                "StatusTypeID": 50,
                "StatusType": {
                    "IsOperational": true,
                    "IsUserSelectable": true,
                    "ID": 50,
                    "Title": "Operational"
                },
                "LevelID": 3,
                "Level": {
                    "Comments": "40KW and Higher",
                    "IsFastChargeCapable": true,
                    "ID": 3,
                    "Title": "Level 3:  High (Over 40kW)"
                },
                "Amps": null,
                "Voltage": null,
                "PowerKW": 50,
                "CurrentTypeID": 30,
                "CurrentType": {
                    "Description": "Direct Current",
                    "ID": 30,
                    "Title": "DC"
                },
                "Quantity": 2,
                "Comments": ""
            },
            {
                "ID": 102608,
                "ConnectionTypeID": 33,
                "ConnectionType": {
                    "FormalName": "IEC 62196-3 Configuration FF",
                    "IsDiscontinued": false,
                    "IsObsolete": false,
                    "ID": 33,
                    "Title": "CCS (Type 2)"
                },
                "Reference": "2",
                "StatusTypeID": 50,
                "StatusType": {
                    "IsOperational": true,
                    "IsUserSelectable": true,
                    "ID": 50,
                    "Title": "Operational"
                },
                "LevelID": 3,
                "Level": {
                    "Comments": "40KW and Higher",
                    "IsFastChargeCapable": true,
                    "ID": 3,
                    "Title": "Level 3:  High (Over 40kW)"
                },
                "Amps": null,
                "Voltage": 400,
                "PowerKW": 50,
                "CurrentTypeID": 30,
                "CurrentType": {
                    "Description": "Direct Current",
                    "ID": 30,
                    "Title": "DC"
                },
                "Quantity": 2,
                "Comments": ""
            },
            {
                "ID": 102610,
                "ConnectionTypeID": 25,
                "ConnectionType": {
                    "FormalName": "IEC 62196-2 Type 2",
                    "IsDiscontinued": false,
                    "IsObsolete": false,
                    "ID": 25,
                    "Title": "Type 2 (Socket Only)"
                },
                "Reference": "4",
                "StatusTypeID": null,
                "StatusType": null,
                "LevelID": 2,
                "Level": {
                    "Comments": "Over 2 kW, usually non-domestic socket type",
                    "IsFastChargeCapable": false,
                    "ID": 2,
                    "Title": "Level 2 : Medium (Over 2kW)"
                },
                "Amps": 32,
                "Voltage": 400,
                "PowerKW": 22,
                "CurrentTypeID": 20,
                "CurrentType": {
                    "Description": "Alternating Current - Three Phase",
                    "ID": 20,
                    "Title": "AC (Three-Phase)"
                },
                "Quantity": null,
                "Comments": "Mode 3"
            }
        ],
        "NumberOfPoints": 4,
        "GeneralComments": "Mock charging station for test purposes only.",
        "DatePlanned": null,
        "DateLastConfirmed": "2025-01-10T09:00:00Z",
        "StatusTypeID": 88,
        "DateLastStatusUpdate": "2025-01-15T08:45:00Z",
        "MetadataValues": null,
        "DataQualityLevel": 10,
        "DateCreated": "2024-01-01T00:00:00Z",
        "SubmissionStatusTypeID": 500
    }
]
    """;        
    }
}

