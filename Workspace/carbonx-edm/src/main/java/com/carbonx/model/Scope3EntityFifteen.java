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
@Table(name = "scope3_entity15", schema = "public", uniqueConstraints = { @UniqueConstraint(columnNames = { "region",
		"country", "bu_id","bu_name" ,"team_id","team_name", "activity", "sub_activity", "investor", "investee", "investment_type",
		"investee_companys_sector_of_operation",
//		"total_revenue_of_investee","total_project_cost", "project_construction_cost_or_project_revenue","share_of_total_project_cost", "total_emissions",
		"share_of_equity", "type_of_project","project_phase",  "relevant_eeio_sector","scope_1_emissions", "scope_2_emissions_of", 
		"downstream_investments_emission" }) })

public class Scope3EntityFifteen {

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

	private String investor;

	private String investee;

	@Column(name = "investment_type")
	private String investmentType;

	@Column(name = "investee_companys_sector_of_operation")
	private String investeeCompanysSectorOfOperation;

	@Column(name = "total_revenue_of_investee", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalRevenueOfInvestee;

	@Column(name = "share_of_equity")
	private String shareOfEquity;

	@Column(name = "type_of_project")
	private String typeOfProject;

	@Column(name = "project_phase")
	private String projectPhase;

	@Column(name = "total_project_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalProjectCost;

	@Column(name = "project_construction_cost_or_project_revenue", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double projectConstructionCostOrProjectRevenue;

	@Column(name = "relevant_eeio_sector")
	private String relevantEEIOSector;

	@Column(name = "share_of_total_project_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double shareOfTotalProjectCost;

	@Column(name = "scope_1_emissions")
	private String scope1Emissions;

	@Column(name = "scope_2_emissions_of")
	private String scope2EmissionsOf;

	@Column(name = "total_emissions", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
	private Double totalEmissions;

	@Column(name = "downstream_investments_emission")
	private String downstreamInvestmentsEmission;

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
