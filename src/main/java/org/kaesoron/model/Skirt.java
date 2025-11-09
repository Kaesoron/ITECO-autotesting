package org.kaesoron.model;

import org.kaesoron.enums.Size;
import org.kaesoron.interfaces.WomenClothing;

public class Skirt extends Clothing implements WomenClothing {
    public Skirt(Size size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressWoman() {
        System.out.println("Одеть женщину: " + this);
    }
}
