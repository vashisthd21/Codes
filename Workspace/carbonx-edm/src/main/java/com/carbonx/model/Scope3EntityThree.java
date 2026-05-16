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
@Table(name = "scope3_entity3", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id", "team_id", "activity", "sub_activity", "name", "description", "purchase_id",
//		"date_of_purchase",
		"location_id", "emission_scope", "scope_category", "org_functional", "energy_type",
		"purchase_reason", "goods_id", 
//		"total_qty_of_fuel",
		"unit_amount_of_fuel", "supplier_id", "supplier_name",
		"supplier_specific_ef", "month_of_transaction", 
//		"t_and_d_loss_percent", "amount",
		"emissions_from_fuel_and_energy_related_activities", "upstream_emissions_of_purchased_fuels",
		"upstream_emissions_of_purchased_electricity", "emissions_From_transmission_and_distribution_losses",
		"emissions_for_generation_of_purchased_elec_sold_to_end_users" }) })
public class Scope3EntityThree {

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

	@Column(name = "emission_activity_type")
	private String emissionActivityType;

	@Column(name = "purchase_id")
	private String purchaseID;

	@Column(name = "date_of_purchase")
	private Date dateOfPurchase;

	@Column(name = "location_id")
	private String locationID;

	@Column(name = "emission_scope")
	private String emissionScope;

	@Column(name = "scope_category")
	private String scopeCategory;

	@Column(name = "org_functional")
	private String orgFunctional;

	@Column(name = "energy_type")
	private String energyType;

	@Column(name = "purchase_reason")
	private String purchaseReason;

	@Column(name = "goods_id")
	private String goodsID;

	@Column(name = "total_qty_of_fuel", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalQtyOfFuel;

	@Column(name = "unit_amount_of_fuel")
	private String unitAmountOfFuel;

	@Column(name = "supplier_id")
	private String supplierID;

	@Column(name = "supplier_name")
	private String supplierName;

	@Column(name = "supplier_specific_ef")
	private String supplierSpecificEF;

	@Column(name = "month_of_transaction")
	private String monthOfTransaction;

	@Column(name = "t_and_d_loss_percent", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double tAndDLossPercent;

	@Column(name = "amount", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double amount;

	@Column(name = "emissions_from_fuel_and_energy_related_activities")
	private String emissionsFromFuelAndEnergyRelatedActivities;

	@Column(name = "upstream_emissions_of_purchased_fuels")
	private String upstreamEmissionsOfPurchasedFuels;

	@Column(name = "upstream_emissions_of_purchased_electricity")
	private String upstreamEmissionsOfPurchasedElectricity;

	@Column(name = "emissions_From_transmission_and_distribution_losses")
	private String emissionsFromTransmissionAndDistributionLosses;

	@Column(name = "emissions_for_generation_of_purchased_elec_sold_to_end_users")
	private String emissionsRelatedToTheGenerationOfPurchasedElectricityThatIsSoldToEndUsers;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "total_emission")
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
