package Entity;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class Student {
    private String lastName;
    private String firstName;
    private int course;
    private long studentId; // unsigned long is not a thing in Java, so we use long.
    private LocalDate dateOfBirth;

    public Student(String lastName, String firstName, int course, long studentId, LocalDate dateOfBirth) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.course = course;
        this.studentId = studentId;
        this.dateOfBirth = dateOfBirth;
    }

    public long getStudentId() {
        return studentId;
    }

    public int getCourse() {
        return course;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    // Перевірка чи народився студент взимку
    public boolean isBornInWinter() {
        Month month = dateOfBirth.getMonth();
        return month == Month.DECEMBER || month == Month.JANUARY || month == Month.FEBRUARY;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return String.format("%s %s (Курс %d, ID: %d, Д.Н.: %s)",
                lastName, firstName, course, studentId, dateOfBirth.format(formatter));
    }
}
