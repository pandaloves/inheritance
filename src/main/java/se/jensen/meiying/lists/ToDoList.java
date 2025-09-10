package se.jensen.meiying.lists;

// Övning 6: Implementera en LinkedList

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class ToDoList {
    public static void main(String[] args) {
        boolean finishedTasks = false;

        List<String> toDoList = new LinkedList();
        toDoList.add("To finish the Landing page");
        toDoList.add("To finish the Shopping page");
        toDoList.add("To finish the Payment page");

        Scanner scanner = new Scanner(System.in);

        while (!finishedTasks) {
            System.out.println("My tasks to finish:");
            for (int i = 0; i < toDoList.size(); i++) {
                System.out.println((i + 1) + ". " + toDoList.get(i));
            }

            if (toDoList.isEmpty()) {
                System.out.println("I have finished all the tasks.");
                finishedTasks = true;
            } else {
                System.out.println("Enter the number of the finished task:");
                int task = scanner.nextInt();

                if (task >= 1 && task <= toDoList.size()) {
                    toDoList.remove(task - 1);
                } else {
                    System.out.println("Invalid task number!");
                }
            }
        }

        scanner.close();
    }
}