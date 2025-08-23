package com.auth.service.service;

import com.auth.service.entity.Login;
import com.auth.service.repository.LoginRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginRepository loginRepository;

    @Override
    public Login createLogin(Login login) {
        return loginRepository.save(login);
    }

    @Override
    public Login getLoginById(Long id) {
        return loginRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Login not found with id: " + id));
    }

    @Override
    public List<Login> getAllLogins() {
        return loginRepository.findAll();
    }

    @Override
    public Login updateLogin(Long id, Login login) {
        Login existing = loginRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Login not found with id: " + id));

        existing.setUsername(login.getUsername());
        existing.setPassword(login.getPassword());
        existing.setRole(login.getRole());
        existing.setLastLogin(login.getLastLogin());
        existing.setSessionToken(login.getSessionToken());
        existing.setCustomerId(login.getCustomerId());
        existing.setEmployeeId(login.getEmployeeId());

        return loginRepository.save(existing);
    }

    @Override
    public void deleteLogin(Long id) {
        if (!loginRepository.existsById(id)) {
            throw new RuntimeException("Login not found with id: " + id);
        }
        loginRepository.deleteById(id);
    }

    @Override
    public Login findByUsername(String username) {
        return loginRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Login not found with username: " + username));
    }
}
