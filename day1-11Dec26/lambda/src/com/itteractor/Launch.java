package com.itteractor;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Launch {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(2, 9, 7, 4);
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
