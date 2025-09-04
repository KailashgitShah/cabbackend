package com.cab.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cab.Model.Driver;
import com.cab.Model.User;
import com.cab.repository1.DriverRepository;
import com.cab.repository1.UserRepository;
import com.fasterxml.jackson.core.sym.Name;


import jakarta.validation.constraints.Null;


@Service
public class CustomDetailsService implements UserDetailsService {

	
	private DriverRepository driverRepository;
	private  UserRepository userRepository;
	
    public  CustomDetailsService(DriverRepository driverRepository,UserRepository userRepository) {
    	this.driverRepository=driverRepository;
    	this.userRepository=userRepository;
    }
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		List<GrantedAuthority> authorities =new ArrayList<>();
		
		User user = userRepository.findByEmail(username);
		if(user!=null) {
			return new  org.springframework.security.core.userdetails.User(
			          user.getEmail(),user.getPassword(),authorities);
		}
		
		Driver driver=driverRepository.findByname(username);
		if(driver!=null) {
			return new  org.springframework.security.core.userdetails.User(
			          driver.getEmail(),driver.getPassword(),authorities);
		}
		throw new UsernameNotFoundException("user not found with email :"+user);
	}

}
