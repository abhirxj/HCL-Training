package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

@java.lang.FunctionalInterface
interface myInterface{
    int add(int a,int b);
}
interface JustShow{
    void show();
}

public class FunctionalInterface  {
    public static void main(String[] args) {

        myInterface fi = (a,b) -> a + b;

        JustShow js = () -> {
            System.out.println("Hello from JustShow Interface");
        };

        System.out.println(fi.add(3,4));
        js.show();


        ArrayList<Integer> al = new  ArrayList<>(Arrays.asList(1,2,3,4,5));
        al.forEach(num -> System.out.print(num+" "));
        System.out.println();

        Predicate<Integer> p = n-> n > 10;
        System.out.println(p.test(6));

        Consumer<String> c = s -> {
            System.out.println(s);
        };
        c.accept("lavish ");

        Supplier<Integer> sup = () -> 100;
        System.out.println(sup.get());

        Function<Integer,Integer> f = (n) -> n*n;
        System.out.println(f.apply(4));

    }

}
