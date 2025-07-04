package com.patls.emrpt.security;

import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.repositories.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.*;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AuthenticationEventsListener {

    private final EmployeeRepository employeeRepository;

    /*

    @EventListener methods automatically run when Spring publishes these events:

    AuthenticationSuccessEvent on successful login

    AuthenticationFailureBadCredentialsEvent on bad credentials

    In each case we look up the Employee by username:

    On success: set lastLogin to now and reset loginAttempts to 0.

    On failure: increment loginAttempts by 1.

    Marking the methods @Transactional ensures the updates are persisted immediately.
    */

    @EventListener
    @Transactional
    public void onSuccess(AuthenticationSuccessEvent event) {
        String username = event.getAuthentication().getName();
        employeeRepository.findByUsername(username).ifPresent(emp -> {
            emp.setLastLogin(LocalDateTime.now());
            emp.setLoginAttempts(0);
            employeeRepository.save(emp);
        });
    }

    @EventListener
    @Transactional
    public void onFailure(AuthenticationFailureBadCredentialsEvent event) {
        Object principal = event.getAuthentication().getPrincipal();
        if (principal instanceof String username) {
            employeeRepository.findByUsername(username).ifPresent(emp -> {
                emp.setLoginAttempts(emp.getLoginAttempts() + 1);
                employeeRepository.save(emp);
            });
        }
    }
}

