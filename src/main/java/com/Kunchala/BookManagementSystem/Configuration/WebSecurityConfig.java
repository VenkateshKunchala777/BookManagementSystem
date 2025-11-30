package com.Kunchala.BookManagementSystem.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
       httpSecurity .csrf(csrf -> csrf.disable());
         httpSecurity.authorizeRequests(
                 auth->auth

                         .requestMatchers("/books/update/**").hasRole("ADMIN")
                         .requestMatchers(HttpMethod.DELETE,"/books/delete/**").hasRole("ADMIN")
                         .requestMatchers(HttpMethod.PUT,"/books/add").hasRole("ADMIN")
                         .requestMatchers(HttpMethod.GET,"/books/**").hasRole("USER")


         ).httpBasic(Customizer.withDefaults());
         return httpSecurity.build();
    }
    @Bean
    UserDetailsService inMemoryUserDetailsService() {
        UserDetails normalUser=User.withUsername("Venky")
                .password(passwordEncoder().encode("Venky123"))
                .roles("USER")
                .build();
        UserDetails admin=User.withUsername("Venkatesh")
                .password(passwordEncoder().encode("Venkatesh123"))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(normalUser,admin);
    }
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
