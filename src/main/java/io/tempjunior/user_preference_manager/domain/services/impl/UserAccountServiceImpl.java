package io.tempjunior.user_preference_manager.domain.services.impl;

import io.tempjunior.user_preference_manager.application.dtos.request.UserAccountRequestDTO;
import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import io.tempjunior.user_preference_manager.domain.services.UserAccountService;
import io.tempjunior.user_preference_manager.resources.repository.UserAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserAccountServiceImpl implements UserAccountService {

    protected final UserAccountRepository userAccountRepository;
    protected final PasswordEncoder encoder;

    public UserAccountServiceImpl(UserAccountRepository userAccountRepository, PasswordEncoder encoder){
        this.userAccountRepository = userAccountRepository;
        this.encoder = encoder;
    }

    @Override
    public UserAccount create(UserAccount userAccount) {
        if (userAccountRepository.existsByLogin(userAccount.getLogin())){
            throw new RuntimeException("Já existe um usuario com o mesmo email! ");
        }
        var passwordEncoder = encoder.encode(userAccount.getPassword());
        userAccount.setPassword(passwordEncoder);

        return userAccountRepository.save(userAccount);
    }

    public UserAccount getByEmail(String email){
        return userAccountRepository.findByLogin(email);
    }
}
