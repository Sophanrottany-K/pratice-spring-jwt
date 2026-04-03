package com.hrd.practicespringjwt.service;

import com.hrd.practicespringjwt.exception.DumplicatedResourceException;
import com.hrd.practicespringjwt.model.entity.AppUser;
import com.hrd.practicespringjwt.model.request.AppUserRequest;
import com.hrd.practicespringjwt.model.response.AppUserResponse;
import com.hrd.practicespringjwt.repository.AppUserRepository;
import com.hrd.practicespringjwt.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService{


    private final AppUserRepository appUserRepository;
    private final PasswordEncoder encoder;
    private final ModelMapper modelMapper;
    private final UserRoleRepository userRoleRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        AppUser appUser = appUserRepository.findUserByEmail(email);

        if(appUser == null) {
            System.out.println("User not found");
        }

        return appUser;
    }


    @Override
    public AppUserResponse register(AppUserRequest appUserRequest) {

        AppUser validUser = appUserRepository.findUserByEmail(appUserRequest.getEmail());
        if (validUser != null) {
            throw new DumplicatedResourceException("User email already exists");
        }

        AppUser ValidUserName = appUserRepository.findUserByName(appUserRequest.getFullName());
        if(ValidUserName !=null){
            throw new DumplicatedResourceException("User Name Already Exist");
        }

        AppUser user = AppUser.builder()
                .fullName(appUserRequest.getFullName())
                .email(appUserRequest.getEmail())
                .password(encoder.encode(appUserRequest.getPassword()))
                .build();

        AppUser appUser = appUserRepository.saveUser(user);


        userRoleRepository.saveUserRole(appUser.getUserId(), 2);



        return modelMapper.map(appUser, AppUserResponse.class);
    }
}
