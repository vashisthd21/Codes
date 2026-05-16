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
@Table(name = "scope3_entity14", schema = "public", uniqueConstraints = {
		@UniqueConstraint(columnNames = { "region", "country", "bu_id", "bu_name", "team_id", "team_name", "activity",
				"sub_activity", "franchisor", "franchisee", "franchise_asset",
//		"qty_of_asset", "avg_ef_of_asset", "avg_ef", "fuel_spend", "avg_fuel_price","total_emissions_due_to_fuel","qty_of_refrigerant","franchises_area",
//		"buildings_total_area"
				"emissions_due_to_asset", "floor_space", "emissions_due_to_floor_space",
				"emissions_due_to_avg_data_method", "ef_of_fuel", "energy_use", "ef_of_energy",
				"emissions_due_to_electricity", "refrigerant_type", "ef_of_refrigerant", "emissions_due_to_leakage",
				"fugitive_consumption", "ef_of_fugitive", "emissions_due_to_fugitive_emissions", "emissions",
				"emissions_due_to_franchise_specifc_method", "downstream_franchises_emission" }) })
public class Scope3EntityFourteen {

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

	private String franchisor;

	private String franchisee;

	@Column(name = "franchise_asset")
	private String franchiseAsset;

	@Column(name = "qty_of_asset", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyOfAsset;

	@Column(name = "avg_ef_of_asset", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double avgEfOfAsset;

	@Column(name = "emissions_due_to_asset")
	private String emissionsDueToAsset;

	@Column(name = "floor_space")
	private String floorSpace;

	@Column(name = "avg_ef", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double avgEf;

	@Column(name = "emissions_due_to_floor_space")
	private String emissionsDueToFloorSpace;

	@Column(name = "emissions_due_to_avg_data_method")
	private String emissionsDueToAvgDataMethod;

	@Column(name = "fuel_spend", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelSpend;

	@Column(name = "avg_fuel_price", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double avgFuelPrice;

	@Column(name = "ef_of_fuel")
	private String efOfFuel;

	@Column(name = "total_emissions_due_to_fuel", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalEmissionsDueToFuel;

	@Column(name = "energy_use")
	private String energyUse;

	@Column(name = "ef_of_energy")
	private String efOfEnergy;

	@Column(name = "emissions_due_to_electricity")
	private String emissionsDueToElectricity;

	@Column(name = "refrigerant_type")
	private String refrigerantType;

	@Column(name = "qty_of_refrigerant", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyOfRefriGerant;

	@Column(name = "ef_of_refrigerant")
	private String efOfRefriGerant;

	@Column(name = "emissions_due_to_leakage")
	private String emissionsDueToLeakage;

	@Column(name = "fugitive_consumption")
	private String fugitiveConsumption;

	@Column(name = "ef_of_fugitive")
	private String efOfFugitive;

	@Column(name = "emissions_due_to_fugitive_emissions")
	private String emissionsDueToFugitiveEmissions;

	@Column(name = "franchises_area", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double franchisesArea;

	@Column(name = "buildings_total_area", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double buildingsTotalArea;

	@Column(name = "buildings_total_energy_use", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double buildingsTotalEnergyUse;

	@Column(name = "occupancy_rate", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double occupancyRate;

	private String emissions;

	@Column(name = "emissions_due_to_franchise_specifc_method")
	private String emissionsDueToFranchiseSpecifcMethod;

	@Column(name = "downstream_franchises_emission")
	private String downstreamFranchisesEmission;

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
