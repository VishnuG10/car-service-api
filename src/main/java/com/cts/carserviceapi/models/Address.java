package com.cts.carserviceapi.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
@Table(name = "Address")
public class Address {

	@Column(name = "Door_No", nullable = false)
	@Size(max = 5,message = "Door number must be less than 5 characters")
	private String doorNo;
	@Column(name = "Street_Name", nullable = false)
	private String streetName;
	@Column(name = "City", nullable = false)
	private String city;
	@Column(name = "Pincode")
	private long pinCode;

}
