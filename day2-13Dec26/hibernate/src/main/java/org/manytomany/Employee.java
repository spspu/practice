package org.manytomany;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Employee {
    @Id
    private int empid;
    private String empname;
    @ManyToMany(cascade = CascadeType.ALL)
    private List<Account> acc;

    public Employee(int empid, String empname, List<Account> acc) {
        this.empid = empid;
        this.empname = empname;
        this.acc = acc;
    }

    public Employee() {

    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public List<Account> getAcc() {
        return acc;
    }

    public void setAcc(List<Account> acc) {
        this.acc = acc;
    }
}
