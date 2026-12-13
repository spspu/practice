package org.onetomany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Account {
    @Id
    private int accno;
    private String bankname;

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
}
