package Level3;

import Entity.Student;

import java.time.LocalDate;

public class LevelThree {
    public static final String levelTitleColor = "\u001B[3;30;44m";
    public static final String resetColor = "\u001B[0m";

    public static void mainLevelTree() {
        System.out.println("\n" + levelTitleColor + "<<<<<< Рівень 3: Видалення елементів >>>>>>" + resetColor);
        BinaryTreeL3 tree = new BinaryTreeL3();

        tree.add(new Student("Петренко", "Іван", 2, 10005L, LocalDate.of(2004, 1, 25)));
        tree.add(new Student("Іванов", "Петро", 3, 10001L, LocalDate.of(2003, 5, 10)));
        tree.add(new Student("Коваленко", "Марія", 2, 10002L, LocalDate.of(2004, 2, 8)));
        tree.add(new Student("Мельник", "Софія", 3, 10004L, LocalDate.of(2003, 8, 20)));
        tree.add(new Student("Орлов", "Віктор", 1, 10006L, LocalDate.of(2005, 12, 1)));
        tree.add(new Student("Сидорова", "Олена", 4, 10003L, LocalDate.of(2002, 11, 15)));
        tree.add(new Student("Демченко", "Наталія", 2, 10007L, LocalDate.of(2005, 3, 10)));
        tree.add(new Student("Поліщук", "Андрій", 2, 10008L, LocalDate.of(2004, 12, 20)));

        System.out.println("\nВміст дерева до видалення:");
        tree.traverseLevelOrder();

        // Видаляємо студентів 2-го курсу, народжених взимку
        tree.removeByCriteria(2, "зима");

        System.out.println("\nВміст дерева після видалення:");
        tree.traverseLevelOrder();
    }
}
