package com.mindscope.userservice.config;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.mindscope.userservice.Model.Pojo.Users;

public class OurUserDetails implements UserDetails {
	private String email;
	private String password;
	private List<GrantedAuthority> role;
	
	public OurUserDetails(Users user) {
		
		this.email = user.getUsername();  //username used for login
		this.password = user.getPassword();
		this.role = List.of(new SimpleGrantedAuthority("ROLE_" + user.getUserTypeId().getUserTypeName()));
	}
		
		@Override
		public Collection<? extends GrantedAuthority> getAuthorities() {
			return this.role;
		}

		@Override
		public String getPassword() {
			return this.password;
		}

		@Override
		public String getUsername() {
			return this.email;
		}
		
		@Override public boolean isAccountNonExpired() { 
			return true; 
		}
	    @Override public boolean isAccountNonLocked() { 
	    	return true;
	    }
	    @Override public boolean isCredentialsNonExpired() { 
	    	return true; 
	    }
	    @Override public boolean isEnabled() { 
	    	return true;
	    }
}
