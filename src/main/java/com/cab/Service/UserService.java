package com.cab.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cab.Exception.UserException;
import com.cab.Model.Ride;
import com.cab.Model.User;


@Service
public interface UserService {

	public User getreqUserProfile(String token) throws UserException;
//	public User createUser(User user) throws UserException;
	public User findUserById(Integer id) throws UserException;
//	public User finduserByEmail(String email) throws UserException;
	
	public List<Ride>completedRides(Integer userId)throws UserException;
	public User findByEmail(String email);
	public User save(User createdUser);
	
	
}
