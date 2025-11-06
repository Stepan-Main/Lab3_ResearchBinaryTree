package Level2;

import Entity.Node;
import Entity.Student;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeL2 {
    private Node root;

    public BinaryTreeL2() {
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

    // Новий метод для пошуку за критерієм
    public List<Student> findByCriteria(int course, String season) {
        List<Student> results = new ArrayList<>();
        if (root == null) {
            return results;
        }

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            // Перевірка критерію
            boolean isWinter = current.student.isBornInWinter();
            if (current.student.getCourse() == course && isWinter) {
                results.add(current.student);
            }

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        return results;
    }
}
