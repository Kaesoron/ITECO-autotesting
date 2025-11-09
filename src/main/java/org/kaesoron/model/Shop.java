package org.kaesoron.model;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    private final List<Catalog> catalogs;
    private final List<Product> cart;
    private final User user;

    public Shop(User user) {
        this.user = user;
        this.catalogs = new ArrayList<>();
        this.cart = new ArrayList<>();
    }

    public void addCatalog(Catalog catalog) {
        catalogs.add(catalog);
    }

    public void viewCatalogs() {
        System.out.println("Список каталогов:");
        for (int i = 0; i < catalogs.size(); i++) {
            System.out.println((i + 1) + ". " + catalogs.get(i).getName());
        }
    }

    public void viewProducts(int catalogIndex) {
        if (catalogIndex < 1 || catalogIndex > catalogs.size()) {
            System.out.println("Неверный индекс каталога!");
            return;
        }
        Catalog catalog = catalogs.get(catalogIndex - 1);
        System.out.println("Продукты в каталоге " + catalog.getName() + ":");
        List<Product> products = catalog.getProducts();
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }
    }

    public void addToCart(Product p) {
        cart.add(p);
        System.out.println("Добавлено в корзину: " + p.getName());
    }

    public void purchase() {
        if (cart.isEmpty()) {
            System.out.println("Корзина пуста!");
            return;
        }
        double total = 0;
        System.out.println("Покупка товаров:");
        for (Product p : cart) {
            System.out.println("- " + p);
            total += p.getPrice();
        }
        System.out.println("Итого: " + total + " $");
        cart.clear();
    }

    public List<Catalog> getCatalogs() {
        return catalogs;
    }
}
