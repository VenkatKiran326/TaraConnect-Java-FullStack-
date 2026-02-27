package com.example.demo.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.RegisterEntity;

public interface RegisterRepository extends JpaRepository<com.example.demo.entity.RegisterEntity, Long> {

//    sign up (USED by Spring Security)
    Optional<RegisterEntity> findByEmail(String email);

    
//    sign in
    com.example.demo.entity.RegisterEntity findByEmailAndPassword(String email, String password);

}
