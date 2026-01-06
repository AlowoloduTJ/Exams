package com.cems.security;

import com.cems.model.Admin;
import com.cems.model.Student;
import com.cems.model.Examiner;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

public class UserPrincipal implements UserDetails {
    private Long id;
    private String username;
    private String email;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;
    private String userType;
    private Map<String, Object> attributes;
    
    public UserPrincipal(Long id, String username, String email, String password,
                        Collection<? extends GrantedAuthority> authorities, String userType) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.authorities = authorities;
        this.userType = userType;
    }
    
    public static UserPrincipal create(Student student) {
        Collection<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_STUDENT")
        );
        return new UserPrincipal(
                student.getId(),
                student.getMatricNumber(),
                student.getEmail(),
                student.getPasswordHash(),
                authorities,
                "STUDENT"
        );
    }
    
    public static UserPrincipal create(Admin admin) {
        Collection<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_ADMIN")
        );
        return new UserPrincipal(
                admin.getId(),
                admin.getUsername(),
                admin.getEmail(),
                admin.getPasswordHash(),
                authorities,
                "ADMIN"
        );
    }
    
    public static UserPrincipal create(Examiner examiner) {
        Collection<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_EXAMINER")
        );
        return new UserPrincipal(
                examiner.getId(),
                examiner.getEmail(),
                examiner.getEmail(),
                examiner.getPasswordHash(),
                authorities,
                "EXAMINER"
        );
    }
    
    public Long getId() {
        return id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getUserType() {
        return userType;
    }
    
    @Override
    public String getUsername() {
        return username;
    }
    
    @Override
    public String getPassword() {
        return password;
    }
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }
    
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
    
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }
    
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
}
