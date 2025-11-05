package com.example.spa.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Example API", description = "Örnek REST API endpoint'leri")
public class ExampleController {

	@GetMapping("/hello")
	@Operation(summary = "Merhaba Endpoint", description = "Kimlik doğrulaması gerektirmeyen basit bir endpoint")
	public ResponseEntity<Map<String, String>> hello() {
		Map<String, String> response = new HashMap<>();
		response.put("message", "Merhaba! Bu endpoint herkese açık.");
		return ResponseEntity.ok(response);
	}

	@GetMapping("/protected")
	@Operation(
		summary = "Korumalı Endpoint",
		description = "Keycloak kimlik doğrulaması gerektiren korumalı endpoint",
		security = @SecurityRequirement(name = "Keycloak")
	)
	@PreAuthorize("hasRole('USER')")
	public ResponseEntity<Map<String, String>> protectedEndpoint() {
		Map<String, String> response = new HashMap<>();
		response.put("message", "Bu endpoint korumalıdır ve kimlik doğrulaması gerektirir.");
		response.put("status", "success");
		return ResponseEntity.ok(response);
	}

	@GetMapping("/admin")
	@Operation(
		summary = "Admin Endpoint",
		description = "Sadece admin rolüne sahip kullanıcıların erişebileceği endpoint",
		security = @SecurityRequirement(name = "Keycloak")
	)
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Map<String, String>> adminEndpoint() {
		Map<String, String> response = new HashMap<>();
		response.put("message", "Bu endpoint sadece admin kullanıcılar için.");
		response.put("status", "success");
		return ResponseEntity.ok(response);
	}
}


