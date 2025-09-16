package com.auth.service.service;

import com.auth.service.entity.Login;
import java.util.List;

public interface LoginService {
    Login createLogin(Login login);
    Login getLoginById(Long id);
    List<Login> getAllLogins();
    Login updateLogin(Long id, Login login);
    void deleteLogin(Long id);
    Login findByUsername(String username);
    
    public void validateAuthDependencies(Login login);
}
