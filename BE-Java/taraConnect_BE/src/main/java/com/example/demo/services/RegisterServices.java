package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.demo.entity.RegisterEntity;
import com.example.demo.repository.RegisterRepository;

@Service
public class RegisterServices {

	 @Autowired
	    private RegisterRepository registerRepository;
	
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	public void register(RegisterEntity user) {
	    user.setPassword(
	        passwordEncoder.encode(user.getPassword())
	    );
	    registerRepository.save(user);
	}
}
