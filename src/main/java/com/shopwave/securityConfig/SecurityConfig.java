package com.shopwave.securityConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authorization.AuthoritiesAuthorizationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.DefaultSecurityFilterChain;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.shopwave.Utils.JwtUtil;
import com.shopwave.filter.JwtFilter;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	@Autowired
	private JwtUtil jwtUtils;
	@Autowired
	private JwtFilter jwtFilter;
	@Autowired
	private UserDetailsService userDetails;
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
return	http.csrf(csrf-> csrf.disable()).sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).authorizeRequests(auth-> auth.requestMatchers("/user/sign-up","/user/login","/seller/sign-up","/seller/login","/cloudinary/upload").permitAll().requestMatchers("/user/**").hasRole("USER").requestMatchers("/seller/**","/product/**").hasRole("SELLER").anyRequest().authenticated()).addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class).build();

}
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception{
	return	 http.getSharedObject(AuthenticationManagerBuilder.class).userDetailsService(userDetails).passwordEncoder(passwordEncoder()).and().build();

	}
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
