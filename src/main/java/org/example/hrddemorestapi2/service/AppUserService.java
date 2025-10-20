package org.example.hrddemorestapi2.service;

import org.example.hrddemorestapi2.model.dto.AppUserDTO;
import org.example.hrddemorestapi2.model.request.AppUserRequest;
import org.springframework.web.bind.annotation.RequestBody;

public interface AppUserService {
    AppUserDTO register(@RequestBody AppUserRequest request);
}
