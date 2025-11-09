package org.kaesoron.model;

public class Ship implements Transport {
    @Override
    public void startDeparture() {
        System.out.println("Судно вышло в рейс!");
    }
}
