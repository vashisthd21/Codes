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
@Table(name = "scope3_entity13", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id","bu_name", "team_id","team_name", "activity", "sub_activity", "lessor", "lessee", 
//		"total_area_of_lessor","area_of_lessor_used_by_lessi",
		"asset", "asset_type", 
//		"qty", "fuel_spend", "avg_fuel", "qty_of_fuel","avg_power", "total_power","qty_of_refrigerant", "total_building",
		"ef_of_fuel", "emissions_at_fuel_level", "power_spendings",  "ef_of_electricity",
		"emissions_at_electricity_level", "refrigerant", "ef_of_refrigerant", "fugitive",
		"ef_for_fugitive", "emissions_at_fugitive_emissions", "reporting_companys",  "occupancy","ef_of_energy" ,"emissions_due_to_leased_space",
		"emissions_asset_specific_level", "average_emission_factor"}) })

public class Scope3EntityThirteen {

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

	private String lessor;

	private String lessee;

	@Column(name = "total_area_of_lessor", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalAreaOfLessor;

	@Column(name = "area_of_lessor_used_by_lessi", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double areaOfLessorUsedByLessi;

	private String asset;

	@Column(name = "asset_type")
	private String assetType;

	@Column(name = "qty", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qty;

	@Column(name = "fuel_spend", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double fuelSpend;

	@Column(name = "avg_fuel", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double avgFuel;

	@Column(name = "qty_of_fuel", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyOfFuel;

	@Column(name = "ef_of_fuel")
	private String eFOfFuel;

	@Column(name = "emissions_at_fuel_level")
	private String emissionsAtFuelLevel;

	@Column(name = "power_spendings")
	private String powerSpendings;

	@Column(name = "avg_power", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double avgPower;

	@Column(name = "total_power", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalPower;

	@Column(name = "ef_of_electricity")
	private String eFOfElectricity;

	@Column(name = "emissions_at_electricity_level")
	private String emissionsAtElectricityLevel;

	private String refrigerant;

	@Column(name = "qty_of_refrigerant", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double qtyOfRefrigerant;

	@Column(name = "ef_of_refrigerant")
	private String eFOfRefrigerant;

	private String fugitive;

	@Column(name = "ef_for_fugitive")
	private String eFForFugitive;

	@Column(name = "emissions_at_fugitive_emissions")
	private String emissionsAtFugitiveEmissions;

	@Column(name = "reporting_companys")
	private String reportingCompanys;

	@Column(name = "total_building", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalBuilding;

	private String occupancy;

	@Column(name = "buildings_total", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double buildingsTotal;

	@Column(name = "ef_of_energy")
	private String eFOfEnergy;

	@Column(name = "emissions_due_to_leased_space")
	private String emissionsDueToLeasedSpace;

	@Column(name = "emissions_asset_specific_level")
	private String emissionsAssetSpecificLevel;

	@Column(name = "average_emission_factor")
	private String averageEmissionFactor;

	@Column(name = "emissions_asset_type_based")
	private String emissionsAssetTypeBased;

	@Column(name = "floor_space_of_building_type")
	private String floorSpaceOfBuildingType;

	@Column(name = "emission_factor")
	private String emissionFactor;

	@Column(name = "emissions_asset_type_building_space_based")
	private String emissionsAssetTypeBuildingSpaceBased;

	@Column(name = "downstream_leased_assets_emission")
	private String downstreamLeasedAssetsEmission;

	@Column(name = "location_id")
	private String locationID;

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
