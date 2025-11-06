package Level2;

import Entity.Student;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LevelTwo {
    public static final String levelTitleColor = "\u001B[3;30;44m";
    public static final String resetColor = "\u001B[0m";

    public static void mainLevelTwo() {
        System.out.println("\n" + levelTitleColor + "<<<<<< Рівень 2: Пошук елементів >>>>>>" + resetColor);
        BinaryTreeL2 tree = new BinaryTreeL2();

        System.out.println("Додавання елементів...");
        tree.add(new Student("Іванов", "Петро", 3, 10001L, LocalDate.of(2003, 5, 10)));
        tree.add(new Student("Петренко", "Іван", 2, 10005L, LocalDate.of(2004, 1, 25))); // Winter
        tree.add(new Student("Сидорова", "Олена", 4, 10003L, LocalDate.of(2002, 11, 15)));
        tree.add(new Student("Коваленко", "Марія", 2, 10002L, LocalDate.of(2004, 2, 8)));  // Winter
        tree.add(new Student("Орлов", "Віктор", 1, 10006L, LocalDate.of(2005, 12, 1)));
        tree.add(new Student("Мельник", "Софія", 3, 10004L, LocalDate.of(2003, 8, 20)));
        tree.add(new Student("Демченко", "Наталія", 2, 10007L, LocalDate.of(2005, 3, 10))); // Not Winter
        tree.add(new Student("Поліщук", "Андрій", 2, 10008L, LocalDate.of(2004, 12, 20))); // Winter

        System.out.println("\nВміст дерева:");
        tree.traverseLevelOrder();

        // ----------------- Ввід параметрів пошуку з клавіатури -----------------
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nВведіть критерії пошуку:");

        System.out.print("Номер курсу: ");
        int searchCourse = scanner.nextInt();

        System.out.print("Пора року (напр. 'зима'): ");
        // Очищаємо буфер після nextInt()
        scanner.nextLine();
        String searchSeason = scanner.nextLine();

        System.out.println("\nПошук студентів:");
        List<Student> foundStudents = tree.findByCriteria(searchCourse, searchSeason);

        scanner.close();

        if (foundStudents.isEmpty()) {
            System.out.println("Студентів за заданим критерієм не знайдено.");
        } else {
            System.out.println("┌────────┬────────────────────────────────────────────────────────────┐");
            System.out.println("│Знайдено│                      Дані студента                         │");
            System.out.println("├────────┼────────────────────────────────────────────────────────────┤");
            int foundCount = 0;
            for (Student student : foundStudents) {
                foundCount++;
                System.out.printf("│ %-6d │ %-58s │\n", foundCount, student.toString());
            }
            System.out.println("└────────┴────────────────────────────────────────────────────────────┘");
        }
    }
}
