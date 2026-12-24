package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Supplier;

public class MethodReference {
    static void main(String[] args) {
        //Method 1 : static method
        Calculator c = Math::max;
        System.out.println(c.calculate(7,5));

        //Method 2 : instance method of particular parameter
        String name="ramu";
        Supplier<String> s=name::toUpperCase;
        System.out.println(s.get());

        //Method 3 : instance method of arbitrary parameter
        String name1 = "kaju";
        String name2 = "maju";
        Function<String,String> f=String::toUpperCase;
        System.out.println(f.apply(name1));
        System.out.println(f.apply(name2));

        //Method 4 : constructor calling
        Supplier<ArrayList<String>> s1 = ArrayList::new;
        System.out.println(s1.getClass());

        Function<Integer,ArrayList<String>> f1=ArrayList::new;
        System.out.println(f1.apply(10));


    }
}
