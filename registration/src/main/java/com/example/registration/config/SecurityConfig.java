//package com.example.registration.config;
//
//import org.keycloak.adapters.KeycloakConfigResolver;
//import org.keycloak.adapters.springboot.KeycloakSpringBootConfigResolver;
//import org.keycloak.adapters.springsecurity.KeycloakSecurityComponents;
//import org.keycloak.adapters.springsecurity.authentication.KeycloakAuthenticationProvider;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.core.authority.mapping.SimpleAuthorityMapper;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//@ComponentScan(basePackageClasses = KeycloakSecurityComponents.class)
//public class SecurityConfig {
//
//    // Let Spring Boot read Keycloak configuration from application.properties
//    @Bean
//    public KeycloakConfigResolver keycloakConfigResolver() {
//        return new KeycloakSpringBootConfigResolver();
//    }
//
//    // Keycloak Authentication Provider
//    @Bean
//    public KeycloakAuthenticationProvider keycloakAuthenticationProvider() {
//        KeycloakAuthenticationProvider provider = new KeycloakAuthenticationProvider();
//        provider.setGrantedAuthoritiesMapper(new SimpleAuthorityMapper()); // map roles properly
//        return provider;
//    }
//
//    // Spring AuthenticationManager
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
//        return authConfig.getAuthenticationManager();
//    }
//
//    // SecurityFilterChain
//    @Bean
//    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http
//                .authorizeHttpRequests(authorize -> authorize
//                        .requestMatchers("/public/**").permitAll()       // public endpoints
//                        .requestMatchers("/api/login").permitAll()       // login endpoint
//                        .requestMatchers("/api/hello").authenticated()   // hello requires valid token
//                        .anyRequest().authenticated()                     // all other endpoints require login
//                )
//                .csrf(csrf -> csrf.disable())                        // disable CSRF for APIs
//                .oauth2ResourceServer(oauth2 -> oauth2.jwt());       // use JWT from Keycloak
//
//        return http.build();
//    }
//}



package com.example.registration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http
                    .authorizeHttpRequests(authorize -> authorize
                            .requestMatchers("/api/public").permitAll()       // public endpoints
                             // require valid token
                            .anyRequest().authenticated()
                    )
                    .csrf(csrf -> csrf.disable())                        // disable CSRF for APIs
                    .oauth2ResourceServer(oauth2 -> oauth2.jwt());       // validate JWT from Keycloak

            return http.build();
        }
    }