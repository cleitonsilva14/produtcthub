package br.com.api.producthub.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    // // private final UsuarioCustomDetailsService usuarioCustomDetailsService;

    // @Bean
    // public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
    //     return configuration.getAuthenticationManager();
    // }

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
    // return httpSecurity
    // .csrf(csrf -> csrf.disable())
    // .authorizeHttpRequests(auth -> auth
    // .requestMatchers(HttpMethod.POST,
    // "/products").hasAnyRole("TI")
    // .requestMatchers(HttpMethod.GET, "/products").permitAll())

    // .httpBasic(Customizer.withDefaults()).build();
    // }

    // @Bean
    // public UserDetailsService userDetailsService(PasswordEncoder
    // passwordEncoder){
    // UserDetails admin = User.withUsername("admin")
    // .password(passwordEncoder.encode("1234"))
    // .roles("ADMIN", "USER")
    // .build();

    // UserDetails user = User.withUsername("user")
    // .password(passwordEncoder.encode("1234"))
    // .roles("USER")
    // .build();

    // UserDetails ti = User.withUsername("ti")
    // .password(passwordEncoder.encode("25"))
    // .roles("TI")
    // .build();

    // return new InMemoryUserDetailsManager(admin, user, ti);
    // }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf(csrf -> csrf.disable()) // Desabilitado para facilitar o uso de APIs REST
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/products").hasRole("TI")
                        .requestMatchers(HttpMethod.GET, "/products", "/usuarios").hasAnyRole("ADMIN", "TI")
                        .anyRequest()
                        .authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
