package se.jensen.meiying.inheritance1;

// Övning 4: Fler Subklasser

public class Teacher extends Person {
    String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    public String getSubject() {
        return this.subject;
    }

    @Override
    public void introduce() {
        System.out.println("The teachers's name is " + getName() + " and is " + getAge() + " years old.");
    }

    public void work() {
        System.out.println("The teacher " + getName() + " teaches " + getSubject() + ".");
    }

}
