package com.carbonx.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@Entity
@Table(name = "vehicle_master", schema = "public")
public class VehicleMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "id")
	private Long id;

	@Column(name = "transporter_name")
    private String transporterName;
 
    @Column(name = "transporter_id")
    private String transporterId;

    @Column(name = "mode_of_transport")
    private String modeOfTransport;
    
    @Column(name = "vehicle_number")
    private String vehicleNumber;
 
    @Column(name = "fleet_ownership")
    private String fleetOwnership;
 
    @Column(name = "fuel_type")
    private String fuelType;
 
    @Column(name = "fuel_name")
    private String fuelName;
 
    @Column(name = "fuel_economy")
    private String fuelEconomy;
 
    @Column(name = "defra_vehicle_type")
    private String defraVehicleType;
 
    @Column(name = "defra_vehicle_category")
    private String defraVehicleCategory;
 
    @Column(name = "defra_vehicle_sub_category")
    private String defraVehicleSubCategory;
 
    @Column(name = "defra_vehicle_fuel")
    private String defraVehicleFuel;
 
    @Column(name = "defra_vehicle_load")
    private String defraVehicleLoad;
    
    @Column(name = "epa_vehicle_type")
    private String epaVehicleType;
 
    @Column(name = "epa_vehicle_fuel")
    private String epaVehicleFuel;
 
    @Column(name = "vehicle_year")
    private String vehicleYear;
 
    @Column(name = "battery_powered")
    private String batteryPowered;
 
    @Column(name = "route_name")
    private String routeName;
 
    @Column(name = "route_id")
    private String routeId;
 
    @Column(name = "cases")
    private String cases;
 
    @Column(name = "cartoons")
    private String cartoons;
 
    @Column(name = "pallets")
    private String pallets;
 
    @Column(name = "boxes")
    private String boxes;
 
    @Column(name = "misc")
    private String misc;
 
    @Column(name = "volumetric_details")
    private String volumetricDetails;
 
    @Column(name = "tonnage_capacity")
    private String tonnageCapacity;
 
    @JsonProperty("networkId")
    @Column(name = "network_id")
    private String networkId;
 
    @Column(name = "bu_id")
    private String buId;
 
    @Column(name = "team_id")
    private String teamId;
 
    @Column(name = "cost_of_utilisation")
    private String costOfUtilisation;
 
    @Column(name = "make_and_model")
    private String makeAndModel;
 
    @Column(name = "engine_capacity")
    private String engineCapacity;
 
    @Column(name = "max_distance_per_day")
    private String maxDistancePerDay;
 
    @Column(name = "max_trips_per_day")
    private String maxTripsPerDay;
    

 

}

