package ru.liga.intensityfactory.strategy.impl;

import ru.liga.intensityfactory.strategy.DeliveryStrategy;

public class TruckDelivery implements DeliveryStrategy {

    @Override
    public void deliver(String packageId, double weight, double distance) {
        System.out.println("Delivering package "
                + packageId
                + " by truck. Weight: "
                + weight
                + ", Distance: "
                + distance);
    }
}