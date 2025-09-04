package com.cab.config;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletRequest;

@EnableWebSecurity
@Configuration
public class AppConfig {


	
	@Bean
	public SecurityFilterChain securityConfigurationChain(HttpSecurity http) throws Exception {
    http.sessionManagement()
	         .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	         .and()
	        . authorizeHttpRequests()
	         .requestMatchers(HttpMethod.POST, "/api/auth/**").permitAll()
	            .requestMatchers(HttpMethod.GET, "/", "/api/home").permitAll()
	            .anyRequest().authenticated()
	            .and()
	        .addFilterBefore(new JwtTokenValidationFilter(), BasicAuthenticationFilter.class) 
	        .csrf().disable()
	        .cors()
	        .configurationSource(new CorsConfigurationSource() {
				
				@Override
				public CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
	    CorsConfiguration configuration = new CorsConfiguration();
       // configuration.setAllowedOrigins(Arrays.asList("http://localhost:3000", "http://another-origin.com")); 
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE"));
        configuration.setAllowedHeaders(Arrays.asList("*")); 
         //configuration.setAllowedHeaders(Collection.singletonList("*")); 
         configuration.setExposedHeaders(Arrays.asList("Authorization")); 
        configuration.setAllowCredentials(true); 
        configuration.setMaxAge(3600L);
		return configuration; 
				}
       
    }).and().httpBasic().and().formLogin();
		   return http.build();
	}
	
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
