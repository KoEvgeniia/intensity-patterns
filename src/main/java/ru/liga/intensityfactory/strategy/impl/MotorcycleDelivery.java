package ru.liga.intensityfactory.strategy.impl;

import ru.liga.intensityfactory.strategy.DeliveryStrategy;

public class MotorcycleDelivery implements DeliveryStrategy {

    @Override
    public void deliver(String packageId, double weight, double distance) {
        System.out.println("Delivering package "
                + packageId
                + " on a motorcycle. Weight: "
                + weight
                + ", Distance: "
                + distance);
    }
}