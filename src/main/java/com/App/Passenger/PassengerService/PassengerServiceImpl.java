package com.App.Passenger.PassengerService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.App.Passenger.Entity.Passenger;
import com.App.Passenger.IRepository.PassengerRepository;
import com.App.Passenger.Iservice.IPassenger;

@Service
public class PassengerServiceImpl implements IPassenger {

	private static final Logger logger = LoggerFactory.getLogger(PassengerServiceImpl.class);

	@Autowired
	private PassengerRepository passengerRepo;

	@Override
	public Passenger addpassenger(Passenger passenger) {

		Passenger save = passengerRepo.save(passenger);
		
		return save;
	}

}
