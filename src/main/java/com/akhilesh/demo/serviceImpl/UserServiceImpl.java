package com.akhilesh.demo.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.akhilesh.demo.dto.ApiResponse;
import com.akhilesh.demo.exception.InvalidColumnException;
import com.akhilesh.demo.repository.UserCriteriaRepository;
import com.akhilesh.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserCriteriaRepository repository;
	

	// Allow-list for safety
	public static final Set<String> ALLOWED_COLUMNS = Set.of("userId", "customerId", "username", "email", "phone",
			"status", "country", "city", "accountType", "isActive", "createdAt", "updatedAt", "createdBy", "updatedBy",
			"lastLogin");

	@Override
	public ApiResponse<List<Map<String, Object>>> getUsers(List<String> fields, int limit, int offset) {
		// Validate fields presence
		if (fields.isEmpty()) {
		    throw new InvalidColumnException("At least one valid field must be provided");
		} 
		
		// Validate requested columns
		if (!ALLOWED_COLUMNS.containsAll(fields)) {
			throw new InvalidColumnException("One or more requested columns are invalid");
		}
		
		// Remove duplicate fields to avoid duplicate aliases
		List<String> uniqueFields = fields.stream()
		        .distinct()
		        .toList();
		
		List<Map<String, Object>> data = repository.fetchUsersUsingJDBC(uniqueFields, limit, offset);

		return new ApiResponse<>(data, new ApiResponse.Meta(limit, offset));
	}

	@Override
	public Map<String, Set<String>> getAllowedColumns() {
		return Map.of("columns", ALLOWED_COLUMNS);
	}
}
