package org.onetoone;

import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    private int empid;
    private String empname;
    @OneToOne(cascade = CascadeType.ALL)
    private Account acc;

    public Employee(int empid, String empname, Account acc) {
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

    public Account getAcc() {
        return acc;
    }

    public void setAcc(Account acc) {
        this.acc = acc;
    }
}
