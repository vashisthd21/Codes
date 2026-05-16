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
@Table(name = "scope3_entity10", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id","bu_name", "team_id","team_name", "activity", "sub_activity", "purchase_id", "date_of_purchase", "org_function",
		"purchased_goods", "purchase_reason", "supplier_id", "supplier_name", "service_type", "service_id",
//		"amount_of_capital_goods", "qty_of_capital_goods",  "amount_of_leakage","amount_of_fuel_used",
		"unit_amount_of_goods", "fuel_type", 
		"emission_factor_for_fuel_source", "e1_emissions_due_to_fuel_consumed", "electricity_source",
		"quantity_of_electricity_consumed", "emission_factor_for_electricity", "e2_electricity_emissions","emission_factor_of_refrigerant", "e3_refrigerant_emissions","waste_type",
		"refrigerant_type", "emission_factor_of_refrigerant","emission_factor_specific_to_waste" }) })
public class Scope3EntityTen {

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

	@Column(name = "purchase_id")
	private String purchaseID;

	@Column(name = "date_of_purchase")
	private Date dateOfPurchase;

	@Column(name = "org_function")
	private String orgFunction;

	@Column(name = "purchased_goods")
	private String purchasedGoods;

	@Column(name = "purchase_reason")
	private String purchaseReason;

	@Column(name = "supplier_id")
	private String supplierID;

	@Column(name = "supplier_name")
	private String supplierName;

	@Column(name = "service_type")
	private String serviceType;

	@Column(name = "service_id")
	private String serviceID;

	@Column(name = "amount_of_capital_goods", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountOfCapitalGoods;

	@Column(name = "qty_of_capital_goods", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyOfCapitalGoods;

	@Column(name = "unit_amount_of_goods")
	private String unitAmountOfGoods;

	@Column(name = "fuel_type")
	private String fuelType;

	@Column(name = "amount_of_fuel_used", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountOfFuelUsed;

	@Column(name = "emission_factor_for_fuel_source")
	private String emissionFactorForFuelSource;

	@Column(name = "e1_emissions_due_to_fuel_consumed")
	private String e1EmissionsDueToFuelConsumed;

	@Column(name = "electricity_source")
	private String electricitySource;

	@Column(name = "quantity_of_electricity_consumed")
	private String quantityOfElectricityConsumed;

	@Column(name = "emission_factor_for_electricity")
	private String emissionFactorForElectricity;

	@Column(name = "e2_electricity_emissions")
	private String e2ElectricityEmissions;

	@Column(name = "refrigerant_type")
	private String refrigerantType;

	@Column(name = "amount_of_leakage", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountOfLeakage;

	@Column(name = "emission_factor_of_refrigerant")
	private String emissionFactorOfRefrigerant;

	@Column(name = "e3_refrigerant_emissions")
	private String e3RefrigerantEmissions;

	@Column(name = "waste_type")
	private String wasteType;

	@Column(name = "amount_of_waste_generated")
	private String amountOfWasteGenerated;

	@Column(name = "emission_factor_specific_to_waste")
	private String emissionFactorSpecificToWaste;

	@Column(name = "e4_waste_output_emissions")
	private String e4WasteOutputEmissions;

	@Column(name = "downstream_processing_of_sold_products_emission")
	private String downstreamProcessingOfSoldProductsEmission;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "method_Name")
	private String methodName;

	@Column(name = "client_id")
	private String clientId;

	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;

	@Transient
	@Column(name = "vehicle_name")
	public String vehicleName;

	@Transient
	private Optional<VehicleMaster> vehicleMaster;
}
