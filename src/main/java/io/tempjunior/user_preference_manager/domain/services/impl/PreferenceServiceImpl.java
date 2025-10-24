package io.tempjunior.user_preference_manager.domain.services.impl;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferenceRequestDTO;
import io.tempjunior.user_preference_manager.application.dtos.request.PreferencesUpdateRequestDTO;
import io.tempjunior.user_preference_manager.domain.entities.Preference;
import io.tempjunior.user_preference_manager.domain.services.PreferenceService;
import io.tempjunior.user_preference_manager.resources.repository.PreferenceRepository;

public class PreferenceServiceImpl implements PreferenceService {

    protected final PreferenceRepository preferenceRepository;

    public PreferenceServiceImpl(PreferenceRepository preferenceRepository){
        this.preferenceRepository = preferenceRepository;
    }


    @Override
    public Preference create(PreferenceRequestDTO preferenceRequest) {
        return null;
    }

    @Override
    public Preference getPreferences() {
        return null;
    }

    @Override
    public void updatePreferences(PreferencesUpdateRequestDTO preferencesUpdateDTO) {

    }

    @Override
    public void deletePreferences(Long id) {

    }
}
