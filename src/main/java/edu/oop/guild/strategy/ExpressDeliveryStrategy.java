package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int base = 20;
        int distanceCost = request.getDistanceLeagues() * 5;
        int weightCost = request.getWeightKg() * 2;
        int fragileSurcharge = request.isFragile() ? 12 : 0;
        return base + distanceCost + weightCost + fragileSurcharge;
    }
}