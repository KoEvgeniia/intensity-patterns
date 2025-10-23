package ru.liga.intensityfactory.factory;

import ru.liga.intensityfactory.service.DeliveryType;
import ru.liga.intensityfactory.strategy.DeliveryStrategy;

public class DeliveryStrategyFactory {
        public DeliveryStrategy createDeliveryStrategy(double weight, double distance, boolean isExpress, DeliveryType deliveryType) {
        return switch (deliveryType) {
            case STANDARD -> new StandardDeliveryStrategyFactory().createDeliveryStrategy(weight, distance, isExpress);
            case ECO -> new EcoDeliveryStrategyFactory().createDeliveryStrategy(weight, distance, isExpress);
        };
    }
}