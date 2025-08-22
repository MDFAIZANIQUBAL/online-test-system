package com.mindscope.userservice.config;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.mindscope.userservice.Model.Pojo.Users;
import com.mindscope.userservice.Model.repositories.UserRepository;

public class OurUserDetailsService implements UserDetailsService {
	
	@Autowired 
	UserRepository userRepository;
	  
	@Override 
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		//Step1 System.out.println("load by user");
		
		Optional<Users> Op= userRepository.findByUsername(username); 
		
		System.out.println(Op.get().getUsername());
		System.out.println(Op.get().getUserTypeId().getUserTypeName());
		
		return Op.map(OurUserDetails::new).orElseThrow(()->new
	                                        UsernameNotFoundException("Username not found"));
	  
	  }
	 
}
