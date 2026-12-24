package app;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.function.IntConsumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class MyStream {
    static void main(String[] args){
        List<Employee> list = List.of(
                new Employee(1, "raju1", "it", 1000),
                new Employee(2, "raju2", "cse", 10000),
                new Employee(3, "raju3", "it", 1000),
                new Employee(4, "raju4", "it", 1000),
                new Employee(5, "raju5", "cse", 1000),
                new Employee(6, "raju6", "it", 1000),
                new Employee(7, "raju7", "it", 1000),
                new Employee(8, "raju8", "civil", 100000),
                new Employee(9, "raju9", "civil", 100000),
                new Employee(10, "raju10", "it", 1000),
                new Employee(11, "raju11", "mech", 50000),
                new Employee(12, "raju12", "mech", 15000)
        );

        //print IT dep employee
        list.stream().filter(emp->emp.getDepartment().equals("it")).forEach(System.out::println);
        //print only names of all
        list.stream().map(emp -> emp.getName()).forEach(System.out::println);
        //print only salary + greater than 50,000
        list.stream().filter(emp->emp.getSalary()>50000).map(emp->emp.getSalary()).forEach(System.out::println);
        //print all distinct department
        list.stream().map(emp->emp.getDepartment()).distinct().forEach(System.out::println);
        //print all employee (skip from starting)
        list.stream().skip(3).forEach(System.out::println);
        //count the number of employee in IT dept
        System.out.println(list.stream().filter(emp->emp.getDepartment().equals("it")).count());
        //check whether any employee salary gt 50,000
        boolean it = list.stream().anyMatch(e -> e.getSalary()==50000);
        System.out.println(it);
        //check whether all employee salary gt 50,000
        boolean it2 = list.stream().allMatch(e -> e.getSalary()==50000);
        System.out.println(it2);
        //create a list<Employee> of IT dept only
        List<Employee> it1 = list.stream().filter(emp -> emp.getDepartment().equals("it")).collect(Collectors.toList());
        System.out.println(it1);
        //summaryStatistics
        IntSummaryStatistics intSummaryStatistics = list.stream().mapToInt(e -> e.getSalary()).summaryStatistics();
        System.out.println(intSummaryStatistics.getMax());
        System.out.println(intSummaryStatistics.getMin());
        System.out.println(intSummaryStatistics.getCount());
        System.out.println(intSummaryStatistics.getAverage());
        System.out.println(intSummaryStatistics.getSum());

        IntSummaryStatistics iss = new IntSummaryStatistics();
        IntStream.of(10, 20, 30, 15).forEach(iss.andThen(System.out::println));
        System.out.println(iss);

    }
}
