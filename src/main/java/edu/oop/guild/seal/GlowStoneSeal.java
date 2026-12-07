package edu.oop.guild.seal;

import edu.oop.guild.model.DeliveryRequest;

public class GlowStoneSeal implements PackageSeal {
    @Override
    public String applySeal(DeliveryRequest request) {
        return request.getPackageType().label();
    }
}