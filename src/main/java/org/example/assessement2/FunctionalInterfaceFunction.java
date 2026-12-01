package org.example.assessement2;

import java.util.function.Function;

public class FunctionalInterfaceFunction {
    public static void main(String[] args) {
        Function<Integer,Integer> f = n-> n * n;
        System.out.println(f.apply(4));
        System.out.println(f.apply(5));

        Function<Integer,Integer> multiply = n -> n*2;
        Function<Integer,Integer> add = n -> n + 10;

        Function<Integer,Integer> result =  multiply.andThen(add);

        System.out.println(result.apply(5));

    }
}
