package com.carbonx.model;

import java.io.Serializable;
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

import lombok.Data;

@Entity
@Data
@Table(name = "scope1_entity", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id", "team_id", "activity", "sub_activity", "name", "description",
//		"quantity", "total_weight",
		"weight_unit", "supplier_specific_ef", "total_goods_services_cost", "vehicle_id", "fuel_type", "fuel_name",
		"fuel_quantity", "fuel_quantity_unit", "fuel_cost", "fuel_cost_unit", 
//		"transaction_date", 
		"distance","distance_unit", "location_id", "source_id", "process_id", "po_id", "energy_type", "energy_provider_name",
		"energy_provider_location", 
//		"energy_consumed_quantity", "energy_emission_factor"
		}) })
public class Scope1Entity implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column
	private int entity;

	@Column
	private String region;

	@Column
	private String country;

	@Column(name = "bu_id", columnDefinition = "uuid")
	private UUID buID;

	@Column(name = "bu_name")
	private String buName;

	@Column(name = "team_id", columnDefinition = "uuid")
	private UUID teamID;

	@Column(name = "team_name")
	private String teamName;

	@Column
	private String activity;

	@Column(name = "sub_activity")
	private String subActivity;

	@Column
	private String name;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column(name = "quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double quantity;

	@Column(name = "total_weight", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalWeight;

	@Column(name = "weight_unit")
	private String weightUnit;

	@Column(name = "supplier_specific_ef")
	private String supplierSpecificEF;

	@Column(name = "total_goods_services_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalGoodServiceCost;

	@Column(name = "vehicle_id")
	private int vehicleID;

	@Column(name = "fuel_type")
	private String fuelType;

	@Column(name = "fuel_name")
	private String fuelName;

	@Column(name = "fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelQuantity;

	@Column(name = "fuel_quantity_unit")
	private String fuelQuantityUnit;

	@Column(name = "fuel_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelCost;

	@Column(name = "fuel_cost_unit")
	private String fuelCostUnit;

	@Column(name = "transaction_date")
	private Date transactionDate;

	@Column(name = "distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double distance;

	@Column(name = "distance_unit")
	private String distanceUnit;

	@Column(name = "location_id")
	private String locationID;

	@Column(name = "source_id")
	private String sourceID;

	@Column(name = "process_id")
	private String processID;

	@Column(name = "po_id")
	private String poId;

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

	@Column(name = "quantity_of_refrigerant_leakage", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double quantityOfRefrigerantLeakage;

	@Column(name = "refrigerant_gas_leakage_Name")
	private String refrigerantGasLeakageName;

	@Column(name = "refrigerant_gas_leakage_Type")
	private String refrigerantGasLeakageType;

	@Column(name = "refrigerant_gas_emission_includes")
	private String refrigerantGasEmissionIncludes;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "total_scope1_emission")
	private String totalScope1Emission;

	@Column(name = "client_id")
	private String clientId;

	@Column(name = "method_name")
	private String methodName;

	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;

	@Transient
	private Optional<VehicleMaster> vehicleMaster;

}
