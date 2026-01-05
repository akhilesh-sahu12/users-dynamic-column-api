package com.akhilesh.demo.controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.akhilesh.demo.dto.ApiResponse;
import com.akhilesh.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

	@GetMapping
	public ResponseEntity<ApiResponse<List<Map<String, Object>>>> fetchUsers(@RequestParam List<String> fields,
			@RequestParam(defaultValue = "1000") int limit, @RequestParam(defaultValue = "0") int offset) {
		return ResponseEntity.ok(service.getUsers(fields, limit, offset));
	}
	
	@GetMapping("/columns")
    public ResponseEntity<Map<String, Set<String>>> getAllowedColumns() {
        return ResponseEntity.ok(service.getAllowedColumns());
    }
}
