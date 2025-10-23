package ru.liga.intensityfactory.factory;

import ru.liga.intensityfactory.strategy.DeliveryStrategy;

public interface IDeliveryStrategyFactory {
    DeliveryStrategy createDeliveryStrategy(double weight, double distance, boolean isExpress);
}
