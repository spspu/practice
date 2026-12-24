package app;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Lambda {
    static void main(String[] args) {
        //predicate
        Predicate<Integer> p=(age)->age>18;
        System.out.println("Voting Eligible: "+p.test(20));
        //functional
        Function<String,String> f=(msg)-> msg+"Good Morning!";
        System.out.println(f.apply("Helooo "));
        //consumer
        Consumer<String> c=(msg)-> System.out.println(msg);
        c.accept("Helooo, Chandu");
        //supplier
        Supplier<String> s=()->"Hello, Chandu";
        System.out.println(s.get());

    }
}
