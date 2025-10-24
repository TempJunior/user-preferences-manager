package io.tempjunior.user_preference_manager.resources.repository;

import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    boolean existsByLogin(String email);
    UserAccount findByLogin(String email);
}
