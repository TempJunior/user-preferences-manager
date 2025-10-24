package io.tempjunior.user_preference_manager.application.web.controllers;

import io.tempjunior.user_preference_manager.infra.security.SecurityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {
    private final SecurityService securityService;

    public HomeController(SecurityService securityService){
        this.securityService = securityService;
    }

    @GetMapping
    public ResponseEntity<String> teste(){
        var loggedUser = securityService.gettingLoggedUser();
        return ResponseEntity.ok().body("Usuario logado: " + loggedUser);
    }
}
