package org.kaesoron.model;

public abstract class LogisticCompany {
    // Фабричный метод
    protected abstract Transport createTransport();

    public void planDelivery() {
        Transport transport = createTransport();
        transport.startDeparture();
    }
}
