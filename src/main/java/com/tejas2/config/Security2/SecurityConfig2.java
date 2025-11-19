package com.tejas2.config.Security2;

import com.tejas2.rest.RestController2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig2 {

    private final RestController2 restController2;


    SecurityConfig2(RestController2 restController2) {
        this.restController2 = restController2;
    }
	
	
//	public SecurityFilterChain applyCustomeSecurity(HttpSecurity http) throws Exception	{
//		
//		http.authorizeHttpRequests(auth ->
//		
//			auth.requestMatchers("/example1","/example2").permitAll()
//			.anyRequest()
//			.authenticated())
//		
//		.httpBasic(Customizer.withDefaults())        // postman
//		.formLogin(Customizer.withDefaults());      //browser
//		
//		return http.build();
//		
//	}
	
//	@Bean
//	public SecurityFilterChain applyCusSecurityFilterChain(HttpSecurity http2) throws Exception {
//		
//		http2.authorizeHttpRequests(auth2->
//		
//				auth2.requestMatchers("example1").permitAll()
//				.anyRequest()
//				.authenticated()
//				)
//		.httpBasic(Customizer.withDefaults())
//		.formLogin(Customizer.withDefaults());
//		
//		return http2.build();
//	}
    
    
	@Bean
	public UserDetailsService createUsers() {
		
		UserDetails admin = User.withUsername("Ram").password("{noop}ram@1234").roles("ADMIN").build();
		
		UserDetails user1 = User.withUsername("Aakash").password("{noop}aakash@1234").roles("USER").build();
		
		UserDetails user2 = User.withUsername("ravi").password("{noop}ravi@1234").roles("USER").build();
		
		return new InMemoryUserDetailsManager(admin,user1,user2);
	}
	
	
	
	@Bean
	public SecurityFilterChain applyCustomSecurity(HttpSecurity http) throws Exception {
		//LAmbda expression JAVA 8
		
		http.authorizeHttpRequests(auth->
		
		auth.requestMatchers("/example2","/admin")
		.hasRole("ADMIN")
		.requestMatchers("/exampl1").permitAll()
		.requestMatchers("/user1", "/user2", "/user3").hasRole("USER")
		.requestMatchers("/admin").hasAnyRole("ADMIN","User")
		.anyRequest()
		.authenticated())
		.httpBasic(Customizer.withDefaults())   //postman //angular //react
		.formLogin(Customizer.withDefaults());   //browser
		
		return http.build();
	}
    

}
