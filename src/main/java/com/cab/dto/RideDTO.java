package com.cab.dto;

import java.time.LocalDateTime;

import com.cab.Model.PaymentDetails;
import com.cab.Model.RideStatus;



public class RideDTO {

	
	private Integer idInteger;
	private UserDTO user;
	private DriverDTO driver;
	private double pickupLattitude;
	private double pickupLongitude;
	private double destinationLattitude;
	private double destinationLongitude;
	private String pickupArea;
	private String destinationArea;
	private double distance;
	private long duration;
	private RideStatus status;
	private LocalDateTime staDateTime;
	private LocalDateTime enDateTime;
	private double fare;
	private PaymentDetails paymentDetails;
	private int otp;
	public Integer getIdInteger() {
		return idInteger;
	}
	public void setIdInteger(Integer idInteger) {
		this.idInteger = idInteger;
	}
	public UserDTO getUser() {
		return user;
	}
	public void setUser(UserDTO user) {
		this.user = user;
	}
	public DriverDTO getDriver() {
		return driver;
	}
	public void setDriver(DriverDTO driver) {
		this.driver = driver;
	}
	public double getPickupLattitude() {
		return pickupLattitude;
	}
	public void setPickupLattitude(double pickupLattitude) {
		this.pickupLattitude = pickupLattitude;
	}
	public double getPickupLongitude() {
		return pickupLongitude;
	}
	public void setPickupLongitude(double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}
	public double getDestinationLattitude() {
		return destinationLattitude;
	}
	public void setDestinationLattitude(double destinationLattitude) {
		this.destinationLattitude = destinationLattitude;
	}
	public double getDestinationLongitude() {
		return destinationLongitude;
	}
	public void setDestinationLongitude(double destinationLongitude) {
		this.destinationLongitude = destinationLongitude;
	}
	public String getPickupArea() {
		return pickupArea;
	}
	public void setPickupArea(String pickupArea) {
		this.pickupArea = pickupArea;
	}
	public String getDestinationArea() {
		return destinationArea;
	}
	public void setDestinationArea(String destinationArea) {
		this.destinationArea = destinationArea;
	}
	public double getDistance() {
		return distance;
	}
	public void setDistance(double distance) {
		this.distance = distance;
	}
	public long getDuration() {
		return duration;
	}
	public void setDuration(long duration) {
		this.duration = duration;
	}
	public RideStatus getStatus() {
		return status;
	}
	public void setStatus(RideStatus status) {
		this.status = status;
	}
	public LocalDateTime getStaDateTime() {
		return staDateTime;
	}
	public void setStaDateTime(LocalDateTime staDateTime) {
		this.staDateTime = staDateTime;
	}
	public LocalDateTime getEnDateTime() {
		return enDateTime;
	}
	public void setEnDateTime(LocalDateTime enDateTime) {
		this.enDateTime = enDateTime;
	}
	public double getFare() {
		return fare;
	}
	public void setFare(double fare) {
		this.fare = fare;
	}
	public PaymentDetails getPaymentDetails() {
		return paymentDetails;
	}
	public void setPaymentDetails(PaymentDetails paymentDetails) {
		this.paymentDetails = paymentDetails;
	}
	public int getOtp() {
		return otp;
	}
	public void setOtp(int otp) {
		this.otp = otp;
	}
	public RideDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
