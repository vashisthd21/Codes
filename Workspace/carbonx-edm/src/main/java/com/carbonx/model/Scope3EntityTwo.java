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
@Table(name = "Scope3_Entity2", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id", "team_id", "activity", "sub_activity", "purchase_id", 
//		"date_of_purchase",
		"period_of_transaction", "service_type", "service_id", "supplier_id", "supplier_name",
		"amount_of_capital_goods", "qty_of_capital_goods", "unit_amount_of_goods", "supplier_specific_ef",
		"purchase_reason", "fuel_type", "amount_of_energy_used", "scope_1_2_specific_emission_factor",
		"e1_scope_1_and_scope_2_emissions_by_supplier", "raw_material_type", "amount_of_raw_material_capital",
		"emission_factor_for_raw_material", "e2_material_input_emissions", 
		"origin_point_of_raw_material" }) })
public class Scope3EntityTwo {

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

	@Column(name = "period_of_transaction")
	private String periodOfTransaction;

	@Column(name = "service_type")
	private String servicetype;

	@Column(name = "service_id")
	private String serviceID;

	@Column(name = "supplier_id")
	private String supplierID;

	@Column(name = "supplier_name")
	private String supplierName;

	@Column(name = "amount_of_capital_goods", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountofCapitalGoods;

	@Column(name = "qty_of_capital_goods", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyofCapitalGoods;

	@Column(name = "unit_amount_of_goods", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double unitAmountOfGoods;

	@Column(name = "supplier_specific_ef")
	private String supplierSpecificEF;

	@Column(name = "purchase_reason")
	private String purchaseReason;

	@Column(name = "fuel_type")
	private String fuelType;

	@Column(name = "amount_of_energy_used", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountOfEnergyUsed;

	@Column(name = "scope_1_2_specific_emission_factor")
	private String scope12SpecificEmissionfactor;

	@Column(name = "e1_scope_1_and_scope_2_emissions_by_supplier")
	private String e1Scope1andScope2EmissionsBySupplier;

	@Column(name = "raw_material_type")
	private String rawMaterialType;

	@Column(name = "amount_of_raw_material_capital", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountOfRawMaterialCapital;

	@Column(name = "emission_factor_for_raw_material")
	private String emissionFactorForRawMaterial;

	@Column(name = "e2_material_input_emissions")
	private String e2MaterialInputEmissions;

	@Column(name = "origin_point_of_raw_material")
	private String originPointOfRawMaterial;

	@Column(name = "origin_lat_long")
	private String originLatLong;

	@Column(name = "destination_point_of_raw_material")
	private String destinationPointOfRawMaterial;

	@Column(name = "destination_lat_long")
	private String destinationLatLong;

	@Column(name = "vehicle_id")
	private int vehicleID;

	@Column(name = "distance_covered_from_raw_material_origin_to_supplier", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double distanceCoveredFromRawMaterialOriginToSupplier;

	@Column(name = "emission_factor")
	private String emissionFactor;

	@Column(name = "e3_transport_emissions")
	private String e3TransportEmissions;

	@Column(name = "waste_material")
	private String wasteMaterial;

	@Column(name = "waste_type")
	private String wasteType;

	@Column(name = "amount_of_waste_generated", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amountOfWasteGenerated;

	@Column(name = "emission_factor_specific_to_waste")
	private String emissionFactorSpecificToWaste;

	@Column(name = "e4_waste_output_emissions")
	private String e4WasteOutputEmissions;

	@Column(name = "org_functional")
	private String orgFunctional;

	@Column(name = "upstream_capital_goods_emission")
	private String upstreamCapitalGoodsEmission;

	@Column(name = "total_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalCost;

	@Column(name = "total_weight", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalWeight;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "client_id")
	private String clientId;

	@Column(name = "method_Name")
	private String methodName;

	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;

	@Transient
	private Optional<VehicleMaster> vehicleMaster;

}
