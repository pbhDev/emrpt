package com.patls.emrpt.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "employees")
// --- FIX: Replace @Data with specific annotations ---
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
// --- FIX: Exclude the relationship from toString() to prevent recursion ---
@ToString(exclude = "role")
public class Employee implements UserDetails {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    // This was nullable=false, which is unusual for a middle name. I've made it nullable.
    @Column(name = "middle_name", length = 100)
    private String middleName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "username", nullable = false, unique = true, length = 100)
    private String username;

    @Column(name = "password_hash", nullable = false, columnDefinition = "TEXT")
    private String passwordHash;

    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    @Column(name = "login_attempts")
    private Integer loginAttempts = 0;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 10)
    private Gender gender;

    @ManyToOne(fetch = FetchType.LAZY) // Eager fetching here can also cause issues. LAZY is safer.
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum Gender {
        MALE, FEMALE, OTHER
    }

    // --- UserDetails methods (These are perfectly fine) ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Prefix with ROLE_ if your security config expects it
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.getName().name()));
    }

    @Override
    public String getPassword() {
        return passwordHash;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Example: lock account after 5 failed attempts
        return loginAttempts < 5;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return isActive;
    }
}


//package com.patls.emrpt.entities;
//
//import jakarta.persistence.*;
//import lombok.*;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.Collection;
//import java.util.List;
//import java.util.UUID;
//
//@Entity
//@Table(name = "employees")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class Employee implements UserDetails {
//
//    @Id
//    @GeneratedValue
//    private UUID id;
//
//    @Column(name = "first_name", nullable = false, length = 100)
//    private String firstName;
//
//    @Column(name = "middle_name", nullable = false, length = 100)
//    private String middleName;
//
//    @Column(name = "last_name", nullable = false, length = 100)
//    private String lastName;
//
//    @Column(name = "username", nullable = false, unique = true, length = 100)
//    private String username;
//
//    @Column(name = "password_hash", nullable = false, columnDefinition = "TEXT")
//    private String passwordHash;
//
//    @Column(name = "last_login")
//    private LocalDateTime lastLogin;
//
//    @Column(name = "login_attempts")
//    private Integer loginAttempts = 0;
//
//    @Column(name = "date_of_birth")
//    private LocalDate dateOfBirth;
//
//    @Column(name = "email", length = 150)
//    private String email;
//
//    @Column(name = "phone", length = 20)
//    private String phone;
//
//    @Enumerated(EnumType.STRING)
//    @Column(name = "gender", length = 10)
//    private Gender gender;
//
//    //    @Setter(AccessLevel.NONE)  // disable Lombok’s automatic setter for this field
//    @ManyToOne
//    @JoinColumn(name = "role_id", nullable = false)
//    private Role role;
//
//    @Column(name = "is_active", nullable = false)
//    private Boolean isActive = true;
//
//    @CreationTimestamp
//    private LocalDateTime createdAt;
//
//    @UpdateTimestamp
//    private LocalDateTime updatedAt;
//
//    public enum Gender {
//        MALE, FEMALE, OTHER
//    }
//
//    // --- UserDetails methods ---
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        // Prefix with ROLE_ if your security config expects it
//        return List.of(new SimpleGrantedAuthority("ROLE_" + role.getName().name()));
//    }
//
//    @Override
//    public String getPassword() {
//        return passwordHash;
//    }
//
//    @Override
//    public boolean isAccountNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isAccountNonLocked() {
//        // Example: lock account after 5 failed attempts
//        return loginAttempts < 5;
//    }
//
//    @Override
//    public boolean isCredentialsNonExpired() {
//        return true;
//    }
//
//    @Override
//    public boolean isEnabled() {
//        return isActive;
//    }
//}
//
