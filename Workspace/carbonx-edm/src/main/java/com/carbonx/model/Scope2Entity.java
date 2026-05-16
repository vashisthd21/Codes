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
@Table(name = "scope2_entity", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = {"scope_category", "region",
		"country", "bu_id", "bu_name", "team_id", "team_name", "activity", "sub_activity", "record_id", "energy_type",
		"energy_provider_name", "energy_provider_location",
//		"is_renewable",
		"energy_consumed_quantity",
		"energy_consumed_quantity_unit",
//		"cost",
		"cost_unit", "data_quality_type" }) })
public class Scope2Entity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(name = "scope_category")
	private String scopeCategory;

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

	@Column(name = "record_id")
	private String recordID;

	@Column(name = "energy_type")
	private String energyType;

	@Column(name = "energy_provider_name")
	private String energyProviderName;

	@Column(name = "energy_provider_location")
	private String energyProviderLocation;

	@Column(name = "energy_consumed_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double energyConsumedQuantity;

	@Column(name = "energy_consumed_quantity_unit")
	private String energyConsumedQuantityUnit;

	@Column(name = "is_renewable")
	private Boolean isRenewable;

	@Column(name = "cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double cost;

	@Column(name = "cost_unit")
	private String costUnit;

	@Column(name = "data_quality_type")
	private String dataQualityType;

	@Column(name = "data_date")
	private Date dataDate;

	@Column(name = "scope2_emissions")
	private String scope2Emissions;

	@Column(name = "client_id")
	private String clientId;

	@Column(name = "method_Name")
	private String methodName;

	@Column(name = "create_date")
	private long createDate = System.currentTimeMillis() / 1000;

	@Transient
	private Optional<VehicleMaster> vehicleMaster;
}
