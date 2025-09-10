package se.jensen.meiying.lists;

// Övning 3: Testa en Otypad Lista

import java.util.ArrayList;
import java.util.List;

public class Greeting {
    public static void main(String[] args) {
        List greeting = new ArrayList();
        greeting.add("Hello!");
        greeting.add(2005);

        String text = (String) greeting.get(0);
        Integer year = (Integer) greeting.get(1);

        System.out.println(text + " " + year);
    }
}
