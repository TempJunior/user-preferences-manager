package io.tempjunior.user_preference_manager.infra.security;

import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import io.tempjunior.user_preference_manager.domain.services.impl.UserAccountServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class SecurityService {
    protected final UserAccountServiceImpl userAccountService;

    public SecurityService(UserAccountServiceImpl userAccountService){
        this. userAccountService = userAccountService;
    }

    public Long gettingLoggedUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth instanceof CustomAuthentication customAuthentication){
            return customAuthentication.getUserAccount().getId();
        }

        log.warn("A instancia de user account do SecurityService retornou NULL.");
        return null;
    }
}
