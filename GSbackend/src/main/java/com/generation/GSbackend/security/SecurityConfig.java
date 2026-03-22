package com.generation.GSbackend.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/*SecurityConfig è una classe di configurazione che dice a Spring Security:

1- Quali endpoint sono pubblici — accessibili da tutti senza login, ad esempio GET /api/products perché chiunque può vedere i prodotti
2- Quali endpoint sono protetti — accessibili solo con un token valido, ad esempio POST /api/products perché solo un admin può aggiungere prodotti
3- Inserisce il JwtAuthFilter nella catena dei filtri — così ogni richiesta viene controllata
4- Disabilita le sessioni — perché con JWT non hai bisogno di sessioni, ogni richiesta porta già il token con sé
5- Configura BCrypt — per hashare le password quando un admin si registra*/

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthFilter;

  
   @Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable()) // Disabilita CSRF per le API REST
        .authorizeHttpRequests(auth -> auth
           .requestMatchers("/api/admins/login").permitAll() // solo il login è pubblico
           .requestMatchers("/api/admins/register").permitAll()
            .anyRequest().authenticated() // tutto il resto richiede autenticazione
        )
       .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
    return http.build();

    // il login è sempre raggiungibile
    // GET prodotti e commenti sono pubblici
    // tutte le altre request richiedono autenticazione
    // l'autenticazione sarà prodotta dal jwtAuthFilter
}

    
}     

