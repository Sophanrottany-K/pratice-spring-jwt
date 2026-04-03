package com.hrd.practicespringjwt.service;

import com.hrd.practicespringjwt.model.request.AppUserRequest;

import com.hrd.practicespringjwt.model.response.AppUserResponse;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AppUserService extends UserDetailsService {

    AppUserResponse register(AppUserRequest appUserRequest);
}
