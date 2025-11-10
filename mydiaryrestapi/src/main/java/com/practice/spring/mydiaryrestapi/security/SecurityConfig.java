package com.practice.spring.mydiaryrestapi.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	@Bean
	public UserDetailsManager userDetailsManger(DataSource dataSource) {
		UserDetailsManager udm = new JdbcUserDetailsManager(dataSource);
		return udm;
	}
	
	/*
	 * @Bean public InMemoryUserDetailsManager userDetailsUDM() {
	 * 
	 * UserDetails user1 =
	 * User.builder().username("user1").password("{noop}user1").roles("MANAGER",
	 * "EMPLOYEE") .build(); UserDetails user2 =
	 * User.builder().username("user2").password("{bcrypt}user2").roles("ADMIN",
	 * "EMPLOYEE") .build(); UserDetails user3 =
	 * User.builder().username("user3").password("{noop}user3").roles("EMPLOYEE").
	 * build(); InMemoryUserDetailsManager imudm = new
	 * InMemoryUserDetailsManager(user1, user2, user3); return imudm; }
	 */
	
	@Bean
	public SecurityFilterChain httpAuthorize(HttpSecurity http) throws Exception {
		
		http.authorizeHttpRequests(
				
				(authorize) -> {
				
					authorize
					.requestMatchers(HttpMethod.DELETE, "/entries/**").hasAuthority("ROLE_ADMIN")
					.requestMatchers(HttpMethod.PUT,"/entries/**").hasAuthority("ROLE_MANAGER")
					.requestMatchers(HttpMethod.GET, "/entries/**").hasAuthority("ROLE_EMPLOYEE")
					.anyRequest().authenticated();
					
				}
				)
		.httpBasic(Customizer.withDefaults())
        .csrf(csrf -> csrf.disable()
        );
		
		
		
		return http.build();
	}

}
