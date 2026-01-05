package com.akhilesh.demo.service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.akhilesh.demo.dto.ApiResponse;

@Service
public interface UserService {
	ApiResponse<List<Map<String, Object>>> getUsers(List<String> fields, int limit, int offset);

	Map<String, Set<String>> getAllowedColumns();
}
