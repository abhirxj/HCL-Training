package org.example;

import java.sql.SQLOutput;
import java.util.HashSet;

public class HashSetQues1 {
    public static void main(String[] args) {
        HashSet<Integer> h1 = new HashSet<>();
        HashSet<Integer> h2 = new HashSet<>();
        h1.add(1);
        h1.add(3);
        h1.add(2);
        h1.add(10);
        h1.add(2);
        h1.add(30);

        System.out.println(h1.addAll(h2));
        System.out.println(h1);

//        System.out.println(h1.retainAll(h2));
//        System.out.println(h1);

        HashSet<Integer> difference = new HashSet<>(h1);
        difference.removeAll(h2);
        System.out.println(difference);

    }
}
