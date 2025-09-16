package com.auth.service.controller;



import com.auth.service.entity.Login;
import com.auth.service.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public Login createLogin(@RequestBody Login login) {
        return loginService.createLogin(login);
    }

    @GetMapping("id/{id}")
    public Login getLoginById(@PathVariable Long id) {
        return loginService.getLoginById(id);
    }

    @GetMapping
    public List<Login> getAllLogins() {
        return loginService.getAllLogins();
    }

    @PutMapping("/{id}")
    public Login updateLogin(@PathVariable Long id, @RequestBody Login login) {
        return loginService.updateLogin(id, login);
    }

    @DeleteMapping("/{id}")
    public String deleteLogin(@PathVariable Long id) {
        loginService.deleteLogin(id);
        return "Login deleted with id: " + id;
    }

    @GetMapping("uname/{username}")
    public Login getByUsername(@PathVariable String username) {
        return loginService.findByUsername(username);
    }
    
    @PostMapping("/validate")
    public ResponseEntity<String> validateAuth(@RequestBody Login login) {
        loginService.validateAuthDependencies(login);
        return ResponseEntity.ok("All validations passed successfully!");
    }
}
