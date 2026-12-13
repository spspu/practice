package org.manytomany;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Account {
    @Id
    private int accno;
    private String bankname;
    @ManyToMany(cascade = CascadeType.ALL)
    private List<Employee> emp;

    public Account(int accno, String bankname) {
        this.accno = accno;
        this.bankname = bankname;
    }

    public Account() {

    }

    public int getAccno() {
        return accno;
    }

    public void setAccno(int accno) {
        this.accno = accno;
    }

    public String getBankname() {
        return bankname;
    }

    public void setBankname(String bankname) {
        this.bankname = bankname;
    }

    public List<Employee> getEmp() {
        return emp;
    }

    public void setEmp(List<Employee> emp) {
        this.emp = emp;
    }
}
