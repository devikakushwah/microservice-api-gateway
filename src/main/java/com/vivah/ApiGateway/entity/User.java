//package com.vivah.ApiGateway.entity;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.*;
//import lombok.Data;
//import org.hibernate.annotations.CreationTimestamp;
//import org.hibernate.annotations.UpdateTimestamp;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//import java.util.Date;
//import java.util.List;
//
//
//@Data
//@Table(name = "users")
//@Entity
//public class User implements UserDetails {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @Column(nullable = false)
//    private Integer id;
//
//    @Column(nullable = false)
//    private String fullName;
//
//    @Column(unique = true, length = 100, nullable = false)
//    private String email;
//
//    @Column(nullable = false)
//    private String password;
//
//    @CreationTimestamp
//    @Column(updatable = false, name = "created_at")
//    private Date createdAt;
//
//    @UpdateTimestamp
//    @Column(name = "updated_at")
//    private Date updatedAt;
//
////    The method “getAuthorities()” returns the user’s roles list; it is helpful to
////    manage permissions. We return an empty list because we will not cover role-based
////    access control.
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return List.of();
//    }
//
//    @Override
//    public String getPassword() {
//        return password;
//    }
//
////    The method “getUsername()” returns the email address because it is unique information about the user.
//    @Override
//    public String getUsername() {
//        return email;
//    }
//
//    // Getters and setters
//}