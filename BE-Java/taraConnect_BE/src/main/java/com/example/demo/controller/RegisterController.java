package com.example.demo.controller;

import com.example.demo.entity.RegisterEntity;
import com.example.demo.repository.RegisterRepository;
import com.example.demo.services.RegisterServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/register")
@CrossOrigin(origins = "*")
public class RegisterController {

    private final RegisterRepository repository;
    private final RegisterServices registerServices;

    // constructor injection
    public RegisterController(RegisterRepository repository,
                              RegisterServices registerServices) {
        this.repository = repository;
        this.registerServices = registerServices;
    }

    // Browser access
    @GetMapping
    public String openRegisterPage() {
        return "<h2 style='text-align:center;'>BE Register API is running 🚀</h2>";
    }

    // Actual sign up API
    @PostMapping
    public String register(@RequestBody RegisterEntity entity) {
    	System.out.println("REGISTER API CALLED");
    	
    	
    	System.out.println("Password before service: " + entity.getPassword());


        // 1️⃣ check duplicate email (Optional way)
        if (repository.findByEmail(entity.getEmail()).isPresent()) {
            return "Email already exists";
        }

        // 2️⃣ assign default role (IMPORTANT)
        entity.setRole("ROLE_USER");

        // 3️⃣ save using service (password gets encrypted)
        registerServices.register(entity);

        return "Registered Successfully";
    }
}
