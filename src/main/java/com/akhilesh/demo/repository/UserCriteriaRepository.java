package com.akhilesh.demo.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.akhilesh.demo.entity.UserEntity;
import com.akhilesh.demo.exception.InvalidColumnException;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Tuple;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Selection;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserCriteriaRepository {

	private final EntityManager em;
	
	private final JdbcTemplate jdbcTemplate;
	
	private static final Map<String, String> COLUMN_MAPPING = Map.ofEntries(
		    Map.entry("userId", "user_id"),
		    Map.entry("customerId", "customer_id"),
		    Map.entry("username", "username"),
		    Map.entry("email", "email"),
		    Map.entry("phone", "phone"),
		    Map.entry("status", "status"),
		    Map.entry("country", "country"),
		    Map.entry("city", "city"),
		    Map.entry("accountType", "account_type"),
		    Map.entry("isActive", "is_active"),
		    Map.entry("createdAt", "created_at"),
		    Map.entry("updatedAt", "updated_at"),
		    Map.entry("createdBy", "created_by"),
		    Map.entry("updatedBy", "updated_by"),
		    Map.entry("lastLogin", "last_login")
		);



	public List<Map<String, Object>> fetchUsers(List<String> fields, int limit, int offset) {
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<Tuple> cq = cb.createTupleQuery();
		Root<UserEntity> root = cq.from(UserEntity.class);

		// Build dynamic SELECT clause
		List<Selection<?>> selections = new ArrayList<>();
		for (String field : fields) {
			selections.add(root.get(field).alias(field));
		}

		cq.multiselect(selections); 

		TypedQuery<Tuple> query = em.createQuery(cq);
		query.setFirstResult(offset);
		query.setMaxResults(limit);

		// Map Tuple result to response
		return query.getResultList().stream().map(tuple -> {
			Map<String, Object> row = new HashMap<>();
			fields.forEach(f -> row.put(f, tuple.get(f)));
			return row;
		}).toList();

	}
	
	public List<Map<String, Object>> fetchUsersUsingJDBC(List<String> fields, int limit, int offset) {

		// Build SELECT clause with aliases
	    String selectClause = fields.stream()
	            .map(f -> COLUMN_MAPPING.get(f) + " AS " + f)
	            .collect(Collectors.joining(", "));

	    // Build SQL query
	    String sql = "SELECT " + selectClause +
	                 " FROM users " +
	                 " LIMIT ? OFFSET ?";

	    // Execute query
	    return jdbcTemplate.query(sql, ps -> {
	        ps.setInt(1, limit);
	        ps.setInt(2, offset);
	    }, (rs, rowNum) -> {
	        Map<String, Object> row = new HashMap<>();
	        for (String col : fields) {
	            row.put(col, rs.getObject(col));
	        }
	        return row;
	    });

	}

}
