//package com.example.oranium.EcommerceProjectFinal.Config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                // Disable CSRF for simplicity (optional, remove in production)
//                .csrf(csrf -> csrf.disable())
//
//                // Configure URL access rules
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/userLogin", "/register", "/css/**", "/js/**").permitAll() // allow public pages
//                        .anyRequest().authenticated() // all other pages need authentication
//                )
//
//                // Configure form login
//                .formLogin(form -> form
//                        .loginPage("/userLogin") // your custom login page
//                        .permitAll()             // allow everyone to access login page
//                )
//
//                // Configure logout
//                .logout(logout -> logout.permitAll());
//
//        return http.build();
//    }
//}
