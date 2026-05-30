package com.myapp.jwipractice.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public User() {}

    public User(String name, String email, String password, Role role) {
        this.name     = name;
        this.email    = email;
        this.password = password;
        this.role     = role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() { // Line 39
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name())); // Line 40
    }

    @Override
    public String getUsername() {                                  // Line 43
        return email;                                              // Line 44
    }

    @Override
    public String getPassword() { return password; }

    // ── Getters & Setters ─────────────────────────────────────

    public Long   getId()       { return id;       }
    public String getName()     { return name;     }
    public String getEmail()    { return email;    }
    public Role   getRole()     { return role;     }

    public void setId(Long id)           { this.id       = id;       }
    public void setName(String name)     { this.name     = name;     }
    public void setEmail(String email)   { this.email    = email;    }
    public void setPassword(String pass) { this.password = pass;     }
    public void setRole(Role role)       { this.role     = role;     }

}
