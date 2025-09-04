package com.cab.Dtomapper;

import org.springframework.security.web.header.writers.frameoptions.StaticAllowFromStrategy;

import com.cab.Model.Driver;
import com.cab.Model.Ride;
import com.cab.Model.User;
import com.cab.dto.DriverDTO;
import com.cab.dto.RideDTO;
import com.cab.dto.UserDTO;



public class DtoMapper {
	public static DriverDTO toDriverDto(Driver driver) {
		DriverDTO driverDTO = new DriverDTO();
		driverDTO.setEmail(driver.getEmail());
		driverDTO.setId(driver.getId());
		driverDTO.setLattitude(driver.getLatitude());
		driverDTO.setLongitude(driver.getLongitude());
		driverDTO.setMobile(driver.getMobile());
		driverDTO.setName(driver.getName());
		driverDTO.setRating(driver.getRating());
		driverDTO.setRole(driver.getRole());
		driverDTO.setVehicle(driver.getVehicle());

		return driverDTO;

	}
	
	public static UserDTO toUserDto(User user) {
		UserDTO userDTO=new UserDTO();
		userDTO.setEmailString(user.getEmail());
		userDTO.setId(user.getId());
		userDTO.setMobile(user.getMobile());
		userDTO.setName(user.getFullname());
		
		
		return userDTO;
		
	
	}
	
	public static RideDTO toRideDto(Ride ride) {
		DriverDTO driverDTO=toDriverDto(ride.getDriver());
		UserDTO userDTO=toUserDto(ride.getUser());
		RideDTO rideDTO=new RideDTO();
		
		rideDTO.setDestinationLattitude(ride.getDestinationLatitude());
		rideDTO.setDestinationLongitude(ride.getDestinationlongitude());
		rideDTO.setDistance(ride.getDistance());
		rideDTO.setDriver(driverDTO);
		rideDTO.setDuration(ride.getDuration());
		rideDTO.setEnDateTime(ride.getEndTime());
		rideDTO.setStaDateTime(ride.getStartTime());
		rideDTO.setFare(ride.getFare());
		rideDTO.setIdInteger(ride.getId());
		rideDTO.setPickupLattitude(ride.getPickupLattitude());
		rideDTO.setPickupLongitude(ride.getPickuplongitude());
		rideDTO.setStatus(ride.getStatus());
		rideDTO.setUser(userDTO);
		
		
		
		return null;
		
	}

}
