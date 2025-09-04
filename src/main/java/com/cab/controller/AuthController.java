package com.cab.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cab.Exception.UserException;
import com.cab.Model.Driver;
import com.cab.Model.User;
import com.cab.Model.UserRole;

import com.cab.Request.DriverSignupRequest;
import com.cab.Request.LoginRequest;
import com.cab.Request.SignupRequest;
import com.cab.Response.JwtResponse;
import com.cab.Service.CustomDetailsService;
import com.cab.Service.DriverService;
import com.cab.Service.UserService;
import com.cab.config.JwtUtil;
import com.cab.repository1.DriverRepository;
import com.cab.repository1.UserRepository;




@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private UserService userService;
	 

	private PasswordEncoder passwordEncoder;
	private CustomDetailsService customDetailsService;
	@Autowired
	private DriverService driverService;
	private JwtUtil jwtUtil;
	
	
	public AuthController(UserService userService,
			PasswordEncoder passwordencoder,JwtUtil jwtutil,CustomDetailsService customdetailsService) {
		this.userService=userService;
		
		this.passwordEncoder=passwordencoder;
		this.jwtUtil=jwtutil;
		this.customDetailsService=customdetailsService;
	}
	
	  @PostMapping("/login")
	    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
	        // Authentication logic here
	        return ResponseEntity.ok("Login successful");
	    }
//		String email= req.getEmail();
//		String fullname =req.getFullname();
//		String mobile=req.getMobile();
//		String password =req.getPassword();
//		
//		User user= userService.findByEmail(email);
//		if(user!=null) {
//			throw new UserException("User already Exist with email"+user);
//			
//		}
//		String encodedString =passwordEncoder.encode(password);
//		
//		User createdUser= new User();
//		createdUser.setEmail(email);
//		createdUser.setPassword(encodedString);
//		createdUser.setFullname(fullname);
//		createdUser.setMobile(mobile);
//		createdUser.setRole(UserRole.USER);
//		
//		User savedUser =userService	.save(createdUser);
//	   Authentication authentication=new UsernamePasswordAuthenticationToken(savedUser.getEmail(),savedUser.getPassword());
//		
//	   SecurityContextHolder.getContext().setAuthentication(authentication);
//	    String jwt =jwtUtil.generateJwtToken(authentication);
//	    
//	    JwtResponse response=new JwtResponse();
//	    response.setJwt(jwt);
//	    response.setAuthenticated(true);
//	    response.setError(false);
//	    response.setErrorDetails(null);
//	    response.setType(UserRole.USER);
//	    response.setMessage("Account Created Sucessfully: "+savedUser.getFullname());
//	    
//	    
//	    return new ResponseEntity<JwtResponse>(response,HttpStatus.OK);
//	 
//		
//	}
//	
//		@PostMapping("/driver/signup")
//		public ResponseEntity<JwtResponse>driverSignupHandler(@RequestBody DriverSignupRequest req){
//		Driver driver =driverService.findByEmail(req.getEmail());
//		JwtResponse response =new JwtResponse();
//		if(driver!=null) {
//			response.setAuthenticated(false);
//			response.setError(true);
//			response.setErrorDetails("email alredy used with ab=nother account");
//			
//			return new  ResponseEntity<JwtResponse>(response,HttpStatus.BAD_REQUEST);
//		}
//		Driver createdDriver=driverService.registerDriver(req);
//		  Authentication authentication=new UsernamePasswordAuthenticationToken(createdDriver.getEmail(),createdDriver.getPassword());
//		  SecurityContextHolder.getContext().setAuthentication(authentication);
//			String jwtString=jwtUtil.generateJwtToken(authentication);
//	
//			response.setJwt(jwtString);
//			response.setAuthenticated(true);
//			response.setError(false);
//			response.setErrorDetails(null);
//			response.setType(UserRole.USER);
//			response.setMessage("Account created Sucessfully"+createdDriver.getName());
//			
//			return new ResponseEntity<JwtResponse>(response,HttpStatus.ACCEPTED);
//					
//			
//	}
//		
//		@PostMapping("/signin")
//	public ResponseEntity<JwtResponse>signin(@RequestBody LoginRequest req){
//		String username =req.getEmail();
//		String password =req.getPassword();
//		
//		Authentication authentication=authenticate(password, username);
//		SecurityContextHolder.getContext().setAuthentication(authentication);
//		String jwtString=jwtUtil.generateJwtToken(authentication);
//		JwtResponse response =new JwtResponse();
//		response.setJwt(jwtString);
//		response.setAuthenticated(true);
//		response.setError(false);
//		response.setErrorDetails(null);
//		response.setType(UserRole.USER);
//		response.setMessage("Account created Sucessfully");
//		
//		return new ResponseEntity<JwtResponse>(response,HttpStatus.ACCEPTED);
//				
//		
//		
//		
//		}
//	
//	
//	public Authentication authenticate(String password,String username) {
//		UserDetails userDetails=customDetailsService.loadUserByUsername(username);
//		if(userDetails==null) {
//			throw new BadCredentialsException("Invalid Username and apssword from authenication method");
//		}
//		if(passwordEncoder.matches(password, userDetails.getPassword())) {
//			throw new BadCredentialsException("invalid username or password");
//		}
//		return new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());
//	}
}
