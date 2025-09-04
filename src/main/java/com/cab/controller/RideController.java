//package com.cab.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.config.authentication.UserServiceBeanDefinitionParser;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestHeader;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.cab.Dtomapper.DtoMapper;
//import com.cab.Exception.DriverException;
//import com.cab.Exception.RideException;
//import com.cab.Exception.UserException;
//import com.cab.Model.Driver;
//import com.cab.Model.Ride;
//import com.cab.Model.User;
//import com.cab.Request.RideRequest;
//import com.cab.Request.StartRideRequest;
//import com.cab.Response.MessageResponse;
//import com.cab.Service.DriverService;
//import com.cab.Service.RideService;
//import com.cab.Service.UserService;
//import com.cab.dto.RideDTO;
//
//
//
//@RestController
//@RequestMapping("/api/rides")
//public class RideController {
//
//	@Autowired
//	private RideService rideService;
//
//	@Autowired
//	private DriverService driverService;
//
//	@Autowired
//	private UserService userService;
//
//	@PostMapping("/request")
//	public ResponseEntity<RideDTO> userRequestRideHandler(@RequestBody RideRequest rideRequest,
//			@RequestHeader("Authorization") String jwt) throws DriverException, UserException {
//		User user = userService.getreqUserProfile(jwt);
//		Ride ride = rideService.requestedRide(rideRequest, user);
//		RideDTO rideDto = DtoMapper.toRideDto(ride);
//
//		return new ResponseEntity<>(rideDto, HttpStatus.ACCEPTED);
//	}
//
//	@PutMapping("/{rideId}/accept")
//	public ResponseEntity<MessageResponse> accepthandler(@PathVariable Integer rideId) throws RideException {
//		rideService.acceptRide(rideId);
//		MessageResponse response = new MessageResponse("Ride accepted by Driver");
//
//		return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
//	}
//
//	@PutMapping("{rideid}/decline")
//	public ResponseEntity<MessageResponse> declineRidehandler(@RequestHeader("Authorization") String jwt,
//			@PathVariable Integer rideId) throws RideException, DriverException, UserException {
//		Driver driver = driverService.getReqDriverProfile(jwt);
//		rideService.declineRide(rideId, driver.getId());
//		MessageResponse response = new MessageResponse("Ride declined by driver");
//
//		return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
//
//	}
//
//	@PutMapping("{rideid}/start")
//	public ResponseEntity<MessageResponse> rideStarthandler(@RequestBody StartRideRequest req,
//			@PathVariable Integer rideId) throws RideException, DriverException, UserException {
//		rideService.startRide(rideId, req.getOtp());
//
//		MessageResponse response = new MessageResponse("Ride is Started");
//
//		return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
//
//	}
//
//	@PutMapping("{rideid}/complete")
//	public ResponseEntity<MessageResponse> ridecompletehandler(@PathVariable Integer rideId)
//			throws RideException, DriverException, UserException {
//		rideService.completeRide(rideId);
//		MessageResponse response = new MessageResponse("Ride is Completed thnakyou");
//
//		return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
//
//	}
//
//	@GetMapping("/rideId")
//	public ResponseEntity<RideDTO> findRideByHandler(@PathVariable Integer rideId,
//			@RequestHeader("Authoriztion") String jwt) throws RideException, UserException {
//
//		User user = userService.getreqUserProfile(jwt);
//		Ride ride = rideService.findRideById(rideId);
//		RideDTO rideDTO = DtoMapper.toRideDto(ride);
//
//		return new ResponseEntity<RideDTO>(rideDTO, HttpStatus.ACCEPTED);
//	}
//
//}
