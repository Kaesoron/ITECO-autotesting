package org.kaesoron.model;

public class TruckCompany extends LogisticCompany {
    @Override
    protected Transport createTransport() {
        return new Truck();
    }
}
