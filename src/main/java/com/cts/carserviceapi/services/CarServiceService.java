package com.cts.carserviceapi.services;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.hibernate.query.NativeQuery.ReturnableResultNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.carserviceapi.exceptions.InvalidDateException;
import com.cts.carserviceapi.exceptions.InvalidDateTimeException;
import com.cts.carserviceapi.models.Car;
import com.cts.carserviceapi.models.CarService;
import com.cts.carserviceapi.models.Customer;
import com.cts.carserviceapi.repositories.CarRepository;
import com.cts.carserviceapi.repositories.CarServiceRepository;
import com.cts.carserviceapi.repositories.CustomerRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaUpdate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import lombok.Data;

@Service
@Transactional
public class CarServiceService {
	@Autowired
	private CarServiceRepository carServiceRepository;
	@Autowired
	private CustomerRepository customerRepository;
	@Autowired
	private CarRepository carRepository;

	public CarService addCarService(CarService carService) {
		long phNo = carService.getCar().getCustomer().getPhoneNo();
		if(carService.getExpDeliveryDate()==null || carService.getGivenDate()==null) {
			throw new InvalidDateException("Date invalid");
		}
		else if(carService.getExpDeliveryDate()==null || carService.getGivenDate()==null) {
			throw new InvalidDateTimeException("Date invalid");
		}
		else {
		Optional<Customer> customer = customerRepository.findById(phNo);
		if (customer.isEmpty()) {
			try {
				return this.carServiceRepository.save(carService);
			} catch (IllegalArgumentException e) {
				return null;
			} 

		} else {
			Customer customer2 = carService.getCar().getCustomer();
			CarService carService2 = carService;
			carService2.getCar().setCustomer(null);

			this.carServiceRepository.save(carService2);
			updatePhNo(carService, customer2);
			return carService;
		}
		}
	}
	public List<CarService> getCarServices() {
		return this.carServiceRepository.findAll();
	}
	public CarService getServiceById(long issueId) {
		return this.carServiceRepository.findById(issueId).orElse(null);
	}

	public boolean deleteService(long issueId) {
		CarService carService=getServiceById(issueId);
		if(carService!=null) {
		carService.getCar().setCustomer(null);
		carService.setCar(null);
		}
		if (this.getServiceById(issueId) != null) {
			this.carServiceRepository.deleteById(issueId);
			return true;
		} else {
			return false; 
		}
	}

	public CarService updateService(long issueId, int cost, LocalDate expDeliveryDate) {
		CarService carService = this.getServiceById(issueId);
		if (carService != null) {
			carService.setCost(cost);
			carService.setExpDeliveryDate(expDeliveryDate);
			return carServiceRepository.save(carService);
		} else {
			return null;
		}

	}

	public void updatePhNo(CarService carService, Customer customer) {
		Car car=this.carRepository.findById(carService.getCar().getCarRegNo()).orElse(null);
		if(car!=null) {
			car.setCustomer(customer);
			carRepository.save(car);
		}
	}
}