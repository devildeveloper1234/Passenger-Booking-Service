package com.App.Passenger.CloudConfiguration;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import com.App.Driver.Entity.Driver;



@FeignClient(value="DRIVER-SERVICE-PROFILE")
public interface RiderOpearion { 
	

	@GetMapping("Driver/Operation/showAvailableDriver")
	public List<Driver> showAvailableDrivers();
}
