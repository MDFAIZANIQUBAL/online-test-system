package com.mindscope.userservice.Model.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mindscope.userservice.Model.Pojo.UsersType;

public interface UsersTypeRepository extends JpaRepository<UsersType, Integer> {

}
