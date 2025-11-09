package org.kaesoron;

import org.kaesoron.model.LogisticCompany;
import org.kaesoron.model.ShipCompany;
import org.kaesoron.model.TruckCompany;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LogisticCompany truckCompany = new TruckCompany();
        LogisticCompany shipCompany = new ShipCompany();

        truckCompany.planDelivery(); // Грузовик выехал на доставку!
        shipCompany.planDelivery();  // Судно вышло в рейс!
    }
}