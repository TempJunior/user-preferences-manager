package io.tempjunior.user_preference_manager.infra.security;

import io.tempjunior.user_preference_manager.domain.services.impl.UserAccountServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {
    protected final UserAccountServiceImpl userAccountService;
    protected final PasswordEncoder encoder;

    public CustomAuthenticationProvider(UserAccountServiceImpl userAccountService, PasswordEncoder encoder){
        this.userAccountService = userAccountService;
        this.encoder = encoder;
    }


    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String login = authentication.getName();
        String passwordEntered = authentication.getCredentials().toString();
        var userFounded = userAccountService.getByEmail(login);

        if (userFounded == null){
            throw new UsernameNotFoundException("Usuario ou senha incorretas!");
        }

        String passwordEncoded = userFounded.getPassword();
        boolean passwordMatch = encoder.matches(passwordEntered, passwordEncoded);

        if(passwordMatch){
            return new CustomAuthentication(userFounded);
        }

        log.warn("AUTENTICATION PROVIDER NÃO ENTROU NO IF PARA RETORNAR UM CUSTOM AUTH.");
        throw new UsernameNotFoundException("Usuario ou senha incorreta.");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }
}
