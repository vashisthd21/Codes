package com.carbonx.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.sql.Date;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "scope3_entity9", schema = "public", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"bu_id","sub_activity","source_zipcode","destination_zipcode","source_address","destination_address","source_country","destination_country","reference_id",
                "data_date","source_city","destination_city","source_name","destination_name"
                ,"carrier", "month_selected", "year_selected"})})

/*@Table(name = "scope3_entity9", schema = "public", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"region", "country", "bu_id", "bu_name", "team_id", "team_name", "activity",
                "sub_activity", "total_emission", "network_id", "reference_id", "lane_id", "goods_quantity_unit",
                "goods_volume_unit", "source_location_id", "source_name", "source_address", "source_city",
                "source_country", "source_region", "source_zipcode", "source_latitude", "source_longitude",
                "source_node2_mode", "source_node2_vehicle_id", "source_node2_fuel_name",
                "source_node2_fuel_type", "source_node2_fuel_quantity_unit", "source_node2_fuel_economy",
                "source_node2_distance_unit", "source_node2_cost_unit", "node2_name"})})*/
public class Scope3EntityNine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "region")
    private String region;

    @Column(name = "region_name")
    private String regionName;

    @Column(name = "country")
    private String country;

    @Column(name = "bu_id")
    private UUID buID;

    @Column(name = "bu_name")
    private String buName;

    @Column(name = "team_id")
    private UUID teamID;

    @Column(name = "team_name")
    private String teamName;

    @Column(name = "activity")
    private String activity;

    @Column(name = "sub_activity")
    private String subActivity;

    @Column(name = "reference_id")
    private String referenceId;

    @Column(name = "transportation_and_distribution_type")
    private String transportationAndDistributionType;

    @Column(name = "consignment_start_date")
    private Date consignmentStartDate;

    @Column(name = "consignment_reach_date")
    private Date consignmentReachDate;

    @Column(name = "transaction_date")
    private Date transactionDate;

    @Column(name = "network_id")
    private String networkId;

    @Column(name = "lane_id")
    @JsonProperty("laneName")
    private String laneId;

    @Column(name = "goods_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double goodsQuantity;

    @Column(name = "goods_quantity_unit")
    private String goodsQuantityUnit;

    @Column(name = "goods_volume", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double goodsVolume;

    @Column(name = "goods_volume_unit")
    private String goodsVolumeUnit;

    @Column(name = "source_location_id")
    private String sourceLocationId;

    @Column(name = "source_name")
    private String sourceName;

    @Column(name = "source_address")
    private String sourceAddress;

    @Column(name = "source_city")
    private String sourceCity;

    @Column(name = "source_country")
    private String sourceCountry;

    @Column(name = "source_region")
    private String sourceRegion;

    @Column(name = "source_zipcode")
    private String sourceZipcode;

    @Column(name = "source_latitude")
    private String sourceLatitude;

    @Column(name = "source_longitude")
    private String sourceLongitude;

    @Column(name = "source_node2_mode")
    private String sourceNode2Mode;

    @Column(name = "Source_Node2_vehicle_category")
    private String sourceNode2VehicleCategory;

    @Column(name = "Source_Node2_vehicle_load")
    private String sourceNode2VehicleLoad;

    @Column(name = "Source_Node2_vehicle_distance_type")
    private String sourceNode2VehicleDistanceType;

    @Column(name = "source_node2_vehicle_id")
    private Long sourceNode2VehicleId;

    @Column(name = "source_node2_fuel_name")
    private String sourceNode2FuelName;

    @Column(name = "source_node2_fuel_type")
    private String sourceNode2FuelType;

    @Column(name = "source_node2_fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double sourceNode2FuelQuantity;

    @Column(name = "source_node2_fuel_quantity_unit")
    private String sourceNode2FuelQuantityUnit;

    @Column(name = "source_node2_fuel_consumption")
    private String sourceNode2FuelConsumption;

    @Column(name = "source_node2_fuel_economy")
    private String sourceNode2FuelEconomy;

    @Column(name = "source_node2_distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double sourceNode2Distance;

    @Column(name = "source_node2_distance_unit")
    private String sourceNode2DistanceUnit;

    @Column(name = "source_node2_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double sourceNode2Cost;

    @Column(name = "source_node2_cost_unit")
    private String sourceNode2CostUnit;

    @Column(name = "node2_location_id")
    private String node2LocationId;

    @Column(name = "node2_name")
    private String node2Name;

    @Column(name = "node2_address")
    private String node2Address;

    @Column(name = "node2_city")
    private String node2City;

    @Column(name = "node2_country")
    private String node2Country;

    @Column(name = "node2_region")
    private String node2Region;

    @Column(name = "node2_zipcode")
    private String node2Zipcode;

    @Column(name = "node2_latitude")
    private String node2Latitude;

    @Column(name = "node2_longitude")
    private String node2Longitude;

    @Column(name = "node2_node3_mode")
    private String node2Node3Mode;

    @Column(name = "node2_node3_vehicle_category")
    private String node2Node3VehicleCategory;

    @Column(name = "node2_node3_vehicle_load")
    private String node2Node3VehicleLoad;

    @Column(name = "node2_node3_vehicle_distance_type")
    private String node2Node3VehicleDistanceType;

    @Column(name = "node2_node3_vehicle_id")
    private Long node2Node3VehicleId;

    @Column(name = "node2_node3_fuel_name")
    private String node2Node3FuelName;

    @Column(name = "node2_node3_fuel_type")
    private String node2Node3FuelType;

    @Column(name = "node2_node3_fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double node2Node3FuelQuantity;

    @Column(name = "node2_node3_fuel_quantity_unit")
    private String node2Node3FuelQuantityUnit;

    @Column(name = "node2_node3_fuel_consumption")
    private String node2Node3FuelConsumption;

    @Column(name = "node2_node3_fuel_economy")
    private String node2Node3FuelEconomy;

    @Column(name = "node2_node3_distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double node2Node3Distance;

    @Column(name = "node2_node3_distance_unit")
    private String node2Node3DistanceUnit;

    @Column(name = "node2_node3_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double node2Node3Cost;

    @Column(name = "node2_node3_cost_unit")
    private String node2Node3CostUnit;

    @Column(name = "node3_location_id")
    private String node3LocationId;

    @Column(name = "node3_name")
    private String node3Name;

    @Column(name = "node3_address")
    private String node3Address;

    @Column(name = "node3_city")
    private String node3City;

    @Column(name = "node3_country")
    private String node3Country;

    @Column(name = "node3_region")
    private String node3Region;

    @Column(name = "node3_zipcode")
    private String node3Zipcode;

    @Column(name = "node3_latitude")
    private String node3Latitude;

    @Column(name = "node3_longitude")
    private String node3Longitude;

    @Column(name = "node3_destination_mode")
    private String node3DestinationMode;

    @Column(name = "node3_destination_vehicle_category")
    private String node3DestinationVehicleCategory;

    @Column(name = "node3_destination_vehicle_load")
    private String node3DestinationVehicleLoad;

    @Column(name = "node3_destination_vehicle_distance_type")
    private String node3DestinationVehicleDistanceType;

    @Column(name = "node3_destination_vehicle_id")
    private Long node3DestinationVehicleId;

    @Column(name = "node3_destination_fuel_name")
    private String node3DestinationFuelName;

    @Column(name = "node3_destination_fuel_type")
    private String node3DestinationFuelType;

    @Column(name = "node3_destination_fuel_quantity", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double node3DestinationFuelQuantity;

    @Column(name = "node3_destination_fuel_quantity_unit")
    private String node3DestinationFuelQuantityUnit;

    @Column(name = "node3_destination_fuel_consumption")
    private String node3DestinationFuelConsumption;

    @Column(name = "node3_destination_fuel_economy")
    private String node3DestinationFuelEconomy;

    @Column(name = "node3_destination_distance", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double node3DestinationDistance;

    @Column(name = "node3_destination_distance_unit")
    private String node3DestinationDistanceUnit;

    @Column(name = "node3_destination_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double node3DestinationCost;

    @Column(name = "node3_destination_cost_unit")
    private String node3DestinationCostUnit;

    @Column(name = "destination_location_id")
    private String destinationLocationId;

    @Column(name = "destination_name")
    private String destinationName;

    @Column(name = "destination_address")
    private String destinationAddress;

    @Column(name = "destination_city")
    private String destinationCity;

    @Column(name = "destination_country")
    private String destinationCountry;

    @Column(name = "destination_region")
    private String destinationRegion;

    @Column(name = "destination_zipcode")
    private String destinationZipcode;

    @Column(name = "destination_lat")
    private String destinationLat;

    @Column(name = "destination_long")
    private String destinationLong;

    @Column(name = "source_activity")
    private String sourceActivity;

    @Column(name = "destination_activity")
    private String destinationActivity;

    @Column(name = "movement_type")
    private String movementType;

    @Column(name = "total_cost", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double totalCost;

    @Column(name = "total_cost_unit")
    private String totalCostUnit;

    @Column(name = "emissions_source_node2")
    private String emissionsSourceNode2;

    @Column(name = "emissions_node2_node3")
    private String emissionsNode2Node3;

    @Column(name = "emissions_node4_destination")
    private String emissionsNode4Destination;

    @Column(name = "total_emission", precision = 15, scale = 2, columnDefinition = "decimal(15,2)")
    private Double totalEmission;

    @Column(name = "data_date")
    private Date dataDate;

    @Column(name = "client_id", updatable = false)
    private String clientId;

    @Column(name = "method_Name")
    private String methodName;

    @Column(name = "create_date", updatable = false)
    private long createDate = System.currentTimeMillis() / 1000;

    @Column(name = "accuracy")
    private String accuracy;

    @Column(name = "carrier")
    private String carrier;

    @Column(name = "source_continent")
    private String sourceContinent;

    @Column(name = "destination_continent")
    private String destinationContinent;

    @Column(name = "destination_country_name")
    private String destinationCountryName;

    @Column(name = "month_selected")
    private int monthSelected;

    @Column(name = "year_selected")
    private int yearSelected;

    @Column(name = "milkrun_id")
    private Integer milkrunId;

    @Column(name = "milkrun_sequence")
    private Integer milkrunSequence;

    @Column(name = "milkrun_distance")
    private Double milkrunDistance;

    @Column(name = "milkrun_weight")
    private Double milkrunWeight;

    @Column(name = "milkrun_status")
    private String milkrunStatus;

    @Column(name = "milkrun_status_msg")
    private String milkrunStatusMsg;

    @Column(name = "aggregation_count")
    private Integer aggregationCount;

    @Transient
    private VehicleMaster node2Node3Vehicle;

    @Transient
    private VehicleMaster sourceNode2Vehicle;

    @Transient
    private VehicleMaster node3DestinationVehicle;

    @Transient
    @JsonIgnore
    private boolean geoCodeNotFound = false;

    @Transient
    @JsonIgnore
    private boolean dGeoCodeNotFound = false;

}