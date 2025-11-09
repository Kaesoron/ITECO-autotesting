package org.kaesoron.model.producers;

import org.kaesoron.interfaces.PlatformFactory;
import org.kaesoron.interfaces.Subscription;
import org.kaesoron.interfaces.Tariff;
import org.kaesoron.model.subscription.IOSSubscription;
import org.kaesoron.model.tariff.IOSTariff;

public class IOSFactory implements PlatformFactory {
    @Override
    public Subscription createSubscription() {
        return new IOSSubscription();
    }

    @Override
    public Tariff createTariff() {
        return new IOSTariff();
    }
}
