// BookingBuilder.java
package com.respawn.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Builder Pattern: Constructs complex {@link Booking} objects step-by-step
 * with optional peripheral rentals without telescoping constructors.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class BookingBuilder {
    int bookingId;
    int userId;
    int stationId;
    LocalDateTime startTime = LocalDateTime.now();
    int durationHours = 1;
    List<Peripheral> peripherals = new ArrayList<>();
    double totalCreditsDebited;

    /** @param userId ID of member placing the booking @return this builder */
    public BookingBuilder setUserId(int userId) { this.userId = userId; return this; }
    /** @param stationId ID of reserved gaming station @return this builder */
    public BookingBuilder setStation(int stationId) { this.stationId = stationId; return this; }
    /** @param startTime scheduled start time @return this builder */
    public BookingBuilder setStartTime(LocalDateTime startTime) { this.startTime = startTime; return this; }
    /** @param hours number of hours reserved @return this builder */
    public BookingBuilder setDuration(int hours) { this.durationHours = hours; return this; }
    /** @param p optional peripheral to attach @return this builder */
    public BookingBuilder addPeripheral(Peripheral p) { this.peripherals.add(p); return this; }
    /** @param credits calculated credit cost @return this builder */
    public BookingBuilder setTotalCredits(double credits) { this.totalCreditsDebited = credits; return this; }

    /**
     * Finalizes and returns the configured {@link Booking} object.
     *
     * @return constructed {@link Booking}
     */
    public Booking build() {
        return new Booking(this);
    }
}
