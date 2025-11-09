package org.kaesoron.model;

import org.kaesoron.enums.Size;

public abstract class Clothing {
    protected Size size;
    protected double price;
    protected String color;

    public Clothing(Size size, double price, String color) {
        this.size = size;
        this.price = price;
        this.color = color;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() +
                " [Размер: " + size + " (" + size.getDescription() + "), Euro: " + size.getEuroSize() +
                ", Цена: " + price + ", Цвет: " + color + "]";
    }
}

