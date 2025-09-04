package com.cab.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cab.Exception.DriverException;
import com.cab.Exception.RideException;
import com.cab.Model.Driver;
import com.cab.Model.Ride;
import com.cab.Model.RideStatus;
import com.cab.Model.User;

import com.cab.Request.RideRequest;
import com.cab.repository1.DriverRepository;
import com.cab.repository1.RideRepository;

import java.lang.StackWalker.Option;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class RideServiceImplementation implements RideService {

	@Autowired
	private DriverService driverService;

	@Autowired
	private RideRepository rideRepository;

	@Autowired
	private Calculaters calculators;

	@Autowired
	private DriverRepository driverRepository;

	@Override
	public Ride requestedRide(RideRequest rideRequest, User user) throws DriverException {
		double pickupLattitude = rideRequest.getPickupLattitude();
		double pickuplongitude = rideRequest.getPickupLongitude();
		double destinationLattitude = rideRequest.getDestinationaLattitude();
		double destinationLongitude = rideRequest.getDestinationLongitude();
		String pickupArea = rideRequest.getPickupArea();
		String DestinationArea = rideRequest.getDestiantionArea();

		Ride existingRide = new Ride();

		List<Driver> availableDriers = driverService.getAvailableDrivers(destinationLongitude, destinationLongitude,
				destinationLongitude, existingRide);

		Driver nearestDriver = driverService.findNearDriver(availableDriers, pickupLattitude, pickuplongitude);

		if (nearestDriver == null) {
			throw new DriverException("Driver not aviliable");
		}

		System.out.println("Destination before ride");
		Ride ride = createRideRequest(user, nearestDriver, pickupLattitude, pickuplongitude, destinationLattitude,
				destinationLongitude, pickupArea, DestinationArea);
		System.out.println("Destination after ride");
		return ride;
	}

	@Override
	public Ride createRideRequest(User user, Driver nearestDriver, double pickuplattitude, double pickuplongitude,
			double destinationlattitude, double destinationlongitude, String pickupArea, String DestinationArea) {
		Ride ride = new Ride();
		ride.setDriver(nearestDriver);
		ride.setUser(user);
		ride.setPickupLattitude(pickuplattitude);
		ride.setPickuplongitude(pickuplongitude);
		ride.setDestinationLatitude(destinationlattitude);
		ride.setDestinationlongitude(destinationlongitude);
		ride.setStatus(RideStatus.REQUESTED);
		ride.setPickupArea(pickupArea);
		ride.setDestinationArea(DestinationArea);
		
		System.out.print("________a"+pickuplattitude);
		

		return rideRepository.save(ride);
	}

	@Override
	public void acceptRide(Integer rideId) throws RideException {
	Ride ride=  findRideById(rideId);
	ride.setStatus(RideStatus.ACCEPTED);
	Driver driver= ride.getDriver();
	driver.setCurrentRide(ride);
	Random random=new Random();
	int otp= random.nextInt(9000)+1000;
	ride.setOtp(otp);
	driverRepository.save(driver);
	rideRepository.save(ride);
			

	}

	@Override
	public void declineRide(Integer rideId, Integer drivedId) throws RideException {
	
		Ride ride=findRideById(rideId);
		ride.getDeclinedDrivers();
		
		List<Driver>availableDrivers=driverService.getAvailableDrivers(ride.getPickupLattitude(),
				ride.getPickuplongitude(), 5, ride);
		
		Driver nearestDriver=driverService.findnearestDriver(availableDrivers,
				ride.getPickupLattitude(), ride.getPickuplongitude());
		
		ride.setDriver(nearestDriver);
		rideRepository.save(ride);
				

	}

	@Override
	public void startRide(Integer rideId, int otp) throws RideException {
		Ride ride=  findRideById(rideId);
		 if(otp!=ride.getOtp()) {
			 throw new RideException("please provide a valid otp");
		 }
		
		ride.setStatus(RideStatus.ACCEPTED);
		ride.setStartTime(LocalDateTime.now());
		
	
		
		
		rideRepository.save(ride);

	}

	@Override
	public void completeRide(Integer rideId) throws RideException {
		Ride ride=findRideById(rideId);
		
		ride.setStatus(RideStatus.COMPLETED);
		ride.setEndTime(LocalDateTime.now());
		
		double distance=calculators.calculateDistance(ride.getDestinationLatitude(), 
				ride.getDestinationlongitude(), ride.getPickupLattitude(), ride.getPickuplongitude());

		LocalDateTime starTime=ride.getStartTime();
		LocalDateTime enDateTime=ride.getEndTime();
		Duration duraion=Duration.between(starTime, enDateTime);
		
		long millsecond=duraion.toMillis();
		
		double fare =calculators.calculatefare(distance);
		ride.setDistance(Math.round(distance*100.0)/100.0);
		ride.setFare((double)Math.round(fare));
		ride.setDuration(millsecond);
		ride.setEndTime(enDateTime.now());
		
		Driver driver= ride.getDriver();
		driver.getRides().add(ride);
		driver.setCurrentRide(null);
		Integer driverRevenue= (int)(driver.getTotalRevenue()+Math.round(fare*0.8));
		driver.setTotalRevenue(driverRevenue);
		
		driverRepository.save(driver);
		rideRepository.save(ride);
		
		
		
		
	}

	

	@Override
	public Ride findRideById(Integer rideId) throws RideException {
		Optional<Ride>ride=rideRepository.findById(rideId);
		
		if(ride.isPresent()) {
			return ride.get();
		}
		throw new RideException("ride not exist with id "+rideId);
		

	}

	@Override
	public void cancelRide(Integer rideId) throws RideException {
	Ride ride=findRideById(rideId);
	ride.setStatus(RideStatus.CANCELLED);
	rideRepository.save(ride);
		
	}

}
