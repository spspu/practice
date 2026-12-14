package org.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyService implements UserDetailsService {
    @Autowired
    private EmployeeRepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Employee> byUsername = repo.findByUsername(username);
        if (byUsername.isPresent()) {
            Employee employee = byUsername.get();
            System.out.println(employee);
            return new UserDetailsImpl(employee);
        }else
            throw new UsernameNotFoundException("USER NOT FOUND");
    }
}
