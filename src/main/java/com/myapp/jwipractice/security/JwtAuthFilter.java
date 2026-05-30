package com.myapp.jwipractice.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component                                                        // Line 16
public class JwtAuthFilter extends OncePerRequestFilter {         // Line 17

    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;

    public JwtAuthFilter(JwtService jwtService,
                         UserDetailsServiceImpl userDetailsService) {
        this.jwtService       = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(                              // Line 28
                                                                  @NonNull HttpServletRequest request,
                                                                  @NonNull HttpServletResponse response,
                                                                  @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");   // Line 34

        if (authHeader == null || !authHeader.startsWith("Bearer ")) { // Line 36
            filterChain.doFilter(request, response);              // Line 37
            return;                                               // Line 38
        }

        String token    = authHeader.substring(7);                // Line 41
        String username = jwtService.extractUsername(token);      // Line 42

        if (username != null &&                                   // Line 44
                SecurityContextHolder.getContext()
                        .getAuthentication() == null) {

            UserDetails userDetails =                             // Line 48
                    userDetailsService.loadUserByUsername(username);

            if (jwtService.isTokenValid(token, userDetails)) {   // Line 51

                UsernamePasswordAuthenticationToken authToken =   // Line 53
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                authToken.setDetails(                             // Line 60
                        new WebAuthenticationDetailsSource()
                                .buildDetails(request));

                SecurityContextHolder.getContext()                // Line 64
                        .setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);                  // Line 68
    }
}