package com.travelplanner.security;

import com.travelplanner.entity.User;
import com.travelplanner.repository.UserRepository;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final JwtAuthenticationEntryPoint authenticationEntryPoint;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository,
            JwtAuthenticationEntryPoint authenticationEntryPoint) {

        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.authenticationEntryPoint = authenticationEntryPoint;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String percorso = request.getServletPath();

        return "POST".equals(request.getMethod())
                && ("/api/auth/login".equals(percorso)
                || "/api/auth/register".equals(percorso));
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorization = request.getHeader("Authorization");

        if (authorization == null) {
            filterChain.doFilter(request, response);
            return;
        }

        if (!authorization.startsWith("Bearer ")) {
            rifiutaRichiesta(request, response);
            return;
        }

        String token = authorization.substring(7);

        Long userId;

        try {
            userId = this.jwtService.verificaTokenERecuperaId(token);
        } catch (JwtException | IllegalArgumentException errore) {
            rifiutaRichiesta(request, response);
            return;
        }

        User utente = this.userRepository.findById(userId)
                .orElse(null);

        if (utente == null) {
            rifiutaRichiesta(request, response);
            return;
        }

        SimpleGrantedAuthority ruolo = new SimpleGrantedAuthority(
                "ROLE_" + utente.getRuolo().name()
        );

        UsernamePasswordAuthenticationToken autenticazione =
                new UsernamePasswordAuthenticationToken(
                        utente.getId(),
                        null,
                        List.of(ruolo)
                );

        SecurityContextHolder.getContext()
                .setAuthentication(autenticazione);

        filterChain.doFilter(request, response);
    }

    private void rifiutaRichiesta(
            HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        SecurityContextHolder.clearContext();

        this.authenticationEntryPoint.commence(
                request,
                response,
                new BadCredentialsException("Token non valido.")
        );
    }
}