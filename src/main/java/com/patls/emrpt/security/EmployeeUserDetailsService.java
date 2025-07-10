package com.patls.emrpt.security;

import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class EmployeeUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    @Override
    @Cacheable(cacheNames = "users", key = "#username")
    public UserDetails loadUserByUsername(String username) {
        return employeeRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Employee not found: " + username));
    }
//    public UserDetails loadUserByUsername(String username) {
//        //System.out.println("fetching user from database using employeeRepository.findByUsername(username)" );
//        Employee employee = employeeRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("Employee not found: " + username));
//
//        return User.builder()
//                .username(employee.getUsername())
//                .password(employee.getPasswordHash())
//                .authorities("ROLE_" + employee.getRole().getName())
//                .accountLocked(false)
//                .accountExpired(false)
//                .credentialsExpired(false)
//                .disabled(!employee.getIsActive())
//                .build();
//    }
}
