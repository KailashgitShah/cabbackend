package com.cab.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.bytecode.internal.bytebuddy.PrivateAccessorException;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Ride {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	@ManyToOne
	private User user;

	@ManyToOne(cascade = CascadeType.ALL)
	private Driver driver;

	@JsonIgnore
	private List<Integer> declineDrivers = new ArrayList<>();

	private double pickupLattitude;
	private double pickuplongitude;
	private double destinationLatitude;
	private double destinationlongitude;

	private String pickupArea;
	private String destinationArea;
	private Double Distance;
	private long Duration;
	

	private RideStatus status;

	private LocalDateTime startTime;
	private LocalDateTime endTime;

	private Double fare;
	private int otp;

	@Enumerated(EnumType.STRING) // Correct way to map an enum
	private PaymentDetails paymentDetails = PaymentDetails.PENDING;

	public Integer getId() {
		return id;
	}

	public String getDestinationArea() {
		return destinationArea;
	}

	public void setDestinationArea(String destinationArea) {
		this.destinationArea = destinationArea;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Driver getDriver() {
		return driver;
	}

	public void setDriver(Driver driver) {
		this.driver = driver;
	}

	public List<Integer> getDeclineDrivers() {
		return declineDrivers;
	}

	public void setDeclineDrivers(List<Integer> declineDrivers) {
		this.declineDrivers = declineDrivers;
	}

	public double getPickupLattitude() {
		return pickupLattitude;
	}

	public void setPickupLattitude(double pickupLattitude) {
		this.pickupLattitude = pickupLattitude;
	}

	public double getPickuplongitude() {
		return pickuplongitude;
	}

	public void setPickuplongitude(double pickuplongitude) {
		this.pickuplongitude = pickuplongitude;
	}

	public double getDestinationLatitude() {
		return destinationLatitude;
	}

	public void setDestinationLatitude(double destinationLatitude) {
		this.destinationLatitude = destinationLatitude;
	}

	public double getDestinationlongitude() {
		return destinationlongitude;
	}

	public void setDestinationlongitude(double destinationlongitude) {
		this.destinationlongitude = destinationlongitude;
	}

	public String getPickupArea() {
		return pickupArea;
	}

	public void setPickupArea(String pickupArea) {
		this.pickupArea = pickupArea;
	}

	public Double getDistance() {
		return Distance;
	}

	public void setDistance(Double distance) {
		Distance = distance;
	}

	public long getDuration() {
		return Duration;
	}

	public void setDuration(long duration) {
		Duration = duration;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getEndTime() {
		return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}

	public Double getFare() {
		return fare;
	}

	public void setFare(Double fare) {
		this.fare = fare;
	}

	public int getOtp() {
		return otp;
	}

	public void setOtp(int otp) {
		this.otp = otp;
	}

	public PaymentDetails getPaymentDetails() {
		return paymentDetails;
	}

	public void setPaymentDetails(PaymentDetails paymentDetails) {
		this.paymentDetails = paymentDetails;
	}

	public void setStatus(RideStatus status) {
		this.status = status;
	}

	public Ride() {

	}

	public RideStatus getStatus() {

		return null;
	}

	public Integer getDeclinedDrivers() {
		return id;

	}

	

}
