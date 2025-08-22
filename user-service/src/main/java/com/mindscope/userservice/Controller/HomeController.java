package com.mindscope.userservice.Controller;



import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.mindscope.userservice.Model.DAO.Service.IUser;
import com.mindscope.userservice.Model.RequestDto.UserInboundDTO;
import com.mindscope.userservice.Model.RequestDto.UserLoginInboundDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mindscope.userservice.Model.DAO.ServiceImpl.UserServiceImpl;
import com.mindscope.userservice.Model.Pojo.Users;
import com.mindscope.userservice.Model.repositories.UserRepository;
import com.mindscope.userservice.config.JwtService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/auth")
public class HomeController {
	
	@Autowired
	UserServiceImpl userServiceImpl;
	@Autowired
    private UserRepository userRepository;
	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;

@Autowired
    IUser iUser;

	@PostMapping("/register")
	public ResponseEntity<Map<String, String>> saveUser(@RequestBody @Valid UserInboundDTO user) {
	    Map<String, String> response = new HashMap<>();
	    try {
	        iUser.saveUser(user);
	        response.put("message", "User created successfully");
	        return ResponseEntity.ok(response); // 200 OK
	    } catch (DataIntegrityViolationException ex) {
	        String msg =  ex.getMessage();
	        response.put("message", msg);
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response); // 400 Bad Request
	    } catch (Exception ex) {
	        response.put("message", "Error creating user: " + ex.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response); // 500
	    }
	}

	@GetMapping("/fetch")
	public String fetchRole()
	{
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		return authentication.getAuthorities().toArray()[0].toString();
	}

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody UserLoginInboundDTO loginRequest) {
        Map<String, String> response = new HashMap<>();

        // 1. Check if user exists
        Users user = userRepository.findByUsername(loginRequest.getUsername())
                .orElse(null);

        if (user == null) {
            response.put("error", "User not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        // 2. Verify password
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            response.put("error", "Invalid username or password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        // 3. Authenticate via Spring Security
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 4. Generate JWT token
        String token = jwtService.generateToken(
                authentication.getName(),
                authentication.getAuthorities().iterator().next().getAuthority()
        );

        // 5. Send response
        response.put("message", "Login successful");
        response.put("token", token);
        response.put("role", user.getUserTypeId().getUserTypeName());
        response.put("userId", Integer.toString(user.getUserId()));

        return ResponseEntity.ok(response);
    }


    @GetMapping("/Validatetoken")
    public ResponseEntity<String> validateToken(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        if (jwtService.validateToken(token)) {
            return ResponseEntity.ok(jwtService.extractRoleFromToken(token));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid or expired token");
        }
    }

    @GetMapping("/logout")
	 public ResponseEntity<String> logout(HttpServletRequest request) {
	     request.getSession().invalidate();
	     return ResponseEntity.ok("Session ended successfully");
	 }



    @GetMapping("/countByType")
    public ResponseEntity<?> getUserCountByTypeExceptAdmin() {
        Map<String, Long> userCounts = iUser.getUserCountByTypeExceptAdmin();

        if (userCounts.isEmpty()) {
            return ResponseEntity.ok(Map.of("message", "No users found"));
        }
        return ResponseEntity.ok(userCounts);
    }
	
	
}
