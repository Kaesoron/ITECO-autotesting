package org.kaesoron.interfaces;

public interface PlatformFactory {
    Subscription createSubscription();
    Tariff createTariff();
}
