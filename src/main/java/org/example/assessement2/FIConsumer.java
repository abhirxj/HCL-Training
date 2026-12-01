package org.example.assessement2;

import java.util.function.Consumer;

class Student{
    String name;
    int age;
    Student(String name,int age){
        this.name = name;
        this.age = age;
    }

}
public class FIConsumer {
    public static void main(String[] args) {
        Consumer<Student> display = s -> {
            System.out.println("Name:" + s.name);
            System.out.println("Age:" + s.age);

        };
        Student s = new Student("Abhiraj",22);
        display.accept(s);
    }
}
