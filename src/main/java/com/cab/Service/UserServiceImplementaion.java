package com.cab.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.annotation.web.oauth2.login.UserInfoEndpointDsl;
import org.springframework.stereotype.Service;

import com.cab.Exception.UserException;
import com.cab.Model.Ride;
import com.cab.Model.User;

import com.cab.config.JwtUtil;
import com.cab.repository1.UserRepository;



@Service
public class UserServiceImplementaion implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtUtil jwtUtil;

	@Override

	public User getreqUserProfile(String token) throws UserException {
		String email = jwtUtil.getEmailFromJwt(token);

		User user = userRepository.findByEmail(email);

		if (user != null) {
			return user;

		}
		throw new UserException("inavlid Token");
	}

//	@Override
//	public User createUser(User user) throws UserException {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public User findUserById(Integer id) throws UserException {
		Optional<User> optional = userRepository.findById(id);
		if (optional.isPresent()) {
			return optional.get();
		}
		throw new UserException("User not found with id " + id);
	}

	@Override
	public List<Ride> completedRides(Integer userId) throws UserException {
		List<Ride> completedRides = userRepository.getCompletedRides(userId);
		return completedRides;
		
	}

	@Override
	public User findByEmail(String email) {
		// TODO Auto-generated method stub
		return userRepository.findByEmail(email);
	}

	@Override
	public User save(User createdUser) {
		// TODO Auto-generated method stub
		return userRepository.save(createdUser);
	}

}
