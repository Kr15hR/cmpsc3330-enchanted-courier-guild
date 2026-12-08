package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int base = 10;
        int distanceCost = request.getDistanceLeagues() * 2;
        int weightCost = request.getWeightKg();
        return base + distanceCost + weightCost;
    }
}