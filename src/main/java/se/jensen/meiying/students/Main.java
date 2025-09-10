package se.jensen.meiying.students;

public class Main {
    public static void main(String[] args) {
        Course course = new Course("Java");
        Student student1 = new Student("Bob", "01");
        Student student2 = new Student("Alice", "02");
        Student student3 = new Student("Mia", "03");

        course.addStudent(student1);
        course.addStudent(student2);
        course.addStudent(student3);

        course.printStudent("01");
        course.printStudent("02");
        course.printStudent("03");
        course.printStudent("09");

        course.printStudents();
    }
}
