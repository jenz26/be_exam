package com.travelplanner.security;

import com.travelplanner.entity.User;
import com.travelplanner.exception.CredenzialiNonValideException;
import com.travelplanner.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UtenteCorrenteService {

    private final UserRepository userRepository;

    public UtenteCorrenteService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User recuperaUtente() {
        Authentication autenticazione = SecurityContextHolder.getContext().getAuthentication();
        if (autenticazione == null || !autenticazione.isAuthenticated()) {
            throw new CredenzialiNonValideException();
        }

        Object identita = autenticazione.getPrincipal();
        if (!(identita instanceof Long)) {
            throw new CredenzialiNonValideException();
        }

        Long userId = (Long) identita;
        return this.userRepository.findById(userId)
                .orElseThrow(() -> new CredenzialiNonValideException());
    }
}
