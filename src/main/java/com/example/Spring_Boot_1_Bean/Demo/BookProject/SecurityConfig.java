package com.example.Spring_Boot_1_Bean.Demo.BookProject;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http)throws Exception
	{
		http.authorizeRequests()
		.antMatchers("/list","/h2-console", "/actuator/**","/searchBook/**","/booksByQuantity").permitAll()
//		.antMatchers("/add-Book","/save-Book").hasAnyRole("USER","ADMIN")
//		.antMatchers("/deleteBook/**").hasRole("ADMIN")
		.anyRequest().authenticated()
		.and()
		.csrf().disable()
		.headers()
        .frameOptions().sameOrigin()//this is used for h2-console
        .and()
		.formLogin();
	
		return http.build();
	}
	
	
	@Bean
	public PasswordEncoder passworEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	public InMemoryUserDetailsManager userDetailsManager(PasswordEncoder passwordencoder)
	{
		UserDetails user1=User.withUsername("SourabhMag")
				.password(passwordencoder.encode("sourabhmag@18")).roles("USER").build();

		UserDetails Admin1=User.withUsername("ShubhamMag")
				.password(passwordencoder.encode("ShubhamMag@45")).roles("ADMIN").build();

		return new InMemoryUserDetailsManager(user1,Admin1);
	}
}
