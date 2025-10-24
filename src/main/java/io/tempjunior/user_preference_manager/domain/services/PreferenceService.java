package io.tempjunior.user_preference_manager.domain.services;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferenceRequestDTO;
import io.tempjunior.user_preference_manager.application.dtos.request.PreferencesUpdateRequestDTO;
import io.tempjunior.user_preference_manager.domain.entities.Preference;

public interface PreferenceService {
    Preference create(PreferenceRequestDTO preferenceRequest);
    Preference getPreferences();
    void updatePreferences(PreferencesUpdateRequestDTO preferencesUpdateDTO);
    void deletePreferences(Long id);
}
