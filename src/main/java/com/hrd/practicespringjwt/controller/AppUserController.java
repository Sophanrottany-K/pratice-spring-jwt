package com.hrd.practicespringjwt.controller;


import com.hrd.practicespringjwt.model.request.AppUserRequest;
import com.hrd.practicespringjwt.model.response.AppUserResponse;
import com.hrd.practicespringjwt.service.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class AppUserController {
    private final AppUserService appUserService;

    @PostMapping
    public AppUserResponse register(@RequestBody AppUserRequest appUserRequest){
        return appUserService.register(appUserRequest);
    }
}
