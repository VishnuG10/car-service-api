package com.cts.carserviceapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.carserviceapi.models.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, String>{

}
