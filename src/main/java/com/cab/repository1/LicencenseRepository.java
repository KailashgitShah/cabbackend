package com.cab.repository1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cab.Model.License;
import com.cab.Model.Vehicle;
import com.cab.dto.LicenseDto;


@Repository
public interface LicencenseRepository  extends JpaRepository<License, Integer>{

	License save(License savedlicense);

	
}
