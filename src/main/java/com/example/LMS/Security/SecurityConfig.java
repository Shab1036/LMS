//package com.example.LMS.Security;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;
//import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
//import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
////@EnableGlobalMethodSecurity(prePostEnabled = true)
//@EnableMethodSecurity
//public class SecurityConfig {
//
//    @Autowired
//    JwtFilter jwtFilter;
//
//    @Bean
//    public PasswordEncoder passwordEncoder(){
//        return  new BCryptPasswordEncoder();
//    }
//
//    @Autowired
//    CustomUserDetailsService userDetailsService;
//
//    @Bean
//    public DaoAuthenticationProvider authenticationProvider() {
//
//        DaoAuthenticationProvider authProvider =
//                new DaoAuthenticationProvider(userDetailsService);
//
//        authProvider.setPasswordEncoder(passwordEncoder());
//
//        return authProvider;
//    }
//
//
//
//
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf -> csrf.disable())
//                .authenticationProvider(authenticationProvider())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/api/signup", "/api/login","/course/all").permitAll()
//                        .requestMatchers("/api/tutor/**").hasAuthority("ROLE_TUTOR")
//                        .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")
//                        .requestMatchers("/api/student/**").hasAuthority("ROLE_STUDENT")
//                        .requestMatchers("/tasks/assign", "/tasks/review/**",
//                                "/tasks/notify-all", "/tasks/tutor/**")
//                        .hasAnyAuthority("ROLE_TUTOR", "ROLE_ADMIN")
//                        .requestMatchers("/tasks/submit/**", "/tasks/student/**")
//                        .hasAuthority("ROLE_STUDENT")
//                        .requestMatchers("/tests/**", "/results/**", "/course/**")
//                        .hasAnyAuthority("ROLE_TUTOR","ROLE_ADMIN","ROLE_STUDENT")
//                        .anyRequest().authenticated()
//                )
//                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
//
//        return http.build();
//    }
//
//
//
//
////    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
////
////        http.csrf(csrf -> csrf.disable())
////                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
////
////        return http.build();
////    }
//
//
//
//    @Bean
//    public AuthenticationManager authManager(AuthenticationConfiguration authconfig) throws Exception{
//        return authconfig.getAuthenticationManager();
//
//    }
//
//
//
//}


package com.example.LMS.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    JwtFilter jwtFilter;

    @Autowired
    CustomUserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider =
                new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(auth -> auth

                        // PUBLIC — no token needed
                        .requestMatchers(
                                "/api/signup",
                                "/api/login",
                                "/course/all"
                        ).permitAll()

                        // TUTOR + ADMIN only
                        .requestMatchers(
                                "/tasks/assign",
                                "/tasks/review/**",
                                "/tasks/notify-all",
                                "/tasks/tutor/**",
                                "/tests/create",
                                "/tests/upload",
                                "/tests/notify/**"
                        ).hasAnyAuthority("ROLE_TUTOR", "ROLE_ADMIN")

                        // STUDENT only
                        .requestMatchers(
                                "/tasks/submit/**",
                                "/tasks/student/**",
                                "/tests/submit"
                        ).hasAuthority("ROLE_STUDENT")

                        // TUTOR + ADMIN + STUDENT
                        .requestMatchers(
                                "/tests/**",
                                "/results/**",
                                "/course/**",
                                "/api/save-token"
                        ).hasAnyAuthority(
                                "ROLE_TUTOR", "ROLE_ADMIN", "ROLE_STUDENT"
                        )

                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authManager(
            AuthenticationConfiguration authconfig) throws Exception {
        return authconfig.getAuthenticationManager();
    }
}
