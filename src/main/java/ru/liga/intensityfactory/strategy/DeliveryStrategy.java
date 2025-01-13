package ru.liga.intensityfactory.strategy;

public interface DeliveryStrategy {

    void deliver(String packageId, double weight, double distance);
}