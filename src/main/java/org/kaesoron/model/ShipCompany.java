package org.kaesoron.model;

public class ShipCompany extends LogisticCompany {
    @Override
    protected Transport createTransport() {
        return new Ship();
    }
}
