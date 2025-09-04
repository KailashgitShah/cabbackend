package com.cab.repository1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cab.Model.Vehicle;

@Repository

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

}
