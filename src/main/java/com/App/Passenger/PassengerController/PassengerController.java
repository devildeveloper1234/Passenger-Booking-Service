package com.App.Passenger.PassengerController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.App.Driver.Entity.Driver;
import com.App.Passenger.CloudConfiguration.RiderOpearion;
import com.App.Passenger.Entity.Passenger;
import com.App.Passenger.PassengerService.PassengerServiceImpl;

@RequestMapping("/Passenger/Operation")
@RestController
public class PassengerController {

	private static final Logger logger = LoggerFactory.getLogger(PassengerController.class);

	@Autowired
	private PassengerServiceImpl service;
	
	@Autowired
	private RiderOpearion callDriver;

 // @PostMapping to save the Passenger
	@PostMapping("/savePassenger")
	public ResponseEntity<Passenger> savePassenger(@RequestBody Passenger passenger) {
		Passenger saved = service.addpassenger(passenger);

		logger.info("Passenger is Saved.....!");
		return ResponseEntity.ok(saved);
	}
	
	public ResponseEntity<List<Driver>> allAvailableDrivers(){
		List<Driver> showAvailableDrivers = callDriver.showAvailableDrivers();
		return ResponseEntity.ok(showAvailableDrivers);
		
		
	}
}
