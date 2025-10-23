package ru.liga.intensityfactory.factory;

import ru.liga.intensityfactory.strategy.DeliveryStrategy;
import ru.liga.intensityfactory.strategy.impl.BicycleDelivery;
import ru.liga.intensityfactory.strategy.impl.ExpressDelivery;
import ru.liga.intensityfactory.strategy.impl.MotorcycleDelivery;
import ru.liga.intensityfactory.strategy.impl.TruckDelivery;

public class EcoDeliveryStrategyFactory implements IDeliveryStrategyFactory {
    @Override
    public DeliveryStrategy createDeliveryStrategy(double weight, double distance, boolean isExpress) {
        if (isExpress) {
            return new ExpressDelivery();
        }
        if (weight < 15) {
            return new BicycleDelivery();
        }
        if (weight < 40) {
            return new MotorcycleDelivery();
        }
        return new TruckDelivery();
    }
}
