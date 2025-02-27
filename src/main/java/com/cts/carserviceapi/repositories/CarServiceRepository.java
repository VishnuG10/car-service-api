package com.cts.carserviceapi.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cts.carserviceapi.models.CarService;

@Repository
public interface CarServiceRepository extends JpaRepository<CarService, Long>{

}