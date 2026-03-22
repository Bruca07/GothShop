package com.generation.GSbackend.security;

import java.io.IOException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// questa classe è il filtro che intercetta ogni richiesta HTTP e controlla se il token è valido.
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter  {

 @Autowired
    private JwtService jwtService;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        // 1. controllo se c'è il token nella richiesta
        String authHeader = request.getHeader("Authorization");

        // 2. Se non c'è il token lascio passare la richiesta magari è una richiesta
        //pubblica come il login
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. Estraggo il token e controllo il proprietario del token
        String token = authHeader.substring(7);

        // 4. Estraggo l'username dal token
        String username = jwtService.extractUsername(token);

        // 5. Se l'username esiste e non c'è già un'autenticazione attiva
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // 6. Carico l'utente dal database
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // 7. Se il token è valido autentico l'utente
            if (jwtService.isTokenValid(token)) {
                UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 8. Lascio continuare la richiesta verso il controller.
        filterChain.doFilter(request, response);
    }
}

