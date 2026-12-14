package org.main.tokenbasedsecurity;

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
public class TokenbasedsecurityApplication implements CommandLineRunner {
    @Autowired
    private EmployeeRepo repo;
    @Autowired
    private PasswordEncoder encoder;

    public static void main(String[] args) {
        SpringApplication.run(TokenbasedsecurityApplication.class, args);
//        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS512);
//        String encodedKey = Base64.getEncoder().encodeToString(key.getEncoded());
//        System.out.println("key: "+encodedKey);
    }

    @Override
    public void run(String... args) throws Exception {
        if(repo==null){
            Employee employee1 = new Employee("admin", encoder.encode("admin"), "ROLE_ADMIN");
            Employee employee2 = new Employee("member", encoder.encode("member"), "ROLE_MEMBER");
            List<Employee> list =  Arrays.asList(employee1, employee2);
            repo.saveAll(list);
        }else
            System.out.println("username & password already present");
    }
}
