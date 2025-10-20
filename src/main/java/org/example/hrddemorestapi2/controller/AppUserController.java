package org.example.hrddemorestapi2.controller;

import lombok.RequiredArgsConstructor;
import org.example.hrddemorestapi2.model.entity.AppUser;
import org.example.hrddemorestapi2.model.request.AppUserRequest;
import org.example.hrddemorestapi2.repository.AppUserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class AppUserController {

    private final AppUserRepository appUserRepository;

    @PostMapping
    public AppUser register(@RequestBody AppUserRequest request) {

        return appUserRepository.register(request);
    }

}
