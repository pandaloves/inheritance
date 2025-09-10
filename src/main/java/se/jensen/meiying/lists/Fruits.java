package se.jensen.meiying.lists;

// Övning 1: Skapa en Lista

import java.util.ArrayList;
import java.util.List;

public class Fruits {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("banana");
        fruits.add("orange");
        fruits.add("lemon");
        fruits.add("watermelon");
        fruits.add("pear");
        fruits.add("peach");
        String fruit1 = fruits.get(0);
        String fruit2 = fruits.get(2);
        String fruit3 = fruits.get(fruits.size() - 1);

        System.out.println(fruit1 + ", " + fruit2 + ", " + fruit3);

        /*
       // Övning 4: Använda Enhanced For Loop (foreach
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        */

        // Övning 2: Använda andra List-metoder
        fruits.set(1, "Grape");
        fruits.remove(0);

        System.out.println(fruits);

        // Övning 4: Använda Enhanced For Loop (foreach
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

    }
}
