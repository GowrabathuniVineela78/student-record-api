package com.example.studentapi.controller;

import com.example.studentapi.model.AuthRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody AuthRequest request) {

		return ResponseEntity.ok("Login successful for user: " + request.getUsername());
	}
}