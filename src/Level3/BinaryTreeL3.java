package Level3;

import Entity.Node;
import Entity.Student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeL3 {
    private Node root;

    public BinaryTreeL3() {
        this.root = null;
    }

    public void add(Student student) {
        Node newNode = new Node(student);
        if (root == null) {
            root = newNode;
            System.out.println("Додано кореневий елемент: " + student.getStudentId());
            return;
        }
        Node current = root;
        while (true) {
            if (student.getStudentId() < current.student.getStudentId()) {
                if (current.left == null) {
                    current.left = newNode;
                    System.out.println("Додано елемент ліворуч: " + student.getStudentId());
                    return;
                }
                current = current.left;
            } else if (student.getStudentId() > current.student.getStudentId()) {
                if (current.right == null) {
                    current.right = newNode;
                    System.out.println("Додано елемент праворуч: " + student.getStudentId());
                    return;
                }
                current = current.right;
            } else {
                System.out.println("Елемент з ID " + student.getStudentId() + " вже існує. Додавання скасовано.");
                return;
            }
        }
    }

    public void traverseLevelOrder() {
        if (root == null) {
            System.out.println("Дерево порожнє.");
            return;
        }

        System.out.println("┌─────┬────────────────────────────────────────────────────────────┐");
        System.out.println("│Вузол│                      Дані студента                         │");
        System.out.println("├─────┼────────────────────────────────────────────────────────────┤");

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int nodeCount = 0;
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            nodeCount++;

            System.out.printf("│ %-3d │ %-58s │\n", nodeCount, current.student.toString());

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        System.out.println("└─────┴────────────────────────────────────────────────────────────┘");
    }

    // Допоміжний метод для видалення одного вузла за ключем
    private Node removeNode(Node current, long studentId) {
        if (current == null) {
            return null;
        }
        if (studentId < current.student.getStudentId()) {
            current.left = removeNode(current.left, studentId);
        } else if (studentId > current.student.getStudentId()) {
            current.right = removeNode(current.right, studentId);
        } else {
            // Вузол знайдено. Тепер обробляємо випадки видалення.
            // Випадок 1: Вузол без дочірніх вузлів або з одним дочірнім
            if (current.left == null) {
                return current.right;
            } else if (current.right == null) {
                return current.left;
            }
            // Випадок 2: Вузол з двома дочірніми вузлами
            // Знаходимо найменший елемент у правому піддереві
            Student smallestValue = findSmallestValue(current.right);
            current.student = smallestValue;
            current.right = removeNode(current.right, smallestValue.getStudentId());
        }
        return current;
    }

    // Допоміжний метод для пошуку найменшого елемента в піддереві
    private Student findSmallestValue(Node root) {
        return root.left == null ? root.student : findSmallestValue(root.left);
    }

    // Метод для видалення вузлів за критерієм
    public void removeByCriteria(int course, String season) {
        List<Student> studentsToRemove = new ArrayList<>();
        // Спочатку знаходимо всіх студентів, що відповідають критерію
        Queue<Node> queue = new LinkedList<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            boolean isWinter = current.student.isBornInWinter();
            if (current.student.getCourse() == course && isWinter) {
                studentsToRemove.add(current.student);
            }
            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }

        // Потім видаляємо їх по одному
        System.out.println("\nВидалення елементів за критерієм...");
        for (Student student : studentsToRemove) {
            System.out.println("Видаляємо студента: " + student.toString());
            root = removeNode(root, student.getStudentId());
        }
    }
}
