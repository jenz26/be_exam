package com.travelplanner.controller;

import com.travelplanner.dto.UserResponse;
import com.travelplanner.entity.User;
import com.travelplanner.service.UserService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/users/me")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public UserResponse trovaProfilo() {
        return creaRisposta(this.userService.trovaProfilo());
    }

    @PatchMapping(value = "/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public UserResponse aggiornaFoto(@RequestPart("foto") MultipartFile foto) {
        return creaRisposta(this.userService.aggiornaFoto(foto));
    }

    private UserResponse creaRisposta(User utente) {
        return new UserResponse(
                utente.getId(), utente.getNome(), utente.getCognome(),
                utente.getEmail(), utente.getRuolo(),
                utente.getDataRegistrazione(), utente.getImmagineProfiloUrl()
        );
    }
}
