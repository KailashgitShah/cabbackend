//package com.cab.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestHeader;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.cab.Exception.UserException;
//import com.cab.Model.Ride;
//import com.cab.Model.User;
//import com.cab.Service.UserService;
//
//
//
//@RestController
//@RequestMapping("/api/users")
//public class UserController {
//
//	@Autowired
//	private UserService userService;
//
//	@GetMapping("/userid")
//	public ResponseEntity<User> findUserByhandler(@PathVariable Integer userId) throws UserException {
//		User user = userService.findUserById(userId);
//		return new ResponseEntity<User>(user, HttpStatus.ACCEPTED);
//	}
//	
//	
//	@GetMapping("/profile")
//	public ResponseEntity<User> getReqUserProfileHandler(@RequestHeader("Authorization")String jwt) throws UserException {
//		User user = userService.getreqUserProfile(jwt);
//	
//		return new ResponseEntity<>(user,HttpStatus.ACCEPTED);
//	}
//	
//	
//	@GetMapping("/rides/completed")
//	public ResponseEntity<List<Ride>> getCompletedRideshandler(@RequestHeader("Authorization")String jwt) throws UserException {
//		User user = userService.getreqUserProfile(jwt);
//		List<Ride>rides=userService.completedRides(user.getId());
//		return new ResponseEntity<>(rides,HttpStatus.ACCEPTED);
//	}
//
//}
