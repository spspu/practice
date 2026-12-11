package com.labmda;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Launch {
    static void main(String[] args) {
        //predicate
        Predicate<Integer> p = (i) -> i>18;
        System.out.println(p.test(24));
        //function
        Function<Integer, String> f = (i) -> "square: "+i*i;
        System.out.println(f.apply(10));
        //consumer
        Consumer<String> c = (j) -> System.out.println(j);
        c.accept("rahul");
        //supplier
        Supplier<String> s = () -> "end";
        System.out.println(s.get());
    }
}
