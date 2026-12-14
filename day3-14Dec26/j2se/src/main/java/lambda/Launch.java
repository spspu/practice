package lambda;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Launch {
    static void main(String[] args) {

        //predicate
        Predicate<Integer> p = (i) -> i<18;
        System.out.println(p.test(24));
        //functional
        Function<Integer,String> f = (i) -> "result:"+i*i;
        System.out.println(f.apply(10));
        //consumer
        Consumer<Integer> c = (i) -> System.out.println("age: "+i);
        c.accept(20);
        //supplier
        Supplier<String> s=()->"hello";
        System.out.println(s.get());

    }
}
