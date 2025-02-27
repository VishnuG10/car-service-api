package com.cts.carserviceapi.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Car")
public class Car {

	@Id
	@Column(name = "Registration_No")
	private String carRegNo;
	@Column(name = "Car_Make")
	private String carMake;
	@Column(name = "Car_Model")
	private String carModel;
	@Column(name = "Chassis_No")
	private int carChassisNo;
	@ManyToOne(fetch=FetchType.EAGER,cascade = CascadeType.ALL)
	@JoinColumn(foreignKey = @ForeignKey(name="Phone_No"),name="Phone_No_FK")
	private Customer customer;
}

