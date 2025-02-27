package com.cts.carserviceapi.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "CarService")

public class CarService {
	
	@Id
	@JsonIgnore
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	@Column(name="Issue_Id")
	private long issueID;
	@Column(name="Known_Issues")
	@NotNull(message = "Known issues should not be null")
	private List<String> knownIssues;
	@Column(name="Cost")
	@Positive(message = "Cost should be greater than zero")
	private int cost;
	@Column(name="Given_Date")
	private LocalDate givenDate;
	@Column(name="Excepted_DeliveryDate")
	private LocalDate expDeliveryDate;
	@Column(name="Created_DateTime")
	private LocalDateTime createdDateTime;
	@Column(name="Updated_DateTime")
	private LocalDateTime updatedDateTime;

	@OneToOne(fetch=FetchType.LAZY,cascade = CascadeType.ALL)
	@JoinColumn(foreignKey = @ForeignKey(name="Registration_No"),name="Registration_No_FK")
	private Car car;
	
}
