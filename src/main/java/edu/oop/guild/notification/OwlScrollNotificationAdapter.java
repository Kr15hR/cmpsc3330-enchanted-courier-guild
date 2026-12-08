package edu.oop.guild.notification;

import edu.oop.guild.model.DeliveryPlan;

import java.util.Objects;

public class OwlScrollNotificationAdapter implements NotificationChannel {
    private final LegacyOwlScroll legacyOwlScroll;

    public OwlScrollNotificationAdapter(LegacyOwlScroll legacyOwlScroll) {
        this.legacyOwlScroll = Objects.requireNonNull(legacyOwlScroll, "legacyOwlScroll must not be null");
    }

    @Override
    public String send(DeliveryPlan plan) {
        Objects.requireNonNull(plan, "plan must not be null");
        String recipient = plan.getRequest().getDestinationRealm().displayName();
        return legacyOwlScroll.dispatchScroll(recipient, plan.summary());
    }
}