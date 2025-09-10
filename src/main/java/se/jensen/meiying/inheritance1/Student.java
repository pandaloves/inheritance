package se.jensen.meiying.inheritance1;

// Övning 1: Enkel klass och subklass
// Övning 2: @Override (överskuggning på svenska) av metoder

public class Student extends Person {
    private String studentId;
    private String workingWay;

    public Student(String name, int age, String studentId, String workingWay) {
        super(name, age);
        this.studentId = studentId;
        this.workingWay = workingWay;
    }

    public String getStudentId() {
        return this.studentId;
    }

    public String getStudentWorkingWay() {
        return this.workingWay;
    }

    public static void study(String studentId) {
        System.out.println("Student with the studentId " + studentId + " is studying.");
    }

    @Override
    public void introduce() {
        System.out.println("The student's name is " + getName() + " ,age is " + getAge() + " and id is " + getStudentId() + ".");
    }

    public void work() {
        System.out.println("The student " + getName() + " studies " + getStudentWorkingWay() + ".");
    }
}
