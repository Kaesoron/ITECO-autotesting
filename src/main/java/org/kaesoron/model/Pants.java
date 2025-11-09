package org.kaesoron.model;

import org.kaesoron.enums.Size;
import org.kaesoron.interfaces.MenClothing;
import org.kaesoron.interfaces.WomenClothing;

public class Pants extends Clothing implements MenClothing, WomenClothing {
    public Pants(Size size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Одеть мужчину: " + this);
    }

    @Override
    public void dressWoman() {
        System.out.println("Одеть женщину: " + this);
    }
}
