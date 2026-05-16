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
@Table(name = "scope3_entity6", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country","bu_id", "bu_name","team_id","team_name", "activity", "sub_activity", "business_travel_type", "business_travel_class","vehicle_id","vehicle_type",
		"vehicle_segment","origin_country", "origin_lat_long", "destination_country", "dest_lat_long",
//		"distance", 
		"distance_unit",
		"fuel_type", "fuel_name", 
//		"fuel_quantity", 
		"fuel_quantity_unit", "fuel_efficiency", 
//		"travel_cost",
		"travel_cost_unit", "accommodation_type", "night_stay", "night_stay_unit", "people_travelled", "stay_or_room",
		"industrial_process_type", "check_in", "check_out",
//		"invoice_date"
	 	}) })

public class Scope3EntitySix {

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

	@Column(name = "business_travel_type")
	private String businessTravelType;

	@Column(name = "business_travel_class")
	private String businessTravelClass;

	@Column(name = "vehicle_id")
	private int vehicleID;

	@Column(name = "vehicle_type")
	private String vehicleType;

	@Column(name = "vehicle_segment")
	private String vehicleSegment;

	@Column(name = "origin_country")
	private String originCountry;

	@Column(name = "origin_lat_long")
	private String originLatLong;

	@Column(name = "destination_country")
	private String destinationCountry;

	@Column(name = "dest_lat_long")
	private String destLatLong;

	@Column(name = "distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double distance;

	@Column(name = "distance_unit")
	private String distanceUnit;

	@Column(name = "fuel_type")
	private String fuelType;

	@Column(name = "fuel_name")
	private String fuelName;

	@Column(name = "fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelQuantity;

	@Column(name = "fuel_quantity_unit")
	private String fuelQuantityUnit;

	@Column(name = "fuel_efficiency")
	private String fuelEfficiency;

	@Column(name = "travel_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double travelCost;

	@Column(name = "travel_cost_unit")
	private String travelCostUnit;

	@Column(name = "accommodation_type")
	private String accommodationType;

	@Column(name = "night_stay")
	private String nightStay;

	@Column(name = "night_stay_unit")
	private String nightStayUnit;

	@Column(name = "people_travelled")
	private String peopleTravelled;

	@Column(name = "stay_or_room")
	private String stayOrRoom;

	@Column(name = "industrial_process_type")
	private String industrialProcessType;

	@Column(name = "check_in")
	private String checkIn;

	@Column(name = "check_out")
	private String checkOut;

	@Column(name = "invoice_date")
	private Date invoiceDate;

	@Column(name = "energy_type")
	private String energyType;

	@Column(name = "energy_provider_name")
	private String energyProviderName;

	@Column(name = "energy_provider_location")
	private String energyProviderLocation;

	@Column(name = "energy_consumed_quantity")
	private String energyConsumedQuantity;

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

	@Column(name = "data_date")
	private Date dataDate;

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
