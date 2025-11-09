package org.kaesoron.model.subscription;

import org.kaesoron.interfaces.Subscription;

public class IOSSubscription implements Subscription {
    @Override
    public void printInfo() {
        System.out.println("iOS Subscription: Информация о подписке");
    }
}
