package org.kaesoron.model;

import org.kaesoron.interfaces.PlatformFactory;
import org.kaesoron.interfaces.Subscription;
import org.kaesoron.interfaces.Tariff;

public class MarketingPlan {
    private Subscription subscription;
    private Tariff tariff;

    public MarketingPlan(PlatformFactory factory) {
        this.subscription = factory.createSubscription();
        this.tariff = factory.createTariff();
    }

    public void setupPlan() {
        subscription.printInfo();
        tariff.printPlan();
    }
}
