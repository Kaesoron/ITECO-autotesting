package org.kaesoron.model;

import org.kaesoron.enums.Size;
import org.kaesoron.interfaces.MenClothing;

public class Tie extends Clothing implements MenClothing {
    public Tie(Size size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Одеть мужчину: " + this);
    }
}