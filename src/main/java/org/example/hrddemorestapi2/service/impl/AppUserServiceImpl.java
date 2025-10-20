package org.example.hrddemorestapi2.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.hrddemorestapi2.model.dto.AppUserDTO;
import org.example.hrddemorestapi2.model.entity.AppUser;
import org.example.hrddemorestapi2.model.request.AppUserRequest;
import org.example.hrddemorestapi2.repository.AppUserRepository;
import org.example.hrddemorestapi2.service.AppUserService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {

    private final AppUserRepository appUserRepository;
    private final ModelMapper modelMapper;

    @Override
    public AppUserDTO register(AppUserRequest request) {
        AppUser appUser = appUserRepository.register(request);
        AppUserDTO appUserDTO = modelMapper.map(appUser, AppUserDTO.class);

        //==> User dependency Model Mapper
//        ModelMapper modelMapper = new ModelMapper();
//        AppUserDTO appUserDTO = modelMapper.map(appUser, AppUserDTO.class);
        //==> mapper by manual
//        AppUserDTO appUserDTO = new AppUserDTO(
//                appUser.getUserId(),
//                appUser.getUsername(),
//                appUser.getEmail(),
//                appUser.getFullName()
//        );
        return appUserDTO;
    }




}
