package org.kaesoron;

import org.kaesoron.model.Printable;
import org.kaesoron.model.Book;
import org.kaesoron.model.Magazine;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Printable[] items = new Printable[] {
                new Book("Война и мир"),
                new Magazine("National Geographic"),
                new Book("Преступление и наказание"),
                new Magazine("Time"),
                new Book("Гарри Поттер")
        };

        System.out.println("Вызов метода print() для всех элементов:");
        for (Printable p : items) {
            p.print();
        }

        System.out.println();
        Book.printBooks(items);      // Вывод только книг
        System.out.println();
        Magazine.printMagazines(items); // Вывод только журналов
    }
}