package ru.liga.intensityfactory.service;

import ru.liga.intensityfactory.strategy.impl.BicycleDelivery;
import ru.liga.intensityfactory.strategy.impl.ExpressDelivery;
import ru.liga.intensityfactory.strategy.impl.MotorcycleDelivery;
import ru.liga.intensityfactory.strategy.impl.TruckDelivery;

public class DeliveryService {

    public void deliverPackage(String packageId, double weight, double distance, boolean isExpress) {
        if (isExpress) {
            new ExpressDelivery().deliver(packageId, weight, distance);
        }
        if (weight <= 5 && distance <= 50) {
            new BicycleDelivery().deliver(packageId, weight, distance);
        } else if (weight <= 20 && distance <= 200) {
            new MotorcycleDelivery().deliver(packageId, weight, distance);
        } else {
            new TruckDelivery().deliver(packageId, weight, distance);
        }
    }
}