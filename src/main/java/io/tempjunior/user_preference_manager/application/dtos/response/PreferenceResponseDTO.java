package io.tempjunior.user_preference_manager.application.dtos.response;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferenceRequestDTO;
import io.tempjunior.user_preference_manager.application.web.controllers.PreferencesController;
import io.tempjunior.user_preference_manager.domain.entities.Preference;

public record PreferenceResponseDTO(
        String login,
        String theme,
        String language
) {
    public PreferenceResponseDTO(Preference preferenceRequestDTO){
        this(preferenceRequestDTO.getUserAccount().getLogin(), preferenceRequestDTO.getTheme(), preferenceRequestDTO.getLanguage());
    }
}
