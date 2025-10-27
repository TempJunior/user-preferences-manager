package io.tempjunior.user_preference_manager.resources.repository;

import io.tempjunior.user_preference_manager.domain.entities.Preference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PreferenceRepository extends JpaRepository<Preference, Long> {

    @Query(
            """
                    SELECT p FROM Preference p WHERE p.userAccount.id = :id
                    """
    )
    Preference getPreferenciesByUserAccountId(Long id);



}
