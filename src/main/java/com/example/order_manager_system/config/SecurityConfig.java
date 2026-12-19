package com.example.order_manager_system.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> 
                auth.anyRequest().permitAll()//.authenticated() //mọi request đều cần xác thực
            )
            .csrf(csrf -> csrf.disable());
            // .oauth2ResourceServer(oauth2 -> 
            //     oauth2.jwt(Customizer.withDefaults())//sử dụng cấu hình mặc định của spring
            // );
        return http.build();
    }

}
