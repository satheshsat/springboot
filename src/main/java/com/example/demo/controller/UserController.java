package com.example.demo.controller;

import lombok.RequiredArgsConstructor;
import com.example.demo.model.User;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UserController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }
	
	@GetMapping("/user")
	public User getUser() {
        System.out.println("Returning user data");
		return new User(1, "John", "john@example.com");
	}
}