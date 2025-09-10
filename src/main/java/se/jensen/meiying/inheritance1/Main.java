package se.jensen.meiying.inheritance1;

public class Main {
    public static void main(String[] args) {
        /*
        Person person = new Person("John Doe", 30);
        String name1 = person.getName();
        int age1 = person.getAge();

        person.introduce(name1, age1);

        Student student = new Student("Mary Brown", 20, "001");
        String name2 = student.getName();
        int age2 = student.getAge();
        student.introduce(name2, age2);

        String studentId = student.getStudentId();
        student.study(studentId);
        */
        Student student = new Student("Mary Brown", 20, "001", "for the exam");
        student.introduce();

        String studentId = student.getStudentId();
        student.study(studentId);
        student.work();

        Teacher teacher = new Teacher("Bob Smith", 45, "Math");
        teacher.introduce();
        teacher.work();

    }
}
