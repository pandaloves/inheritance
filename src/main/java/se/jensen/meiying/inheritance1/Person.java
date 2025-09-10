package se.jensen.meiying.inheritance1;

// Övning 1: Enkel klass och subklass
// Övning 3: Abstrakta Superklasser

public abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /*
    public void introduce(String name, int age) {
        System.out.println("The name is " + name + "and the age is " + age + ".");
    }
    */

    public abstract void introduce();

    public abstract void work();

}
