package org.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class RolesbaseddbsecurityApplication implements CommandLineRunner {
    @Autowired
    private EmployeeRepo repo;
    @Autowired
    private PasswordEncoder encoder;
    public static void main(String[] args){
        SpringApplication.run(RolesbaseddbsecurityApplication.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        // Only insert if the database is empty to prevent duplicates on restart
        if (repo.count() == 0) {
            Employee employee1 = new Employee("admin", encoder.encode("admin"), "ROLE_ADMIN");
            Employee employee2 = new Employee("member", encoder.encode("member"), "ROLE_MEMBER");

            List<Employee> list = Arrays.asList(employee1, employee2);
            repo.saveAll(list);
        } else {
            System.out.println("Users already exist in DB, skipping initialization.");
        }
    }
}
