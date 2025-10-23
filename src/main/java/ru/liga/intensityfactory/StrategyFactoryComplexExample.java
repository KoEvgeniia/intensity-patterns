package ru.liga.intensityfactory;


import ru.liga.intensityfactory.service.DeliveryService;
import ru.liga.intensityfactory.service.DeliveryType;

public class StrategyFactoryComplexExample {

    public static void main(String[] args) {
        DeliveryService deliveryService = new DeliveryService();

        // Пример 1: Лёгкая посылка на короткое расстояние
        deliveryService.deliverPackage("PKG001", 3.0, 20.0, false, DeliveryType.STANDARD);

        // Пример 2: Средняя посылка на среднее расстояние
        deliveryService.deliverPackage("PKG002", 10.0, 150.0, false, DeliveryType.STANDARD);

        // Пример 3: Тяжёлая посылка на большое расстояние
        deliveryService.deliverPackage("PKG003", 25.0, 500.0, false, DeliveryType.STANDARD);

        // Пример 4: Срочная доставка
        deliveryService.deliverPackage("PKG004", 50.0, 1000.0, true, DeliveryType.STANDARD);

        // Пример 5: Лёгкая посылка на короткое расстояние
        deliveryService.deliverPackage("PKG001", 3.0, 20.0, false, DeliveryType.ECO);

        // Пример 6: Средняя посылка на среднее расстояние
        deliveryService.deliverPackage("PKG002", 10.0, 150.0, false, DeliveryType.ECO);

        // Пример 7: Тяжёлая посылка на большое расстояние
        deliveryService.deliverPackage("PKG003", 25.0, 500.0, false, DeliveryType.ECO);

        // Пример 8: Срочная доставка
        deliveryService.deliverPackage("PKG004", 50.0, 1000.0, true, DeliveryType.ECO);
    }
}