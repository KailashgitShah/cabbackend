package com.cab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cab.Exception.DriverException;
import com.cab.Model.Driver;
import com.cab.Model.Ride;
import com.cab.Service.DriverService;



@RestController
@RequestMapping("api/driver")
public class DriverController {

	@Autowired
	private DriverService driverService;
	
	@GetMapping("/profile")
	public ResponseEntity<Driver>getDriverprofilehandler(@RequestHeader("Authorization") String
			jwtString) throws DriverException{
		Driver driver= driverService.getReqDriverProfile(jwtString);
	return new ResponseEntity<Driver>(driver,HttpStatus.OK);
	}
	
	@GetMapping("/{driverId}/current_ride")
	public ResponseEntity<Ride>getDriversCurrentRidehandler(@PathVariable Integer derivedId) throws DriverException{
		Ride ride=driverService.getDriversCurrentRide(derivedId);
		
	return new ResponseEntity<Ride>(ride,HttpStatus.ACCEPTED);
	}
	@GetMapping("/{derivedId}/allocated")
	public ResponseEntity<Ride> getDriverprofilehandler(@PathVariable Integer derivedId) throws DriverException{
		Ride ride=driverService.getDriversCurrentRide(derivedId);
		return new ResponseEntity<>(ride,HttpStatus.ACCEPTED);
	}
	@GetMapping("/rides/completed")
	public ResponseEntity<List<Ride>>getCompletedRideHandler(@RequestHeader("Authorization") String jwt) throws DriverException {
		Driver driver=driverService.getReqDriverProfile(jwt);
		
		List<Ride>rides=driverService.completedRides(driver.getId());
		
		return new ResponseEntity<>(rides,HttpStatus.ACCEPTED);
	}
	
	
}
