package com.cab.Request;

public class RideRequest {

	
	private double pickupLongitude;
	private double pickupLattitude;
	private double destinationLongitude;
	private  double destinationaLattitude;
	private String pickupArea;
	private String DestiantionArea;
	
	public RideRequest() {
		
	}

	public double getPickupLongitude() {
		return pickupLongitude;
	}

	public void setPickupLongitude(double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}

	public double getPickupLattitude() {
		return pickupLattitude;
	}

	public void setPickupLattitude(double pickupLattitude) {
		this.pickupLattitude = pickupLattitude;
	}

	public double getDestinationLongitude() {
		return destinationLongitude;
	}

	public void setDestinationLongitude(double destinationLongitude) {
		this.destinationLongitude = destinationLongitude;
	}

	public double getDestinationaLattitude() {
		return destinationaLattitude;
	}

	public void setDestinationaLattitude(double destinationaLattitude) {
		this.destinationaLattitude = destinationaLattitude;
	}

	public String getPickupArea() {
		return pickupArea;
	}

	public void setPickupArea(String pickupArea) {
		this.pickupArea = pickupArea;
	}

	public String getDestiantionArea() {
		return DestiantionArea;
	}

	public void setDestiantionArea(String destiantionArea) {
		DestiantionArea = destiantionArea;
	}
}
