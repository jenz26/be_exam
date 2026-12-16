package com.travelplanner.service;

import com.travelplanner.dto.RegisterRequest;
import com.travelplanner.entity.User;
import com.travelplanner.exception.EmailGiaRegistrataException;
import com.travelplanner.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import com.travelplanner.security.UtenteCorrenteService;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UtenteCorrenteService utenteCorrenteService;
    private final CloudinaryService cloudinaryService;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            UtenteCorrenteService utenteCorrenteService,
            CloudinaryService cloudinaryService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.utenteCorrenteService = utenteCorrenteService;
        this.cloudinaryService = cloudinaryService;
    }

    public User trovaProfilo() {
        return this.utenteCorrenteService.recuperaUtente();
    }

    public User aggiornaFoto(MultipartFile foto) {
        User utente = this.utenteCorrenteService.recuperaUtente();
        String url = this.cloudinaryService.caricaFoto(utente.getId(), foto);
        utente.setImmagineProfiloUrl(url);
        return this.userRepository.saveAndFlush(utente);
    }

    public User registraUtente(RegisterRequest richiesta) {
        String email = richiesta.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        String password = richiesta.password();

        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException(
                    "La password è troppo lunga: il limite è 72 byte."
            );
        }

        if (this.userRepository.existsByEmail(email)) {
            throw new EmailGiaRegistrataException();
        }

        String passwordHash = this.passwordEncoder.encode(password);

        User utente = new User(
                richiesta.nome().trim(),
                richiesta.cognome().trim(),
                email,
                passwordHash
        );

        try {
            return this.userRepository.saveAndFlush(utente);
        } catch (DataIntegrityViolationException errore) {
            if (this.userRepository.existsByEmail(email)) {
                throw new EmailGiaRegistrataException();
            }

            throw errore;
        }
    }
}
