package org.kaesoron.model.producers;

import org.kaesoron.interfaces.PlatformFactory;
import org.kaesoron.interfaces.Subscription;
import org.kaesoron.interfaces.Tariff;
import org.kaesoron.model.subscription.AndroidSubscription;
import org.kaesoron.model.tariff.AndroidTariff;

public class AndroidFactory implements PlatformFactory {
    @Override
    public Subscription createSubscription() {
        return new AndroidSubscription();
    }

    @Override
    public Tariff createTariff() {
        return new AndroidTariff();
    }
}
