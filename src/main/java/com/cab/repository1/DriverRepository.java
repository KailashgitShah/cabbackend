package com.cab.repository1;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cab.Model.Driver;
import com.cab.Model.Ride;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Integer> {

    public Driver findByname(String name);

    public Driver findByEmail(String email);

    @Query("SELECT r FROM Ride r WHERE r.driver.id = :driverId AND r.status = com.cab.Model.RideStatus.COMPLETED")
    public List<Ride> getCompletedRide(Integer driverId);

    @Query("SELECT r FROM Ride r WHERE r.driver.id = :driverId AND r.status = com.cab.Model.RideStatus.ALLOCATED")
    public List<Ride> getAllocatedRides(Integer driverId);

}
