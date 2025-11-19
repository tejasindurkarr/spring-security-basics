<h1 align="center">🔥 Spring Security – Basics 🔥</h1>

<h3 align="center">Authentication • Authorization • Role-Based Access • Password Encoding</h3>


@Bean
public SecurityFilterChain customSecurity(HttpSecurity http) throws Exception {

    http.authorizeHttpRequests(auth -> 
        auth.requestMatchers("/welcome", "/public").permitAll()
            .requestMatchers("/admin").hasRole("ADMIN")
            .anyRequest().authenticated()
    )
    .httpBasic()        // For Postman, Angular, React
    .and()
    .formLogin();       // For browser

    return http.build();
}


📚 9. Folder Structure
src/
 ├── main/java
 │    └── com.tejas2
          └──com.tejas2.rest
 │               ├── ConfigSecurity.java
 │               ├── RestController.java
 │      ├── service
 │      ├── entity
 │      └── repo
 └── main/resources
      ├── application.properties
