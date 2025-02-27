package com.cts.carserviceapi.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cts.carserviceapi.dto.ResponseWrapper;
import com.cts.carserviceapi.exceptions.InvalidDateException;
import com.cts.carserviceapi.exceptions.InvalidDateTimeException;
import com.cts.carserviceapi.models.CarService;
import com.cts.carserviceapi.services.CarServiceService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/carservices")
public class CarServiceController {
	@Autowired
	private CarServiceService carServiceService;

	@PostMapping("/addCarService/")
	@CrossOrigin(allowedHeaders = "*", origins = "*", methods = RequestMethod.POST)
	public ResponseEntity<ResponseWrapper> addCarService(@Valid @RequestBody CarService carService) {
		try {
			CarService serviceObj = this.carServiceService.addCarService(carService);
			if (serviceObj != null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper<CarService>(serviceObj));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new ResponseWrapper("Car Service Could not be added"));
			}
		} catch (InvalidDateException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseWrapper("Invalid Date"));

		} catch (InvalidDateTimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseWrapper("Invalid DateTime"));

		}

	}

	@GetMapping("/getAllServices/")
	@CrossOrigin(allowedHeaders = "*", origins = "*", methods = RequestMethod.GET)
	public ResponseEntity<ResponseWrapper<List<CarService>>> getAllServices() {
		return ResponseEntity.status(HttpStatus.OK)
				.body(new ResponseWrapper<List<CarService>>(this.carServiceService.getCarServices()));
	}

	@GetMapping(value = "/getCarService/{issueId}", produces = { "application/json" })
	@CrossOrigin(allowedHeaders = "*", origins = "*", methods = RequestMethod.GET)
	public ResponseEntity<ResponseWrapper> getCarServiceById(@PathVariable("issueId") long issueId) {
		CarService carService = this.carServiceService.getServiceById(issueId);
		if (carService != null) {
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<CarService>(carService));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseWrapper("Car Service Could not be found"));
		}

	}

	@DeleteMapping("/deleteCarService/{issueId}")
	@CrossOrigin(allowedHeaders = "*", origins = "*", methods = RequestMethod.GET)
	public ResponseEntity<ResponseWrapper> deleteCarServiceById(@PathVariable("issueId") long issueId) {
		boolean flag = carServiceService.deleteService(issueId);

		if (flag) {
			return ResponseEntity.status(HttpStatus.ACCEPTED)
					.body(new ResponseWrapper("Car service with issue Id " + issueId + " removed"));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseWrapper("Car Service Could not be found"));
		}
	}

	@PutMapping("/updateCarService/{issueId}")
	@CrossOrigin(allowedHeaders = "*", origins = "*", methods = RequestMethod.GET)
	public ResponseEntity<ResponseWrapper> updateCarService(@PathVariable("issueId") long issueId, int cost,
			LocalDate expDeliveryDate) {
		CarService carService = carServiceService.updateService(issueId, cost, expDeliveryDate);

		if (carService != null) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new ResponseWrapper("Car service with issue Id " + issueId + " updated"));
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ResponseWrapper("Car Service Could not be found"));
		}
	}
}