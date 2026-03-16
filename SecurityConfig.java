package com.employee.login.config;
//Import main Spring Boot classes
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// configuration method to handle Spring security settings
@Configuration
public class SecurityConfig {
// This bean is used for encrypting passwords using BCrypt
@Bean
public BCryptPasswordEncoder passwordEncoder() {
	return new BCryptPasswordEncoder();
}
//Allows unrestricted access to all routes (handled manually by you)
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
http
.csrf().disable() // Disable CSRF for development
.authorizeHttpRequests(auth -> auth
.requestMatchers("/**").permitAll() // Allow all endpoints
.anyRequest().authenticated()
)
.formLogin().disable() // Disable Spring default login page
.httpBasic().disable(); // Disable HTTP Basic Auth
return http.build();
	    }
	}
