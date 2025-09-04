package com.cab.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Service;

import ch.qos.logback.core.util.Duration;

@Service
public class Calculaters {
	private static int EARTH_RADIUS=6371;
public double calculateDistance(double sourcelat, double sourcelng,
		double destlat ,double deslong) {
	double dlat=Math.toRadians(destlat-sourcelat);
	double dlang=Math.toRadians(deslong-sourcelng);
	double a=Math.sin(dlat/2)*Math.sin(dlat/2)+Math.cos(Math.toRadians(sourcelat))
	*Math.cos(Math.toRadians(destlat))*Math.sin(dlang/2)*Math.sin(dlat/2);
	
	double c=2*Math.atan2(Math.sqrt(a),Math.sqrt(1-a));
	double distance=EARTH_RADIUS*c;
	return distance;
	

	
}


public long calculateDuration(LocalDateTime startTime, LocalDateTime endTime) {
    return ChronoUnit.SECONDS.between(startTime, endTime);
 
}

public double calculatefare(double diatnace) {
	double basefare=11;
	double totalfare=basefare*diatnace;
	return totalfare;
}



}
