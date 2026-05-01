package com.javadev.auth.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class AppSecurityConfiguration {

    @Bean
    public UserDetailsManager userDetailsManager() {

        UserDetails u1 = User.builder()
                .username("user1")
                .password("{noop}admin123")
                .roles("STUDENT")
                .build();

        UserDetails u2 = User.builder()
                .username("user2")
                .password("{noop}admin1")
                .roles("TEACHER")
                .build();

        UserDetails u3 = User.builder()
                .username("user3")
                .password("{noop}admin")
                .roles("TEACHER", "ADMIN")
                .build();

        return new InMemoryUserDetailsManager(u1, u2, u3);
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable);

        http.authorizeHttpRequests(configurer -> configurer
                .requestMatchers(HttpMethod.GET, "/api/students")
                .hasAnyRole("STUDENT", "TEACHER", "ADMIN")

                .requestMatchers(HttpMethod.GET, "/api/students/**")
                .hasAnyRole("STUDENT", "TEACHER", "ADMIN")

                .requestMatchers(HttpMethod.POST, "/api/students")
                .hasRole("TEACHER")

                .requestMatchers(HttpMethod.PATCH, "/api/students/**")
                .hasRole("TEACHER")

                .requestMatchers(HttpMethod.DELETE, "/api/students/**")
                .hasRole("ADMIN")
        );

        http.httpBasic(Customizer.withDefaults());

        return http.build();
    }
}