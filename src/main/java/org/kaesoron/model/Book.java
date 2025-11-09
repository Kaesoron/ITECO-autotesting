package org.kaesoron.model;

public class Book implements Printable {
    private final String title;

    public Book(String title) {
        this.title = title;
    }

    // Статический метод для вывода только книг
    public static void printBooks(Printable[] printables) {
        System.out.println("Список книг:");
        for (Printable p : printables) {
            if (p instanceof Book) {
                System.out.println(((Book) p).getTitle());
            }
        }
    }

    @Override
    public void print() {
        System.out.println("Книга: " + title);
    }

    public String getTitle() {
        return title;
    }
}
