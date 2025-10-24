package io.tempjunior.user_preference_manager.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_preferences")
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Preference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_preference")
    @OneToOne(mappedBy = "userPreference")
    @JoinColumn(name = "preference_id", referencedColumnName = "id")
    private UserAccount userAccount;

    private String theme;
    private String language;
}
