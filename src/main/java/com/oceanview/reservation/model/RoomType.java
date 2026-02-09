package com.oceanview.reservation.model;

/**
 * Room types for Ocean View Resort.
 * Rates are assumed for demonstration; change them to match your hotel pricing.
 */
public enum RoomType {
    STANDARD(6500),
    DELUXE(9500),
    SUITE(15000);

    private final int nightlyRate;

    RoomType(int nightlyRate) {
        this.nightlyRate = nightlyRate;
    }

    public int getNightlyRate() {
        return nightlyRate;
    }
}
