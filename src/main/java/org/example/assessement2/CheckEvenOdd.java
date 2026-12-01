package org.example.assessement2;


import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class CheckEvenOdd {
    public static void main(String[] args) {
//        Predicate<Integer> isEven = n-> n%2 == 0;
//        System.out.println(isEven.test(10));
//        System.out.println(isEven.test(9));

        Predicate<Double> eligible = p -> p >= 60;
//        System.out.println(eligible.test(76.89));
//        System.out.println(eligible.test(45.55));

        Predicate<Integer> p1 = n-> n%2 == 0;
        Predicate<Integer> p2 = n-> n > 100;

        Predicate<Integer> result = p1.and(p2);
        System.out.println(result.test(100));
        System.out.println(result.test(110));

        List<Integer> numbers = Arrays.asList(10,15,20,20,25,30,35);
        Predicate<Integer> isEven = n -> n%2 == 0;

        numbers.stream()
                .filter(isEven)
                .forEach(System.out::println);

    }
}
