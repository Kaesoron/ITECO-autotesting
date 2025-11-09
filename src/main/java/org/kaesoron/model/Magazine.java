package org.kaesoron.model;

public class Magazine implements Printable {
    private final String title;

    public Magazine(String title) {
        this.title = title;
    }

    // Статический метод для вывода только журналов
    public static void printMagazines(Printable[] printables) {
        System.out.println("Список журналов:");
        for (Printable p : printables) {
            if (p instanceof Magazine) {
                System.out.println(((Magazine) p).getTitle());
            }
        }
    }

    @Override
    public void print() {
        System.out.println("Журнал: " + title);
    }

    public String getTitle() {
        return title;
    }
}
