package org.kaesoron.model.subscription;

import org.kaesoron.interfaces.Subscription;

public class AndroidSubscription implements Subscription {
    @Override
    public void printInfo() {
        System.out.println("Android Subscription: Информация о подписке");
    }
}
