package org.main;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.crypto.SecretKey;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

@SpringBootApplication
public class JwtsecurityApplication implements CommandLineRunner {
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private EmployeeRepo repo;

    public static void main(String[] args) {
        SpringApplication.run(JwtsecurityApplication.class, args);
//        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS512);
//        String encodedKey = Base64.getEncoder().encodeToString(key.getEncoded());
//        System.out.println("key: "+encodedKey);
    }

    @Override
    public void run(String... args) throws Exception {
        if (repo.count()==0){
            Employee employee1 = new Employee("admin", encoder.encode("admin"), "ROLE_ADMIN");
            Employee employee2 = new Employee("member", encoder.encode("member"), "ROLE_MEMBER");
            List<Employee> list = Arrays.asList(employee1, employee2);
            repo.saveAll(list);
            System.out.println("username & password saved in db");
        }else
            System.out.println("username & password not present in db");
    }
}
