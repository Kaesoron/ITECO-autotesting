package org.kaesoron;

import org.kaesoron.interfaces.PlatformFactory;
import org.kaesoron.model.MarketingPlan;
import org.kaesoron.model.producers.AndroidFactory;
import org.kaesoron.model.producers.IOSFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Android
        PlatformFactory androidFactory = new AndroidFactory();
        MarketingPlan androidPlan = new MarketingPlan(androidFactory);
        androidPlan.setupPlan();

        System.out.println();

        // iOS
        PlatformFactory iosFactory = new IOSFactory();
        MarketingPlan iosPlan = new MarketingPlan(iosFactory);
        iosPlan.setupPlan();
    }
}