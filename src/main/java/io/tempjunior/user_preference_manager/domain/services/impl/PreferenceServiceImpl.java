package io.tempjunior.user_preference_manager.domain.services.impl;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferencesUpdateRequestDTO;
import io.tempjunior.user_preference_manager.domain.entities.Preference;
import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import io.tempjunior.user_preference_manager.domain.services.PreferenceService;
import io.tempjunior.user_preference_manager.infra.security.SecurityService;
import io.tempjunior.user_preference_manager.resources.repository.PreferenceRepository;
import io.tempjunior.user_preference_manager.resources.repository.UserAccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.rmi.AccessException;

@Slf4j
@Service
public class PreferenceServiceImpl implements PreferenceService {

    protected final UserAccountRepository userAccountRepository;
    protected final PreferenceRepository preferenceRepository;
    protected final SecurityService securityService;

    public PreferenceServiceImpl(PreferenceRepository preferenceRepository, SecurityService securityService, UserAccountRepository userAccountRepository){
        this.userAccountRepository = userAccountRepository;
        this.securityService = securityService;
        this.preferenceRepository = preferenceRepository;
    }


    @Override
    public Preference create(Preference preferenceRequest) throws AccessException {
        UserAccount userById = userAccountRepository.findById(securityService.gettingLoggedUser())
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado."));

        if (securityService.gettingLoggedUser() != preferenceRequest.getUserAccount().getId()){
            log.warn("Criação de preference negada, id do usuario não compativel com usuario autenticado.");
            throw new AccessException("Você não pode alternar uma preferencia de outro usuario.");
        }

        if (userById.getUserPreferences() != null){
            log.info("Criando preferencia nova para o usuario logado.");
            throw new RuntimeException("Você não pode criar novas preferencias pois já tem preferencias criadas. Por favor, edite suas preferencias.");
        }

        log.info("Criando preferencia nova para o usuario logado.");
        preferenceRequest.setUserAccount(userById);
        return preferenceRepository.save(preferenceRequest);
    }

    @Override
    public Preference getPreferences() {
        var idLoggedUser = securityService.gettingLoggedUser();
        return preferenceRepository.getPreferenciesByUserAccountId(idLoggedUser);
    }

    @Override
    public void updatePreferences(PreferencesUpdateRequestDTO preferencesUpdateDTO) {

    }

    @Override
    public void deletePreferences(Long id) {

    }
}
