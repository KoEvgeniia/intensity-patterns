package ru.liga.intensityfactory.service;

import ru.liga.intensityfactory.factory.DeliveryStrategyFactory;
import ru.liga.intensityfactory.strategy.DeliveryStrategy;

public class DeliveryService {
    public void deliverPackage(String packageId, double weight, double distance, boolean isExpress, DeliveryType deliveryType) {
        DeliveryStrategy deliveryStrategy = new DeliveryStrategyFactory().createDeliveryStrategy(weight, distance, isExpress, deliveryType);

        deliveryStrategy.deliver(packageId, weight, distance);
    }
}