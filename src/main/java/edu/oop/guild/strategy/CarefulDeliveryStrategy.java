package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;

import java.util.Objects;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int base = 18;
        int distanceCost = request.getDistanceLeagues() * 3;
        int weightCost = request.getWeightKg() * 2;
        int packageSurcharge = switch (request.getPackageType()) {
            case FOOD -> 0;
            case POTION -> 5;
            case ARTIFACT -> 17;
        };
        int fragileSurcharge = request.isFragile() ? 8 : 0;
        return base + distanceCost + weightCost + packageSurcharge + fragileSurcharge;
    }
}
