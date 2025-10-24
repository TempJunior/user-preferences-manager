package io.tempjunior.user_preference_manager.resources.repository;

import io.tempjunior.user_preference_manager.domain.entities.Preference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreferenceRepository extends JpaRepository<Preference, Long> {
}
