package com.ronak.rolebaselogin.security;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtGenerator jwtGenerator;

    public JwtAuthFilter(JwtGenerator jwtgen) {
        this.jwtGenerator = jwtgen;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest req,
            HttpServletResponse res,
            FilterChain chain
    ) throws ServletException, IOException {

        String header = req.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            chain.doFilter(req, res);
            return;
        }

        String token = header.substring(7);

        // (Optional but recommended) validate token
        if (!jwtGenerator.validateToken(token)) {
            chain.doFilter(req, res);
            return;
        }

        Long userId = jwtGenerator.getUserId(token);
        String username = jwtGenerator.getUsername(token);
        String role = jwtGenerator.getRole(token);

        // ✅ THIS IS THE KEY FIX
        CustomUserDetails userDetails =
                new CustomUserDetails(userId, username, null, role);

        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        userDetails,                 // 👈 NOT String
                        null,
                        userDetails.getAuthorities()
                );

        SecurityContextHolder.getContext().setAuthentication(auth);
        chain.doFilter(req, res);
    }
}
