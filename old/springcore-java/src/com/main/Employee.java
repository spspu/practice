package com.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component("emp")
public class Employee {

    private Map<Integer,String> books;
    @Autowired    //Optional onwards spring 4.0 version
    public Employee(Map<Integer, String> books) {
        this.books = books;
    }

    public Map<Integer, String> getBooks() {
        return books;
    }
    public void setBooks(Map<Integer, String> books) {
        this.books = books;
    }
}
