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
@Table(name = "scope3_entity1", uniqueConstraints = { @UniqueConstraint(columnNames = { "region", "country", "bu_id",
		"bu_name", "team_id", "team_name", "activity", "sub_activity", "purchase_id",
//		"date_Of_purchase",
		"purchase_type", "supplier_id", "supplier_name", 
//		"quantity", 
		"weight_per_unit",
//		"total_weight",
		"supplier_specific_ef", 
//		"total_goods_services_cost", 
		"purchase_reason", "material_name", "material_type",
		"material_use_method", "scope1_and_2_emission_by_supplier", "material_inputs_emission_by_tier1_supplier",
//		"quantity_of_material_inputs_used_by_tier1_supplier", 
		"ef_material_input",
		"eissions_transport_of_material_inputs_to_tier1_supplier",
//		"distance_transport_of_material_inputs_to_tier1_supplier", 
		"ef_vehicle_type",
		"waste_emission_from_tier1_supplier", "mass_of_waste_from_tier1_supplier", "ef_waste_activity" }) })
public class Scope3EntityOne {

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

	@Column(name = "date_Of_purchase")
	private Date dateOfPurchase;

	@Column(name = "purchase_type")
	private String purchaseType;

	@Column(name = "supplier_id")
	private String supplierID;

	@Column(name = "supplier_name")
	private String supplierName;

	@Column(name = "quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double quantity;

	@Column(name = "weight_per_unit")
	private String weightPerUnit;

	@Column(name = "total_weight", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalWeight;

	@Column(name = "supplier_specific_ef")
	private String supplierSpecificEF;

	@Column(name = "total_goods_services_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalGoodsServicesCost;

	@Column(name = "purchase_reason")
	private String purchaseReason;

	@Column(name = "material_name")
	private String materialName;

	@Column(name = "material_type")
	private String materialType;

	@Column(name = "material_use_method")
	private String materialUseMethod;

	@Column(name = "scope1_and_2_emission_by_supplier")
	private String scope1And2EmissionBySupplier;

	@Column(name = "material_inputs_emission_by_tier1_supplier")
	private String materialInputsEmissionByTier1Supplier;

	@Column(name = "quantity_of_material_inputs_used_by_tier1_supplier", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double quantityOfMaterialInputsUsedByTier1Supplier;

	@Column(name = "ef_material_input")
	private String efMaterialInput;

	@Column(name = "eissions_transport_of_material_inputs_to_tier1_supplier")
	private String eissionsTransportOfMaterialInputsToTier1Supplier;

	@Column(name = "distance_transport_of_material_inputs_to_tier1_supplier", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double distanceTransportOfMaterialInputsToTier1Supplier;

	@Column(name = "ef_vehicle_type")
	private String ef_VehicleType;

	@Column(name = "waste_emission_from_tier1_supplier")
	private String wasteEmissionFromTier1Supplier;

	@Column(name = "mass_of_waste_from_tier1_supplier")
	private String massOfWasteFromTier1Supplier;

	@Column(name = "ef_waste_activity")
	private String efWasteActivity;

	@Column(name = "other_emissions_in_provision_of_good_or_service")
	private String otherEmissionsInProvisionOfGoodOrService;
	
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
