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
@Table(name = "scope3_entity5", schema = "public", uniqueConstraints = @UniqueConstraint(columnNames = { "region",
		"country", "bu_id", "bu_name","team_id","team_name", "activity", "sub_activity", "waste_type", "waste_name","waste_treatment_company",
		"treatment_method", "mass_of_waste","mass_of_waste_unit",
//		"percent_of_mass_treatment",
		"scope1_and2_emission_by_waste_treatment_company", }))

 public class Scope3EntityFive{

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

	@Column(name = "waste_type")
	private String wasteType;

	@Column(name = "waste_name")
	private String wasteName;

	@Column(name = "waste_treatment_company")
	private String wasteTreatmentCompany;

	@Column(name = "treatment_method")
	private String treatmentMethod;

	@Column(name = "mass_of_waste")
	private String massOfWaste;

	@Column(name = "mass_of_waste_unit")
	private String massOfWasteUnit;

	@Column(name = "percent_of_mass_treatment", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double percentOfMassTreatment;

	@Column(name = "scope1_and2_emission_by_waste_treatment_company")
	private String scope1and2EmissionByWasteTreatmentCompany;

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
