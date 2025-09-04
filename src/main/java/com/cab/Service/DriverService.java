package com.cab.Service;

import java.util.List;

import com.cab.Exception.DriverException;
import com.cab.Model.Driver;
import com.cab.Model.Ride;
import com.cab.Request.DriverSignupRequest;



public interface DriverService {

public Driver registerDriver(DriverSignupRequest driverSignupRequest) ;

public List<Driver> getAvailableDrivers(double pickupattitude,
		double pickuplongitude,double radius,Ride ride);

public Driver findNearDriver(List<Driver> avialiabledrivers,
		double pickuplattitude,double pickuplongitude);

public Driver findnearestDriver(List<Driver>avialiabledrivers,
		double pickuplattitude,double pickuplongitude);

public Driver findDriverByid(Integer driverid) throws DriverException;

public Driver getReqDriverProfile(String jwtString)throws DriverException;

public Ride getDriversCurrentRide(Integer driverid)throws DriverException;

public List<Ride> getallocatedRides(Integer driverId) throws DriverException;

public List<Ride> completedRides(Integer driverId) throws DriverException;
public Driver findByname(String name);
public Driver findByEmail(String email);

}
