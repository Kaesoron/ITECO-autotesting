package org.kaesoron.model.tariff;

import org.kaesoron.interfaces.Tariff;

public class IOSTariff implements Tariff {
    @Override
    public void printPlan() {
        System.out.println("iOS Tariff: План тарифа");
    }
}
