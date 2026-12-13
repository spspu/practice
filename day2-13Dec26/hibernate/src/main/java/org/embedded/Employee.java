package org.embedded;

import jakarta.persistence.Embedded;

class Employee {

    private int empid;
    private String empname;
    @Embedded
    private Address empaddress;

    public Employee(String empname, Address empaddress) {
        this.empname = empname;
        this.empaddress = empaddress;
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

    public Address getEmpaddress() {
        return empaddress;
    }

    public void setEmpaddress(Address empaddress) {
        this.empaddress = empaddress;
    }
}