
package com.classflow.classflow;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/index.html",
                                "/student.html",
                                "/csrf",
                                "/api/attendance/check-in"
                        ).permitAll()

                        .requestMatchers(
                                "/lecturer.html",
                                "/api/sessions/**",
                                "/api/attendance/*",
                                "/api/students/import"
                        ).hasRole("LECTURER")

                        .anyRequest().denyAll()
                )
                .formLogin(form -> form.permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder,
            @Value("${CLASSFLOW_LECTURER_PASSWORD}")
            String lecturerPassword) {

        if (lecturerPassword == null ||
                lecturerPassword.length() < 12) {
            throw new IllegalStateException(
                    "Lecturer password must be at least 12 characters."
            );
        }

        return new InMemoryUserDetailsManager(
                User.builder()
                        .username("lecturer")
                        .password(
                                passwordEncoder.encode(lecturerPassword)
                        )
                        .roles("LECTURER")
                        .build()
        );
    }
}
