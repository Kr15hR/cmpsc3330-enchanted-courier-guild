package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int base = 15;
        int distanceCost = request.getDistanceLeagues() * 3;
        int weightCost = request.getWeightKg() * 2;
        int fragileSurcharge = request.isFragile() ? 15 : 0;
        return base + distanceCost + weightCost + fragileSurcharge;
    }
}
