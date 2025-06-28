package com.patls.emrpt.security;


import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeUserDetailsService implements UserDetailsService {

    private final EmployeeRepository employeeRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //no need to re‐build a new User here—since the Employee class already implements UserDetails,
        // we can just return it directly. That way all of custom flags (isAccountNonLocked(),
        // isEnabled(), getAuthorities(), etc.) come straight from the entity:

        return employeeRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Employee not found: " + username));
    }
}


//
//import com.patls.emrpt.entities.Employee;
//import com.patls.emrpt.repositories.EmployeeRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.userdetails.*;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class EmployeeUserDetailsService implements UserDetailsService {
//
//    private final EmployeeRepository employeeRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Employee employee = employeeRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("Employee not found: " + username));
//
//        return User.withUsername(employee.getUsername())
//                .password(employee.getPasswordHash())
//                .roles(employee.getRole().getName().name())
//                .accountLocked(false)
//                .accountExpired(false)
//                .credentialsExpired(false)
//                .disabled(!employee.getIsActive())
//                .build();
//    }
//}
//
