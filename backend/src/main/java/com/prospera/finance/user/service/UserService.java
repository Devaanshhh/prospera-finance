package com.prospera.finance.user.service;

import com.prospera.finance.user.dto.RegisterRequest;
import com.prospera.finance.user.dto.RegisterResponse;

public interface UserService {

    RegisterResponse register(RegisterRequest request);

}