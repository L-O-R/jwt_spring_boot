package com.myapp.jwipractice.security;

import com.myapp.jwipractice.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.stereotype.Service;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) { // Line 13
        this.userRepository = userRepository;                     // Line 14
    }

    @Override
    public UserDetails loadUserByUsername(String email)           // Line 18
            throws UsernameNotFoundException {                    // Line 19

        return userRepository.findByEmail(email)                  // Line 21
                .orElseThrow(() -> new UsernameNotFoundException( // Line 22
                        "User not found: " + email));             // Line 23
    }
}
