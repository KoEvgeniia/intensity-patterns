package ru.liga.intensityfactory.strategy.impl;

import ru.liga.intensityfactory.strategy.DeliveryStrategy;

public class ExpressDelivery implements DeliveryStrategy {

    @Override
    public void deliver(String packageId, double weight, double distance) {
        System.out.println("Delivering package "
                + packageId
                + " with express service. Weight: "
                + weight
                + ", Distance: "
                + distance);
    }
}