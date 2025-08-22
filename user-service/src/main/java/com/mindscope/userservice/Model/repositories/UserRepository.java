package com.mindscope.userservice.Model.repositories;

import java.util.List;
import java.util.Optional;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import com.mindscope.userservice.Model.Pojo.Users;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<Users, Integer> {
	
	Optional<Users> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    @Query("SELECT u.userTypeId.userTypeName, COUNT(u) " +
            "FROM Users u " +
            "WHERE u.userTypeId.userTypeName <> 'ADMIN' " +
            "GROUP BY u.userTypeId.userTypeName")
    List<Object[]> countUsersByTypeExceptAdmin();
}
