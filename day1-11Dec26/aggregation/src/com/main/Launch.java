package com.main;

public class Launch {
    static void main(String[] args) {
//        Account acc = new Account(50029852, "sbi");
//        Employee employee = new Employee(10,acc);
//        System.out.println(employee.getEmpId()+"-"+employee.getEmpAcc().getAccNo()+"-"+employee.getEmpAcc().getBankName());


        Employee employee = new Employee(10);
        System.out.println(employee.getEmpId()+"-"+employee.getEmpAcc().getAccNo()+"-"+employee.getEmpAcc().getBankName());

    }
}
