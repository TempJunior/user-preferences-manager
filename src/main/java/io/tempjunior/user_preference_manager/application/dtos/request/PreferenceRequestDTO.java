package io.tempjunior.user_preference_manager.application.dtos.request;

public record PreferenceRequestDTO(
        String userId,
        String theme,
        String language
) {
}
