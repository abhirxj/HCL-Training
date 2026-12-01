package org.example.assessement2;

import java.sql.SQLOutput;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class FISupplier {
    public static void main(String[] args) {
        Supplier<Integer> randomNumber = () -> new Random().nextInt(100);
        System.out.println(randomNumber.get());


        Supplier<LocalDateTime> curr = () -> {
            return LocalDateTime.now();
        };
        System.out.println(curr.get());

        Function<String,Integer> convert = Integer::parseInt;
        System.out.println(convert.apply("10"));

        List<String> names = Arrays.asList("Lavish" , "Yash" ,"harshit" , "Abhiraj");
        names.sort(String::compareToIgnoreCase);

        System.out.println(names);
    }
}
