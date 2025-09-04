package com.cab.Service;

import com.cab.Exception.DriverException;
import com.cab.Exception.RideException;
import com.cab.Model.Driver;
import com.cab.Model.Ride;
import com.cab.Model.User;
import com.cab.Request.RideRequest;

public interface RideService {
public Ride requestedRide(RideRequest rideRequest,User user)throws DriverException;

public Ride createRideRequest(User user ,Driver nearestDriver, double pickuplattitude,double 
		pickuplongitude,double destinationlattitude,double destinationlongitude,
		String pickupArea,String DestinationArea);

public void acceptRide(Integer rideId)throws RideException;
public void declineRide(Integer rideId,Integer drivedId)throws RideException;
public void startRide(Integer rideId,int otp )throws RideException;
public void completeRide(Integer rideId )throws RideException;
public void cancelRide(Integer rideId )throws RideException;
public Ride findRideById(Integer rideId )throws RideException;

}
