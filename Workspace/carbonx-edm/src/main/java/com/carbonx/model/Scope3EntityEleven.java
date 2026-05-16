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
@Table(name = "scope3_entity11", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id","bu_name", "team_id","team_name", "activity", "sub_activity", "type_of_goods", "type_of_emission", "product_id","product_name", 
//		"qty_sold", "total_no_of_uses","fuel_used", "electricity_used", "qty_of_fuel",
		"emission_factor","emissions_per_usage_of_intermediate_product",  "ef_of_fuel", "emissions",
		"ef_of_electricity", "refrigerant", "leakage", "ef_for_leak_age", "feed_stock_type",
		"emissions_due_to_fuel", "emissions_due_to_electricity", "refrigerant_type", "leakage_per", "gwp",
		"emissions_due_to_leakgae", "emissions_based_on_product_type", "ghg_per_product" , "gwp_of_the_ghg","emission_ghg_based","downstream_use_of_sold_products_emission"}) })

public class Scope3EntityEleven {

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

	@Column(name = "type_of_goods")
	private String typeOfGoods;

	@Column(name = "type_of_emission")
	private String typeOfEmission;

	@Column(name = "product_id")
	private String productID;

	@Column(name = "product_name")
	private String productName;

	@Column(name = "qty_sold", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtySold;

	@Column(name = "total_no_of_uses", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalNoOfUses;

	@Column(name = "emission_factor")
	private String emissionFactor;

	@Column(name = "emissions_per_usage_of_intermediate_product")
	private String emissionsPerUsageOfIntermediateProduct;

	@Column(name = "fuel_used", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelUsed;

	@Column(name = "ef_of_fuel")
	private String efOfFuel;

	private String emissions;

	@Column(name = "electricity_used", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double electricityUsed;

	@Column(name = "ef_of_electricity")
	private String efOfElectricity;

	private String refrigerant;

	private String leakage;

	@Column(name = "ef_for_leak_age")
	private String efForLeakAge;

	@Column(name = "feed_stock_type")
	private String feedstockType;

	@Column(name = "qty_of_fuel", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyOfFuel;

	@Column(name = "emissions_due_to_fuel")
	private String emissionsDueToFuel;

	@Column(name = "emissions_due_to_electricity")
	private String emissionsDueToElectricity;

	@Column(name = "refrigerant_type")
	private String refrigerantType;

	@Column(name = "leakage_per")
	private String leakagePer;

	private String gwp;

	@Column(name = "emissions_due_to_leakgae")
	private String emissionsDueToLeakgae;

	@Column(name = "emissions_based_on_product_type")
	private String emissionsBasedOnProductType;

	@Column(name = "ghg_per_product")
	private String ghgPerProduct;

	@Column(name = "total_percent_ghg_release", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalPercentGHGRelease;

	@Column(name = "gwp_of_the_ghg")
	private String gwpOfTheGHG;

	@Column(name = "emission_ghg_based")
	private String emissionGHGBased;

	@Column(name = "downstream_use_of_sold_products_emission")
	private String downstreamUseOfSoldProductsEmission;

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
