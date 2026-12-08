package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

import java.util.Objects;

public class DeliveryPlanner {
    private final RealmFactory factory;
    private final DeliveryCostStrategy strategy;
    private final GuildLog log;

    public DeliveryPlanner(RealmFactory factory, DeliveryCostStrategy strategy, GuildLog log) {
        this.factory = Objects.requireNonNull(factory, "factory must not be null");
        this.strategy = Objects.requireNonNull(strategy, "strategy must not be null");
        this.log = Objects.requireNonNull(log, "log must not be null");
    }

    public DeliveryPlan plan(DeliveryRequest request) {
        Objects.requireNonNull(request, "request must not be null");

        Creature courier = factory.createCourier();
        PackageSeal seal = factory.createSeal();

        if (!courier.canCarry(request)) {
            throw new IllegalStateException("Courier " + courier.name() + " cannot carry the requested package");
        }

        String rawLabel = request.getPackageType().label() + " to " + request.getDestinationRealm().displayName();
        String sealedLabel = seal.apply(rawLabel);
        int priceInCoins = strategy.estimateCoins(request);
        
        DeliveryPlan deliveryPlan = new DeliveryPlan(request, courier, sealedLabel, priceInCoins);
        log.record(deliveryPlan.summary());
        return deliveryPlan;
    }
}