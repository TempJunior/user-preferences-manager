package io.tempjunior.user_preference_manager.domain.services;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferenceRequestDTO;
import io.tempjunior.user_preference_manager.application.dtos.request.PreferencesUpdateRequestDTO;
import io.tempjunior.user_preference_manager.domain.entities.Preference;

import java.rmi.AccessException;

public interface PreferenceService {
    Preference create(Preference preferenceRequest) throws AccessException;
    Preference getPreferences();
    void updatePreferences(PreferencesUpdateRequestDTO preferencesUpdateDTO);
    void deletePreferences(Long id);
}
