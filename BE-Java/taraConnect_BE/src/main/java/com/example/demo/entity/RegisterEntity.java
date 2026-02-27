package com.example.demo.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "register")
public class RegisterEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //auto increment
    private Long id;
    
    @NotBlank(message = "Name is required - can't be blank")
    private String name;
    
    @NotBlank(message = "Email is required - can't be blank")
    @Email(message="Plz valid Mail ID")
    private String email;
    
    
    
    @NotBlank(message = "Password is required - can't be blank")
    @Size(min = 6, message = "Should be more than 6 chars")
    private String password;
    
    private String role; // ROLE_USER, ROLE_BRAND, ROLE_ADMIN
    
 public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	// getters & setters
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

  
}
