// Booking.java
package com.respawn.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Immutable domain object representing a station and peripheral reservation.
 * Instantiated exclusively through {@link BookingBuilder}.
 *
 * @author Avin Malik
 * @version 1.0
 */
public class Booking {
    private final int bookingId;
    private final int userId;
    private final int stationId;
    private final LocalDateTime startTime;
    private final int durationHours;
    private final List<Peripheral> peripherals;
    private final double totalCreditsDebited;

    /**
     * Package-private constructor invoked by {@link BookingBuilder#build()}.
     *
     * @param builder configured builder instance
     */
    Booking(BookingBuilder builder) {
        this.bookingId = builder.bookingId;
        this.userId = builder.userId;
        this.stationId = builder.stationId;
        this.startTime = builder.startTime;
        this.durationHours = builder.durationHours;
        this.peripherals = builder.peripherals;
        this.totalCreditsDebited = builder.totalCreditsDebited;
    }

    /** @return booking ID */
    public int getBookingId() { return bookingId; }
    /** @return user ID */
    public int getUserId() { return userId; }
    /** @return station ID */
    public int getStationId() { return stationId; }
    /** @return reservation start timestamp */
    public LocalDateTime getStartTime() { return startTime; }
    /** @return reservation duration in hours */
    public int getDurationHours() { return durationHours; }
    /** @return list of optional add-on peripherals */
    public List<Peripheral> getPeripherals() { return peripherals; }
    /** @return total credits debited */
    public double getTotalCreditsDebited() { return totalCreditsDebited; }
}
