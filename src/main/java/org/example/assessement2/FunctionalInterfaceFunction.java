package org.example.assessement2;

import java.util.function.Function;

public class FunctionalInterfaceFunction {
    public static void main(String[] args) {
        Function<Integer,Integer> f = n-> n * n;
        System.out.println(f.apply(4));
        System.out.println(f.apply(5));


    }
}
