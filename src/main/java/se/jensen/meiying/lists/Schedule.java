package se.jensen.meiying.lists;

// Övning 5: Välj rätt listtyp

import java.util.LinkedList;
import java.util.List;

public class Schedule {
    public static void main(String[] args) {
        List<String> tasks = new LinkedList();
        tasks.add("To talk with the customer");
        tasks.add("To talk with the boss");
        tasks.add("To do a survey about the product");
        tasks.add("To discuss with the workmates");
        tasks.add("To write a report");
        tasks.add("To design the app");
        tasks.add("To develop the app");

        // System.out.println(tasks);

        tasks.addFirst("To meet the customer");
        System.out.println(tasks);

        tasks.removeFirst();
        System.out.println(tasks);


        tasks.addFirst("To book time with the customer");
        System.out.println(tasks);

        tasks.removeFirst();
        System.out.println(tasks);
    }
}
