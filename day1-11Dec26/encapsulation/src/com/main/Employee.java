package com.main;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Employee {

    private int id;
    private String name;
    private String address;

    public Employee(){

    }


    public Employee(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    public List<?> display(){
        System.out.print("Enter Pin: ");
        Scanner obj=new Scanner(System.in);
        int pin=obj.nextInt();
        if (pin == 1111) {
            List<? extends Serializable> list = Arrays.asList(getId(), getName(), getAddress());
            return list;
        }else
            throw new InvalidPinException("Pin doesn't match");
    }
}
