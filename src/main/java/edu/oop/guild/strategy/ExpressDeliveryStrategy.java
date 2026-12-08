package edu.oop.guild.strategy;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

import java.util.Objects;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
    @Override
    public int estimateCoins(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        int base = 20;
        int distanceCost = request.getDistanceLeagues() * 4;
        int weightCost = request.getWeightKg() * 2;
        int packageSurcharge = request.getPackageType() == PackageType.FOOD ? 0 : 5;
        int fragileSurcharge = request.isFragile() ? 10 : 0;
        return base + distanceCost + weightCost + packageSurcharge + fragileSurcharge;
    }
}