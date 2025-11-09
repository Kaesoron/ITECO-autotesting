package org.kaesoron.model.tariff;

import org.kaesoron.interfaces.Tariff;

public class AndroidTariff implements Tariff {
    @Override
    public void printPlan() {
        System.out.println("Android Tariff: План тарифа");
    }
}
