package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.RegisterEntity;
import com.example.demo.repository.RegisterRepository;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "*")
public class LoginController {
	private final RegisterRepository  repository;
	
	public LoginController(RegisterRepository repository) {
		this.repository= repository;
	}

//Browser access
	@GetMapping
    public String openLoginPage() {
		// return "<h1>🚀Register API is running. 🚀<h1>";
		return "<h2 style='text-align:center;'> BE Login API is running 🚀</h2>";
    }
	
	//
	@PostMapping
    public String login(@RequestBody RegisterEntity user) {
        RegisterEntity existingUser = repository.findByEmailAndPassword(
                        user.getEmail(),
                        user.getPassword()
                );

        if (existingUser == null) {
            return "Invalid Email or Password";
        }

        return "Login Successful";
    }
	
	
}
