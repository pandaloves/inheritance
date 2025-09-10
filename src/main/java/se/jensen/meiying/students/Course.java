package se.jensen.meiying.students;

// Övning 7: Skapa en liten applikation

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String courseName;
    private List<Student> students;

    public Course(String courseName) {
        this.courseName = courseName;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void printStudent(String studentId) {
        boolean found = false;

        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                System.out.println(student.printInfo());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student with the student id " + studentId + " is not found.");
        }
    }

    public void printStudents() {
        System.out.println("In the course " + courseName +
                ", there are: ");
        for (Student student : students) {
            System.out.println(student.printInfo());
        }
    }
}