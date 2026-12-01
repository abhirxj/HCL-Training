package org.example;

import java.util.ArrayList;

public class ArrayListQues1 {
    public static void main(String[] args) {
        ArrayList<String> al= new ArrayList<>();
        al.add("Abhiraj");
        al.add("Harshit");
        al.add("Divyanshu");
        al.add("Lavish");

        System.out.println(al.size());
        System.out.println(al.get(2));
        System.out.println(al.remove("lavish"));
        System.out.println(al.contains("Abhiraj"));

        System.out.println(al);




    }
}
