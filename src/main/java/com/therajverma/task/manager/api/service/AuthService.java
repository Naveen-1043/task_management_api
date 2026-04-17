package com.therajverma.task.manager.api.service;

import com.therajverma.task.manager.api.payload.LoginDto;
import com.therajverma.task.manager.api.payload.RegisterDto;




public interface AuthService {
    Object login(LoginDto loginDto);
    String register(RegisterDto registerDto);

}
