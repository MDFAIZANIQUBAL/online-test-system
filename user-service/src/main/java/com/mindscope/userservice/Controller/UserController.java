package com.mindscope.userservice.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@PreAuthorize("hasAuthority('ROLE_USER')")
public class UserController {

    @GetMapping("/getUser")
    public String getUser() {
        return "Welcome to User area";
    }
}
