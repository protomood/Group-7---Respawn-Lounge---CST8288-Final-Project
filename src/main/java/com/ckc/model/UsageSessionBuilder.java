package com.ckc.model;

import java.time.LocalDateTime;

/**
 * Builder pattern for constructing multi-attribute UsageSession objects step-by-step.
 *
 * @author Avin Malik
 */
public class UsageSessionBuilder {
    private final UsageSession session = new UsageSession();

    public UsageSessionBuilder forUser(int userId) {
        session.setUserId(userId);
        return this;
    }

    public UsageSessionBuilder onEquipment(int equipmentId) {
        session.setEquipmentId(equipmentId);
        return this;
    }

    public UsageSessionBuilder checkInAt(LocalDateTime time) {
        session.setCheckInTime(time);
        session.setStatus("ACTIVE");
        return this;
    }

    public UsageSessionBuilder withHours(double hours) {
        session.setElapsedHours(hours);
        return this;
    }

    public UsageSessionBuilder withConsumables(String itemName, double qty) {
        session.setConsumableUsed(itemName);
        session.setConsumableQty(qty);
        return this;
    }

    public UsageSessionBuilder totalDebit(double debit) {
        session.setTotalDebit(debit);
        return this;
    }

    public UsageSession build() {
        return session;
    }
}
