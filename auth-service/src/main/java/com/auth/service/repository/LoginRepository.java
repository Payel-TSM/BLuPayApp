package com.auth.service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.auth.service.entity.Login;

@Repository
public interface LoginRepository extends JpaRepository<Login, Long> {
    
	Optional<Login> findByUsername(String username);
    Optional<Login> findBySessionToken(String sessionToken);
    Optional<Login> findByUsernameAndPassword(String username, String password);
    
}
