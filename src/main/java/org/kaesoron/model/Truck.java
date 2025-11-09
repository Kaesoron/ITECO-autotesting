package org.kaesoron.model;

public class Truck implements Transport {
    @Override
    public void startDeparture() {
        System.out.println("Грузовик выехал на доставку!");
    }
}
