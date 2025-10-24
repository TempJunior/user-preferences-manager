package io.tempjunior.user_preference_manager.domain.services;

import io.tempjunior.user_preference_manager.application.dtos.request.UserAccountRequestDTO;
import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import org.apache.catalina.User;

public interface UserAccountService {
    UserAccount create(UserAccount userAccount);
}
