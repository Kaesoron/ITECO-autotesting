package org.kaesoron.model;

import java.util.ArrayList;
import java.util.List;

public class Catalog {
    private String name;
    private List<Product> products;

    public Catalog(String name) {
        this.name = name;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product p) { products.add(p); }

    public List<Product> getProducts() { return products; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name;
    }
}
