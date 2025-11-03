package io.tempjunior.user_preference_manager.infra.security;

import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import io.tempjunior.user_preference_manager.domain.services.impl.UserAccountServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class LoginSocialSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

    private final String SENHA_PADRAO = "123";
    private final UserAccountServiceImpl accountService;

    public LoginSocialSuccessHandler(UserAccountServiceImpl accountService){
        this.accountService = accountService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws ServletException, IOException {
        OAuth2AuthenticationToken authenticationToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = authenticationToken.getPrincipal();
        String login = oAuth2User.getAttribute("email");

        if(login == null){
            login = oAuth2User.getAttribute("login");
        }

        UserAccount user = accountService.getByEmail(login);

        if (user == null){
            user = registerOnDataBase(login);
        }



        CustomAuthentication customAuthentication = new CustomAuthentication(user);
        SecurityContextHolder.getContext().setAuthentication(customAuthentication);

        super.onAuthenticationSuccess(request, response, customAuthentication);
    }

    protected UserAccount registerOnDataBase(String email){
        UserAccount userAccount = new UserAccount();
        userAccount.setLogin(email);
        userAccount.setPassword(SENHA_PADRAO);
        accountService.create(userAccount);
        logger.info("USUARIO CADASTRADO NA BASE - LOGIN: " + userAccount.getLogin());
        return userAccount;
    }
}
