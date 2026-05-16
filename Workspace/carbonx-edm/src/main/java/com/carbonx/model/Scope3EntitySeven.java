package com.carbonx.model;

import java.sql.Date;
import java.util.Optional;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "scope3_entity7", schema = "public", uniqueConstraints = {
		@UniqueConstraint(columnNames = { "region", "country", "bu_id", "team_id", "activity", "sub_activity",
				"bu_name", "team_name ", "fuel_type", "fuel_name", 
//				"distance",
				 "distance_unit","emp_name", "emp_id", "fuel_quantity_unit",
//				"commuting_date",
				"commuting_reason", "vehicle_id", "wfh_energy_name", "wfh_energy_type", 
				 "energy_emission_factor",
				"wfh_emissions","quantity_of_refrigerant_leakage","refrigerant_gas_leakage_name",
				"refrigerant_gas_leakage_type", "refrigerant_leakage_emission_includes",
//				"total_emissions", "count_of_employees",
				"working_days_per_year" }) })

public class Scope3EntitySeven {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String region;

	private String country;

	@Column(name = "bu_id", columnDefinition = "uuid")
	private UUID buID;

	@Column(name = "bu_name")
	private String buName;

	@Column(name = "team_id", columnDefinition = "uuid")
	private UUID teamID;
	
	@Column(name = "team_name")
	private String teamName;

	private String activity;

	@Column(name = "sub_activity")
	private String subActivity;

	@Column(name = "distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double distance;

	@Column(name = "distance_unit")
	private String distanceUint;

	@Column(name = "fuel_name")
	private String fuelName;

	@Column(name = "fuel_type")
	private String fuelType;

	@Column(name = "fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelQuantity;

	@Column(name = "fuel_quantity_unit")
	private String fuelQuantityUnit;

	@Column(name = "emp_name")
	private String empName;

	@Column(name = "emp_Id")
	private String empID;

	@Column(name = "commuting_date")
	private Date commutingDate;

	@Column(name = "commuting_reason")
	private String commutingReason;

	@Column(name = "vehicle_id")
	private int vehicleID;

	@Column(name = "wfh_energy_name")
	private String wfhEnergyName;

	@Column(name = "wfh_energy_type")
	private String wfhEnergyType;

	@Column(name = "wfh_energy_amount", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double wfhEnergyAmount;

	@Column(name = "count_of_employees", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double countOfEmployees;

	@Column(name = "working_days_per_year")
	private String workingDaysPerYear;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "energy_type")
	private String energyType;

	@Column(name = "energy_provider_name")
	private String energyProviderName;

	@Column(name = "energy_provider_location")
	private String energyProviderLocation;

	@Column(name = "energy_consumed_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double energyConsumedQuantity;

	@Column(name = "energy_emission_factor")
	private String energyEmissionFactor;

	@Column(name = "quantity_of_refrigerant_leakage")
	private String quantityOfRefrigerantLeakage;

	@Column(name = "refrigerant_gas_leakage_name")
	private String refrigerantGasLeakageName;

	@Column(name = "refrigerant_gas_leakage_type")
	private String refrigerantGasLeakageType;

	@Column(name = "refrigerant_leakage_emission_includes")
	private String refrigerantLeakageEmissionIncludes;

	@Column(name = "wfh_emissions")
	private String wfhEmissions;

	@Column(name = "total_emissions", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalEmissions;

	@Column(name = "client_id")
	private String clientId;

	@Column(name = "method_Name")
	private String methodName;

	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;

	@Transient
	private Optional<VehicleMaster> vehicleMaster;
}
