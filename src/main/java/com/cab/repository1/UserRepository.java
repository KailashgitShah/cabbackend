package com.cab.repository1;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.cab.Model.Ride;
import com.cab.Model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    // Method to find User by email
    public User findByEmail(String email);

   
	
    @Query("SELECT r FROM Ride r WHERE r.status = 'COMPLETED' AND r.user.id = :userId")
    public List<Ride> getCompletedRides(@Param("userId") Integer userId);

	
}
