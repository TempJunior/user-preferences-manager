package io.tempjunior.user_preference_manager.domain.entities;

import io.tempjunior.user_preference_manager.application.dtos.request.PreferenceRequestDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_preferences")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Preference {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "preference_id", referencedColumnName = "id")
    private UserAccount userAccount;

    private String theme;
    private String language;

    public Preference(UserAccount userAccount,PreferenceRequestDTO preferenceRequest) {
        this.userAccount = userAccount;
        this.theme = preferenceRequest.theme();
        this.language = preferenceRequest.language();
    }
}
