package org.kaesoron;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Создаём объекты Student и Aspirant
        Student student1 = new Student("Иван", "Иванов", "Группа 1", 4.5);
        Student student2 = new Student("Пётр", "Петров", "Группа 2", 5.0);

        // Переменная типа Student, ссылающаяся на объект типа Aspirant
        Student aspirant1 = new Aspirant("Сергей", "Сергеев", "Группа А", 5.0, "Научная работа по ИИ");
        Student aspirant2 = new Aspirant("Анна", "Ананьева", "Группа Б", 4.7, "Научная работа по биологии");

        // Массив типа Student
        Student[] students = {student1, student2, aspirant1, aspirant2};

        // Вызов метода getScholarship() для каждого элемента массива
        for (Student s : students) {
            System.out.println(s);
            System.out.println("Стипендия: " + s.getScholarship() + " рублей\n");
        }
    }
}