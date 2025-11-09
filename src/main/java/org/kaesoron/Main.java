package org.kaesoron;

import org.kaesoron.enums.Size;
import org.kaesoron.model.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Clothing[] clothes = new Clothing[] {
                new TShirt(Size.M, 20.5, "Синий"),
                new Pants(Size.L, 35.0, "Черный"),
                new Skirt(Size.S, 25.0, "Красный"),
                new Tie(Size.XS, 15.0, "Зеленый")
        };

        Atelier atelier = new Atelier();

        atelier.dressWomen(clothes);
        System.out.println();
        atelier.dressMen(clothes);
    }
}