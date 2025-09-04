package com.cab.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.swing.text.DefaultEditorKit.CopyAction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.config.authentication.PasswordEncoderParser;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cab.Exception.DriverException;
import com.cab.Model.Driver;
import com.cab.Model.License;
import com.cab.Model.Ride;
import com.cab.Model.RideStatus;
import com.cab.Model.UserRole;
import com.cab.Model.Vehicle;

import com.cab.Request.DriverSignupRequest;
import com.cab.config.JwtUtil;
import com.cab.repository1.DriverRepository;
import com.cab.repository1.LicencenseRepository;
import com.cab.repository1.RideRepository;
import com.cab.repository1.VehicleRepository;



@Service
public class DriverServiceImplementaion implements DriverService {

	
	@Autowired
	private DriverRepository driverRepository;
	
	@Autowired
	private Calculaters distanceCalculator;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private VehicleRepository vehicleRepository;
	
	@Autowired
	private LicencenseRepository licenceRepository;
	
	@Autowired
	private RideRepository rideRepository;
	
	
	@Override
	public Driver registerDriver(DriverSignupRequest driverSignupRequest) {
		License license= driverSignupRequest.getLicense();
		Vehicle vehicle=driverSignupRequest.getVehicle();
		License  createdLicense= new License();
		
		createdLicense.setLicenseState(license.getLicenseState());
		createdLicense.setLicenseNumber(license.getLicenseNumber());
		createdLicense.setLicenseExpirationDate(license.getLicenseExpirationDate());
		createdLicense.setId(license.getId());
		
		License savedlicense=licenceRepository.save(createdLicense);
		 Vehicle creteVehicle =new Vehicle();
		 creteVehicle.setCapacity(vehicle.getCapacity());
		 creteVehicle.setColour(vehicle.getColour());
		 creteVehicle.setId(vehicle.getId());
		 creteVehicle.setLicensePlate(vehicle.getLicensePlate());
		 creteVehicle.setMake(vehicle.getMake());
		 creteVehicle.setModel(vehicle.getModel());
		 creteVehicle.setYear(vehicle.getYear());
		 
		 Vehicle savedVehicle= vehicleRepository.save(creteVehicle);
		 
		 
		 Driver driver= new Driver();
		 
		 String encodedpassword=  passwordEncoder(driverSignupRequest.getPassword());
		 
		 driver.setEmail(driverSignupRequest.getEmail());
		 driver.setName(driverSignupRequest.getName());
		 driver.setMobile(driverSignupRequest.getMobile());
		 
		 driver.setPassword(encodedpassword);
		 driver.setLicesnse(savedlicense);
		 driver.setVehicle(driverSignupRequest.getVehicle());
		 driver.setRole(UserRole.DRIVER);
		 
		 driver.setLatitude(driverSignupRequest.getLatitude());
		 driver.setLongitude(driverSignupRequest.getLongitude());
		 
		 Driver createdDriver=driverRepository.save(driver);
		 
		 savedlicense.setDriver(createdDriver);
		 savedVehicle.setDriver(createdDriver);
		 
		 licenceRepository.save(savedlicense);
		 vehicleRepository.save(savedVehicle);
		 
		
		  
		return createdDriver;
	}

	private String passwordEncoder(String password) {
	
		return null;
	}

	
	@Override
	public Driver findNearDriver(List<Driver> avialiabledrivers, double pickuplattitude, double pickuplongitude) {
	double min =Double.MAX_VALUE;
	Driver nearestDriver=null;
	
	for(Driver driver:avialiabledrivers) {
		double driverlatitude=driver.getLatitude();
		double driverlongitude= driver.getLongitude();
		
		double distance=distanceCalculator.calculateDistance(driverlongitude, pickuplattitude, pickuplongitude, min);
			if(min>distance) {
				min=distance;
				nearestDriver=driver;
			}
	}
		return nearestDriver;
	}

	@Override
	public Driver findnearestDriver(List<Driver> avialiabledrivers, double pickuplattitude, double pickuplongitude) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Driver getReqDriverProfile(String jwtString) throws DriverException {
	String email=jwtUtil.getEmailFromJwt(jwtString);
	Driver driver=driverRepository.findByEmail(email);
	
	if(driver==null){
	 throw new DriverException("driver not exist with email "+email);	
	}
		return driver;
	}

	@Override
	public Ride getDriversCurrentRide(Integer driverid) throws DriverException {
		Driver driver=findDriverByid(driverid);
		return driver.getCurrentRide();
	}

	@Override
	public List<Ride>getallocatedRides(Integer driverId)throws DriverException{
		List<Ride>allocatedRides=driverRepository.getAllocatedRides(driverId);
		return allocatedRides;
		
	}
	
	@Override
	public Driver findDriverByid(Integer driverid) throws DriverException {
		Optional<Driver> opt = driverRepository.findById(driverid);
		if (opt.isPresent()) {
			return opt.get();
		}
		throw new DriverException("Driver not exixt with id " + driverid);
	}
	
	@Override
	public List<Ride>completedRides(Integer driverId)throws DriverException{
		List<Ride>rides=driverRepository.getCompletedRide(driverId);
		return rides;
	}

	@Override
	public List<Driver> getAvailableDrivers(double pickupattitude, double pickuplongitude, double radius, Ride ride) {
		List<Driver> allDrivers= driverRepository.findAll();
		List<Driver>aviliableDrivers=new ArrayList<>();
		for(Driver driver:allDrivers) {
			if(driver.getCurrentRide()!=null && driver.getCurrentRide().getStatus()!=RideStatus.COMPLETED) {
				continue;	
			}
			if (ride.getDeclinedDrivers() == driver.getId()) {
			System.out.println("Its containers");
			continue;
		}
			
			double driverlatitude=driver.getLatitude();
			double driverLongitude=driver.getLongitude();
			
			double distance =distanceCalculator.calculateDistance(driverLongitude, pickupattitude, pickuplongitude, radius);
				aviliableDrivers.add(driver);
			
		
		}
		return aviliableDrivers;
	}

	@Override
	public Driver findByname(String name) {
	
		return driverRepository.findByname(name);
	}

	@Override
	public Driver findByEmail(String email) {
		
		return driverRepository.findByEmail(email);
	}

}
