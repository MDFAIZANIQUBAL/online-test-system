package com.mindscope.userservice.Model.DAO.ServiceImpl;

import com.mindscope.userservice.Model.RequestDto.UserInboundDTO;
import com.mindscope.userservice.utills.DuplicateUserException;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mindscope.userservice.Model.DAO.Service.IUser;
import com.mindscope.userservice.Model.Pojo.Users;
import com.mindscope.userservice.Model.Pojo.UsersType;
import com.mindscope.userservice.Model.repositories.UserRepository;
import com.mindscope.userservice.Model.repositories.UsersTypeRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements IUser {

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	UsersTypeRepository usersTypeRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;

    @Override
    public String saveUser(UserInboundDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new DataIntegrityViolationException("Username already exists: " + dto.getUsername());
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DataIntegrityViolationException("Email already exists: " + dto.getEmail());
        }

        Users user = new Users();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        UsersType type = usersTypeRepository.findById(2)
                .orElseThrow(() -> new RuntimeException("Invalid user type"));
        user.setUserTypeId(type);

        userRepository.save(user);
        return "User created successfully";
    }


    public Map<String, Long> getUserCountByTypeExceptAdmin() {
        List<Object[]> results = userRepository.countUsersByTypeExceptAdmin();
        Map<String, Long> response = new HashMap<>();

        for (Object[] row : results) {
            String typeName = (String) row[0];
            Long count = (Long) row[1];
            response.put(typeName, count);
        }

        return response;
    }
}
