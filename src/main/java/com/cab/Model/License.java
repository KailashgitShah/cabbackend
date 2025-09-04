package com.cab.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class License {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	private String  LicenseNumber;
	private String  LicenseState;
	private String  LicenseExpirationDate;
	
	
	@JsonIgnore
	@OneToOne(cascade = CascadeType.ALL)
	private Driver driver;


	public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getLicenseNumber() {
		return LicenseNumber;
	}


	public void setLicenseNumber(String licenseNumber) {
		LicenseNumber = licenseNumber;
	}


	public String getLicenseState() {
		return LicenseState;
	}


	public void setLicenseState(String licenseState) {
		LicenseState = licenseState;
	}


	public String getLicenseExpirationDate() {
		return LicenseExpirationDate;
	}


	public void setLicenseExpirationDate(String licenseExpirationDate) {
		LicenseExpirationDate = licenseExpirationDate;
	}


	public Driver getDriver() {
		return driver;
	}


	public void setDriver(Driver driver) {
		this.driver = driver;
	}
	
	public  License() {
		
	}
}
