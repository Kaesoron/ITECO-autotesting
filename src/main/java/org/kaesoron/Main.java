package org.kaesoron;

import org.kaesoron.enums.Operation;
import org.kaesoron.model.Catalog;
import org.kaesoron.model.Product;
import org.kaesoron.model.Shop;
import org.kaesoron.model.User;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Пользователь
        User user = new User("admin", "1234");
        Shop shop = new Shop(user);

        // Создание каталогов и товаров
        Catalog electronics = new Catalog("Электроника");
        electronics.addProduct(new Product("Смартфон", 500));
        electronics.addProduct(new Product("Ноутбук", 1000));

        Catalog books = new Catalog("Книги");
        books.addProduct(new Product("Война и мир", 20));
        books.addProduct(new Product("Гарри Поттер", 15));

        shop.addCatalog(electronics);
        shop.addCatalog(books);

        // Аутентификация
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Введите логин: ");
            String login = sc.nextLine();
            System.out.print("Введите пароль: ");
            String pass = sc.nextLine();
            if (user.authenticate(login, pass)) {
                System.out.println("Успешная авторизация!");
                loggedIn = true;
            } else {
                System.out.println("Неверный логин или пароль. Попробуйте снова.");
            }
        }

        boolean exit = false;
        while (!exit) {
            System.out.println("\nВыберите операцию:");
            for (Operation op : Operation.values()) {
                System.out.println("- " + op);
            }
            String input = sc.nextLine().toUpperCase();

            switch (Operation.valueOf(input)) {
                case VIEW_CATALOGS -> shop.viewCatalogs();

                case VIEW_PRODUCTS -> {
                    shop.viewCatalogs();
                    System.out.print("Выберите номер каталога: ");
                    int index = Integer.parseInt(sc.nextLine());
                    shop.viewProducts(index);
                }

                case ADD_TO_CART -> {
                    shop.viewCatalogs();
                    System.out.print("Выберите номер каталога: ");
                    int catIndex = Integer.parseInt(sc.nextLine());
                    Catalog cat = shop.getCatalogs().get(catIndex - 1);
                    System.out.println("Выберите номер продукта: ");
                    for (int i = 0; i < cat.getProducts().size(); i++) {
                        System.out.println((i + 1) + ". " + cat.getProducts().get(i));
                    }
                    int prodIndex = Integer.parseInt(sc.nextLine());
                    Product p = cat.getProducts().get(prodIndex - 1);
                    shop.addToCart(p);
                }

                case PURCHASE -> shop.purchase();

                case EXIT -> {
                    exit = true;
                    System.out.println("Выход из магазина.");
                }
            }
        }
        sc.close();
    }
}