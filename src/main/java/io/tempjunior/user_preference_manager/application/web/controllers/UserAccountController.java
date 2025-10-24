package io.tempjunior.user_preference_manager.application.web.controllers;

import io.tempjunior.user_preference_manager.application.dtos.request.UserAccountRequestDTO;
import io.tempjunior.user_preference_manager.application.dtos.response.UserAccountResponseDTO;
import io.tempjunior.user_preference_manager.domain.entities.UserAccount;
import io.tempjunior.user_preference_manager.domain.services.impl.UserAccountServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserAccountController {

    protected final UserAccountServiceImpl userAccountService;

    public UserAccountController(UserAccountServiceImpl userAccountService){
        this.userAccountService = userAccountService;
    }

    @PostMapping("/create")
    public ResponseEntity<UserAccountResponseDTO> create(@RequestBody @Valid UserAccountRequestDTO userAccountRequestDTO){
        var userAccount = new UserAccount(userAccountRequestDTO);
        var createdUser = userAccountService.create(userAccount);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UserAccountResponseDTO(createdUser));
    }
}
