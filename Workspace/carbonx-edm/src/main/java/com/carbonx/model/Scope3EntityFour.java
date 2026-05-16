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
@Table(name = "scope3_entity4", schema = "public", uniqueConstraints = {
		@UniqueConstraint(columnNames = { "region", "country", "bu_id", "team_id", "activity", "sub_activity", "name",
				"description", "source_location_name", "source_lat_long", "dest_location_name", "dest_lat_long",
				"fuel_name", "fuel_type", "vehicle_id", 
//				"transportation_cost", 
				"transportation_cost_unit",
//				"fuel_quantity",
				"fuel_quantity_unit", 
//				"distance",
				"distance_unit", "data_quality_type",
				"fuel_consumption", "fuel_economy", "transportation_and_distribution_type", 
//				"consignment_start_date","consignment_reach_date", 
//				"transaction_date", "total_emission",
				"network_id" ,"refrigerant_gas_leakage_name","refrigerant_gas_leakage_type", "refrigerant_leakage_emission_includes"}) })

public class Scope3EntityFour {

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

	private String name;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column(name = "source_location_name")
	private String sourceLocationName;

	@Column(name = "source_lat_long")
	private String sourceLatLong;

	@Column(name = "dest_location_name")
	private String destLocationName;

	@Column(name = "dest_lat_long")
	private String destLatLong;

	@Column(name = "fuel_name")
	private String fuelName;

	@Column(name = "fuel_type")
	private String fuelType;

	@Column(name = "vehicle_id")
	private int vehicleID;

	@Column(name = "transportation_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double transportationCost;

	@Column(name = "transportation_cost_unit")
	private String transportationCostUnit;

	@Column(name = "fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelQuantity;

	@Column(name = "fuel_quantity_unit")
	private String fuelQuantityUnit;

	@Column(name = "total_weight", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalWeight;

	@Column(name = "weight_unit")
	private String weightUnit;

	@Column(name = "load_type")
	private String loadType;

	@Column(name = "distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double distance;

	@Column(name = "distance_unit")
	private String distanceUnit;

	@Column(name = "data_quality_type")
	private String dataQualityType;

	@Column(name = "fuel_consumption")
	private String fuelConsumption;

	@Column(name = "fuel_economy")
	private String fuelEconomy;

	@Column(name = "transportation_and_distribution_type")
	private String transportationAndDistributionType;

	@Column(name = "consignment_start_date")
	private Date consignmentStartDate;

	@Column(name = "consignment_reach_date")
	private Date consignmentReachDate;

	@Column(name = "transaction_date")
	private Date transactionDate;

	@Column(name = "lane_name")
	private String laneName;

	@Column(name = "network_id")
	private String networkID;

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

	@Column(name = "quantity_of_refrigerant_leakage", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double quantityOfRefrigerantLeakage;

	@Column(name = "refrigerant_gas_leakage_name")
	private String refrigerantGasLeakageName;

	@Column(name = "refrigerant_gas_leakage_type")
	private String refrigerantGasLeakageType;

	@Column(name = "refrigerant_leakage_emission_includes")
	private String refrigerantLeakageEmissionIncludes;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "total_emission", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalEmission;

	@Column(name = "client_id")
	private String clientId;

	@Column(name = "method_Name")
	private String methodName;

	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;

	@Transient
	private Optional<VehicleMaster> vehicleMaster;

}
