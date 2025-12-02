package com.eventpower.utils;

/**
 * Utility class for coordinate validation
 */
public final class CoordinateValidator {
    private CoordinateValidator() {}

    /**
     * Validates if latitude and longitude are valid geographic coordinates
     * @param lat latitude value
     * @param lon longitude value
     * @return true if coordinates are valid, false otherwise
     */
    public static boolean isValidCoordinate(Float lat, Float lon) {
        if (lat == null || lon == null) return false;
        // reject obvious invalid defaults like 0,0 and out-of-range values
        if (lat == 0.0f && lon == 0.0f) return false;
        if (lat < -90.0f || lat > 90.0f) return false;
        if (lon < -180.0f || lon > 180.0f) return false;
        return true;
    }
}