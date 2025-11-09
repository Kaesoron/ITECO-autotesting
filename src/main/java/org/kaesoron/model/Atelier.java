package org.kaesoron.model;

import org.kaesoron.interfaces.MenClothing;
import org.kaesoron.interfaces.WomenClothing;

public class Atelier {
    public void dressWomen(Clothing[] clothes) {
        System.out.println("Женская одежда:");
        for (Clothing c : clothes) {
            if (c instanceof WomenClothing) {
                ((WomenClothing) c).dressWoman();
            }
        }
    }

    public void dressMen(Clothing[] clothes) {
        System.out.println("Мужская одежда:");
        for (Clothing c : clothes) {
            if (c instanceof MenClothing) {
                ((MenClothing) c).dressMan();
            }
        }
    }
}
