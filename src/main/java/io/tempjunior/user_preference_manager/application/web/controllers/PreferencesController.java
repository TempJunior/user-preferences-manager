package io.tempjunior.user_preference_manager.application.web.controllers;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferenceRequestDTO;
import io.tempjunior.user_preference_manager.application.dtos.response.PreferenceResponseDTO;
import io.tempjunior.user_preference_manager.domain.entities.Preference;
import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import io.tempjunior.user_preference_manager.domain.services.UserAccountService;
import io.tempjunior.user_preference_manager.domain.services.impl.PreferenceServiceImpl;
import io.tempjunior.user_preference_manager.infra.security.SecurityService;
import io.tempjunior.user_preference_manager.resources.repository.UserAccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.rmi.AccessException;

@RestController
@RequestMapping("preferences")
public class PreferencesController {

    protected final PreferenceServiceImpl preferenceService;
    protected final SecurityService securityService;
    protected final UserAccountRepository userAccountRepository;

    public PreferencesController(PreferenceServiceImpl preferenceService, SecurityService securityService, UserAccountRepository userAccountRepository){
        this.userAccountRepository = userAccountRepository;
        this.securityService = securityService;
        this.preferenceService = preferenceService;
    }

    @PostMapping("/create")
    public ResponseEntity<PreferenceResponseDTO> create(@RequestBody PreferenceRequestDTO preferenceRequest) throws AccessException {
        Long loggedUserId = securityService.gettingLoggedUser();

        UserAccount userAccount = userAccountRepository.findById(loggedUserId)
                .orElseThrow(() -> new RuntimeException("User not found - Preference Controller."));

        Preference preference = new Preference(userAccount, preferenceRequest);
        preferenceService.create(preference);
        return ResponseEntity.status(HttpStatus.CREATED).body(new PreferenceResponseDTO(preference));
    }

}
