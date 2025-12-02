package com.eventpower;

public class MockEventData {

    public static String getSuggestedEvents() {
        return """
            {
                "_embedded": {
                    "events": [
                        {
                            "name": "Galactic Jazz Odyssey 2077",
                            "type": "event",
                            "id": "EVT123FAKE0001",
                            "test": false,
                            "url": "https://www.ticketmaster.example/event/galactic-jazz-odyssey-2077",
                            "locale": "en-us",
                            "images": [
                                {
                                    "ratio": "16_9",
                                    "url": "https://example.com/images/galactic_jazz_main.jpg",
                                    "width": 1920,
                                    "height": 1080,
                                    "fallback": false,
                                    "attribution": "Galactic Artists Guild"
                                }
                            ],
                            "sales": {
                                "public": {
                                    "startDateTime": "2077-01-01T10:00:00Z",
                                    "startTBD": false,
                                    "startTBA": false,
                                    "endDateTime": "2077-06-01T20:00:00Z"
                                }
                            },
                            "dates": {
                                "start": {
                                    "localDate": "2077-07-15",
                                    "localTime": "19:30:00",
                                    "dateTBD": false,
                                    "dateTBA": false,
                                    "timeTBA": false,
                                    "noSpecificTime": false
                                },
                                "timezone": "America/New_York",
                                "status": {
                                    "code": "onsale"
                                },
                                "spanMultipleDays": false
                            },
                            "classifications": [
                                {
                                    "primary": true,
                                    "segment": {
                                        "id": "SEG123",
                                        "name": "Music"
                                    },
                                    "genre": {
                                        "id": "GEN456",
                                        "name": "Jazz"
                                    },
                                    "subGenre": {
                                        "id": "SUB789",
                                        "name": "Space Jazz"
                                    },
                                    "family": false
                                }
                            ],
                            "promoter": {
                                "id": "PRM001",
                                "name": "Interstellar Events Corporation"
                            },
                            "promoters": [
                                {
                                    "id": "PRM001",
                                    "name": "Interstellar Events Corporation"
                                }
                            ],
                            "seatmap": {
                                "staticUrl": "https://example.com/maps/galactic-arena-seating.jpg"
                            },
                            "ticketing": {
                                "safeTix": {
                                    "enabled": true
                                }
                            },
                            "_links": {
                                "self": {
                                    "href": "/discovery/v2/events/EVT123FAKE0001?locale=en-us"
                                },
                                "attractions": [
                                    {
                                        "href": "/discovery/v2/attractions/AT123FAKE?locale=en-us"
                                    }
                                ],
                                "venues": [
                                    {
                                        "href": "/discovery/v2/venues/VN123FAKE?locale=en-us"
                                    }
                                ]
                            },
                            "_embedded": {
                                "venues": [
                                    {
                                        "type": "venue",
                                        "id": "VN123FAKE",
                                        "test": false,
                                        "url": "https://www.ticketmaster.example/venue/andromeda-concert-hall",
                                        "locale": "en-us",
                                        "postalCode": "424242",
                                        "timezone": "America/New_York",
                                        "city": {
                                            "name": "Nova Harbor"
                                        },
                                        "country": {
                                            "name": "United States",
                                            "countryCode": "US"
                                        },
                                        "address": {
                                            "line1": "900 Starline Ave"
                                        },
                                        "location": {
                                            "longitude": "-73.9876",
                                            "latitude": "40.7661"
                                        },
                                        "upcomingEvents": {
                                            "total": 5,
                                            "_total": 5,
                                            "_filtered": 0
                                        },
                                        "_links": {
                                            "self": {
                                                "href": "/discovery/v2/venues/VN123FAKE?locale=en-us"
                                            }
                                        }
                                    }
                                ],
                                "attractions": [
                                    {
                                        "name": "The Cosmic Ensemble",
                                        "type": "attraction",
                                        "id": "AT123FAKE",
                                        "test": false,
                                        "url": "https://www.ticketmaster.example/artist/cosmic-ensemble",
                                        "locale": "en-us",
                                        "images": [
                                            {
                                                "ratio": "4_3",
                                                "url": "https://example.com/images/cosmic_ensemble.jpg",
                                                "width": 800,
                                                "height": 600,
                                                "fallback": false,
                                                "attribution": "Galactic Artists Guild"
                                            }
                                        ],
                                        "classifications": [
                                            {
                                                "primary": true,
                                                "segment": {
                                                    "id": "SEG123",
                                                    "name": "Music"
                                                },
                                                "genre": {
                                                    "id": "GEN456",
                                                    "name": "Jazz"
                                                },
                                                "subGenre": {
                                                    "id": "SUB789",
                                                    "name": "Space Jazz"
                                                },
                                                "family": false
                                            }
                                        ],
                                        "upcomingEvents": {
                                            "total": 1,
                                            "_total": 1,
                                            "_filtered": 0
                                        },
                                        "_links": {
                                            "self": {
                                                "href": "/discovery/v2/attractions/AT123FAKE?locale=en-us"
                                            }
                                        }
                                    }
                                ]
                            }
                        }
                    ]
                },
                "_links": {
                    "self": {
                        "href": "/discovery/v2/events?city=NowhereCity&countryCode=US"
                    }
                },
                "page": {
                    "size": 20,
                    "totalElements": 1,
                    "totalPages": 1,
                    "number": 0
                }
            }
            """;
    }
}
