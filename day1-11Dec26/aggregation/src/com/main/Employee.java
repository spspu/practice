package com.main;

public class Employee {
    private int empId;
    private Account empAcc;

    public Employee(int empId) {
        this.empId = empId;
        this.empAcc = new Account(572957295,"sbi");
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public Account getEmpAcc() {
        return empAcc;
    }

    public void setEmpAcc(Account empAcc) {
        this.empAcc = empAcc;
    }

}
