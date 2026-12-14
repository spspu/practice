package com.bean;

import java.util.List;
import java.util.Map;

//collection injection
public class Employee {

    private Map<String,Account> map;

    public Employee(){

    }

    public Employee(Map<String, Account> map) {
        this.map = map;
    }

    public Map<String, Account> getMap() {
        return map;
    }

    public void setMap(Map<String, Account> map) {
        this.map = map;
    }
}
