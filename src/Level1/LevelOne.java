package Level1;

import Entity.Student;

import java.time.LocalDate;

public class LevelOne {
    public static final String levelTitleColor = "\u001B[3;30;44m";
    public static final String resetColor = "\u001B[0m";

    public static void mainLevelOne(){
        System.out.println(levelTitleColor + "<<<<<< Рівень 1: Створення та обхід бінарного дерева >>>>>>" + resetColor);
        BinaryTreeL1 tree = new BinaryTreeL1();

        System.out.println("Додавання елементів до дерева...");
        tree.add(new Student("Іванов", "Петро", 3, 10001L, LocalDate.of(2003, 5, 10)));
        tree.add(new Student("Петренко", "Іван", 2, 10005L, LocalDate.of(2004, 1, 25)));
        tree.add(new Student("Сидорова", "Олена", 4, 10003L, LocalDate.of(2002, 11, 15)));
        tree.add(new Student("Коваленко", "Марія", 2, 10002L, LocalDate.of(2004, 2, 8)));
        tree.add(new Student("Орлов", "Віктор", 1, 10006L, LocalDate.of(2005, 12, 1)));
        tree.add(new Student("Мельник", "Софія", 3, 10004L, LocalDate.of(2003, 8, 20)));

        System.out.println("\nВміст дерева (паралельний обхід):");
        tree.traverseLevelOrder();
    }
}
