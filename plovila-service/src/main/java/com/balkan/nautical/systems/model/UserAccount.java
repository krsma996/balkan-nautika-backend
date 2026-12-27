package com.balkan.nautical.systems.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Entity
@Table(name = "user_account")
@NoArgsConstructor
@Getter
@Setter
public class UserAccount  extends BaseEntity {

	private static final long serialVersionUID = 8560150125645532916L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "email_address")
    private String emailAddress;  
    @Column(name = "active", nullable = false)
    private Boolean active = Boolean.TRUE; 
    @Column(name = "keycloak_id", nullable = false, unique = true, updatable = false)
    private String keycloakId;
    @Column(name = "username", nullable = false)
    private String username;
    @Column(name = "email_verified", nullable = false)
    private boolean emailVerified;
    @Column(name = "last_login_at")
    private Instant lastLoginAt;    
    @Column(name = "phone")
    private String phone;
    @Column(name = "city")
    private String city;
    @Column(name = "country_code", length = 2)
    private String countryCode;
    @Column(name = "avatar_url")
    private String avatarUrl;
    @Column(name = "bio")
    private String bio;
    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserInRole> userInRoles = new HashSet<>();
     
}
