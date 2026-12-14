package org.example.springdatajpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Crud {
    @Autowired
    private EmployeeRepo repo;

    public void dataInsert(String name, String address){
        Employee employee=new Employee(name,address);
        repo.save(employee);
        System.out.println("data inserted successfully");
    }
    public void dataRead(){
        List<Employee> all = repo.findAll();
        for (Employee e : all) {
            System.out.println(e.getId()+"-"+e.getName()+"-"+e.getAddress());
        }
    }

    public void dataUpdate(int id, String name, String address){
        Optional<Employee> byId = repo.findById(id);
        Employee employee = byId.get();
        if(employee != null){
            employee.setName(name);
            employee.setAddress(address);
            repo.save(employee);
            System.out.println("data updated successfully");
        }else
            System.out.println("data not found, pls retry");
    }

    public void dataDelete(int id){
        Optional<Employee> byId = repo.findById(id);
        Employee employee = byId.get();
        if (employee != null) {
            repo.delete(employee);
            System.out.println("data deleted successfully");
        }else
            System.out.println("data not found, pls retry");
    }
}
