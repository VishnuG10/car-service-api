package com.cts.carserviceapi.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
 
import com.cts.carserviceapi.repositories.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CRUDTest {
	private CarService carService;
	@Autowired
	private CarServiceRepository carServiceRepository;
	
	// JUnit test for saveCarService
	@BeforeEach
	public void createCarServiceInstance() {
		carService = new CarService();
	}
	@Test
	@Order(1)
	@Rollback(value = false)
	public void saveCarserviceTest() {
		List<String> knownIssues=new ArrayList();
		knownIssues.add("Oil Change");
		knownIssues.add("Brake Issue");
		carService.setIssueID(1L);
		carService.setKnownIssues(knownIssues);
		carService.setCost(150);
		carService.setGivenDate(LocalDate.parse("2001-01-01"));
		carService.setExpDeliveryDate(LocalDate.parse("2001-01-01"));
		carService.setCreatedDateTime(LocalDateTime.parse("2024-03-06T11:00:36.521"));
		carService.setUpdatedDateTime(LocalDateTime.parse("2024-03-06T11:00:36.521"));
		this.carServiceRepository.save(carService);
		assertNotNull(carService);
	}
	@Test
	@Order(2)
	public void getCarServiceTest() {
		CarService carService1 = this.carServiceRepository.findById(2L).get();
		assertEquals(carService1.getIssueID(),2L);
	}
	@Test
	@Order(3)
	public void getListOfCarServicesTest() {
		List<CarService> carServices = this.carServiceRepository.findAll();
		assertTrue(carServices.size() > 0);
	}
	@Test
	@Order(4)
	@Rollback(value = false)
	public void updateCarServiceTest() {
		CarService carService2 = this.carServiceRepository.findById(2L).get();
		carService2.setCost(30);
		CarService carServiceUpdated = this.carServiceRepository.save(carService2);
		assertEquals(carServiceUpdated.getCost(),30);
	}
	@Test
	@Order(5)
	@Rollback(value = false)
	public void deleteCarServiceTest() {
		carServiceRepository.deleteById(6L);
		CarService carService3 = null;
		Optional<CarService> optionalService = carServiceRepository.findById(6L);
		if (optionalService.isPresent()) {
			carService3 = optionalService.get();
		}
		assertNull(carService3);
	}
}
