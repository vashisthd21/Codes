package com.carbonx.utils;

import com.carbonx.exception.CarbonXException;
import com.carbonx.model.Scope3EntityNine;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.carbonx.constants.DMLConstants.SHEET_HEADERS;
import static com.carbonx.constants.DMLConstants.SHEET_NAME;

public class DMLUtils {
    private static Logger log = LoggerFactory.getLogger(DMLUtils.class);

    private static String checkNull(Object field) {
        return field == null ? "" : field.toString();
    }

    public static Row createRowForAirOcean(Sheet sheet, int rowIndex, Scope3EntityNine data) {
        int temp;
        Row row = sheet.createRow(rowIndex);
        temp = 0;
        // Scope
        row.createCell(temp++).setCellValue("3");
        // Entity
        row.createCell(temp++).setCellValue("9");
        // Region
        row.createCell(temp++).setCellValue(checkNull(data.getRegion()));
        // Region Name
        row.createCell(temp++).setCellValue(checkNull(data.getRegionName()));
        // Country
        row.createCell(temp++).setCellValue(checkNull(data.getCountry()));
        // BU ID
        row.createCell(temp++).setCellValue(checkNull(data.getBuID()));
        // BU Name
        row.createCell(temp++).setCellValue(checkNull(data.getBuName()));
        // Team ID
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Team Name
        row.createCell(temp++).setCellValue(checkNull(data.getTeamName()));
        // Activity
        row.createCell(temp++).setCellValue(checkNull(data.getActivity()));
        // Sub Activity
        row.createCell(temp++).setCellValue(checkNull(data.getSubActivity()));
        // Reference ID
        row.createCell(temp++).setCellValue(checkNull(data.getReferenceId()));
        // Transportation and Distribution Type
        row.createCell(temp++).setCellValue("Transportation");
        // Consignment start date
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Consignment Reach Date
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Transaction date/month
        row.createCell(temp++).setCellValue(String.valueOf(data.getTransactionDate()));
        // Network/Leg ID
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Lane Name/ID
        row.createCell(temp++).setCellValue(data.getSourceCity() + "-" + data.getDestinationCity());
        // Goods quantity (mass)
        row.createCell(temp++).setCellValue(checkNull(data.getGoodsQuantity()));
        // Goods quantity (mass) unit
        row.createCell(temp++).setCellValue("kg");
        // Goods Volume
        row.createCell(temp++).setCellValue(checkNull(data.getGoodsVolume()));
        // Goods Volume unit
        row.createCell(temp++).setCellValue("Litre");
        // Source Location ID(L1)
        row.createCell(temp++).setCellValue(checkNull(data.getSourceLocationId()));
        // Source Name
        row.createCell(temp++).setCellValue(checkNull(data.getSourceName()));
        // Source Address
        row.createCell(temp++).setCellValue(checkNull(data.getSourceAddress()));
        // Source City
        row.createCell(temp++).setCellValue(checkNull(data.getSourceCity()));
        // Source Country
        row.createCell(temp++).setCellValue(checkNull(data.getSourceCountry()));
        // Source Region
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source Zipcode
        row.createCell(temp++).setCellValue(checkNull(data.getSourceZipcode()));
        // Source Latitude
        row.createCell(temp++).setCellValue(checkNull(data.getSourceLatitude()));
        // Source Longitude
        row.createCell(temp++).setCellValue(checkNull(data.getSourceLongitude()));
        // Source_Node-2 Mode
        row.createCell(temp++).setCellValue(checkNull(data.getSubActivity()));
        // Source_Node-2 Vehicle Category
        row.createCell(temp++).setCellValue(checkNull(data.getSourceNode2VehicleCategory()));
        // Source_Node-2 Vehicle Load
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2 Vehicle Distance Type
        row.createCell(temp++).setCellValue(checkNull(data.getSourceNode2VehicleDistanceType()));
        // Source_Node-2_Vehicle ID
        row.createCell(temp++).setCellValue(checkNull(data.getSourceNode2VehicleId()));
        // Source_Node-2_Fuel Name
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2_Fuel Type
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // rce_Node-2_Fuel quantity
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2_Fuel quantity unit
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2_Fuel Consumption
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2_Fuel Economy mpl,kmpl
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2_Distance
        row.createCell(temp++).setCellValue(checkNull(data.getSourceNode2Distance()));
        // Source_Node-2_Distance Unit
        row.createCell(temp++).setCellValue(checkNull(data.getSourceNode2DistanceUnit()));
        // Source_Node-2_Cost
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Source_Node-2_Cost unit
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 Location ID
        row.createCell(temp++).setCellValue(checkNull(data.getSourceLocationId()));
        // Node-2 Name
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Name()));
        // Node-2 Address
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 City
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 Country
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 Region
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 Zipcode
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 Latitude
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2 Longitude
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Mode
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3Mode()));
        // Node-2_Node-3 Vehicle Category
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3VehicleCategory()));
        // Node-2_Node-3 Vehicle Load
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3 Vehicle Distance Type
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3VehicleDistanceType()));
        // Node-2_Node-3_Vehicle ID
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3VehicleId()));
        // Node-2_Node-3_Fuel Name
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Fuel Type
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Fuel quantity
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Fuel quantity unit
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Fuel Consumption
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Fuel Economy mpl,kmpl
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Distance
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3Distance()));
        // Node-2_Node-3_Distance Unit
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3DistanceUnit()));
        // Node-2_Node-3_Cost
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-2_Node-3_Cost unit
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Location ID
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Name
        row.createCell(temp++).setCellValue(checkNull(data.getNode3Name()));
        // Node-3 Address
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 City
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Country
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Region
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Zipcode
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Latitude
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3 Longitude
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination Mode
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination Vehicle Category
        row.createCell(temp++).setCellValue(checkNull(data.getNode3DestinationVehicleCategory()));
        // Node-3_Destination Vehicle Load
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination Vehicle Distance Type
        row.createCell(temp++).setCellValue(checkNull(data.getNode3DestinationVehicleDistanceType()));
        // Node-3_Destination_Vehicle ID
        row.createCell(temp++).setCellValue(checkNull(data.getNode3DestinationVehicleId()));
        // Node-3_Destination_Fuel Name
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Fuel Type
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Fuel quantity
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Fuel quantity unit
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Fuel Consumption
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Fuel Economy mpl,kmpl
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Distance
        row.createCell(temp++).setCellValue(checkNull(data.getNode3DestinationDistance()));
        // Node-3_Destination_Distance Unit
        row.createCell(temp++).setCellValue(checkNull(data.getNode3DestinationDistanceUnit()));
        // Node-3_Destination_Cost
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Node-3_Destination_Cost unit
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Destination Location ID
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Destination Name
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationName()));
        // Destination Address
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationAddress()));
        // Destination City
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationCity()));
        // Destination Country
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationCountry()));
        // Destination Region
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Destination Zipcode
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationZipcode()));
        // Destination Lat
        row.createCell(temp++).setCellValue(data.getDestinationLat());
        // Destination Long
        row.createCell(temp++).setCellValue(data.getDestinationLong());
        // Source Activity
        row.createCell(temp++).setCellValue(checkNull(data.getSourceActivity()));
        // Destination Activity
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationActivity()));
        // Movement Type
        row.createCell(temp++).setCellValue(checkNull(data.getMovementType()));
        // Total Cost
        row.createCell(temp++).setCellValue(checkNull(data.getTotalCost()));
        // Total Cost Unit
        row.createCell(temp++).setCellValue("USD");
        // Emissions-Source_Node-2
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Emissions-Node-2_Node-3
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Emissions-Node-4_Destination
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // Total Emission
        row.createCell(temp++).setCellValue(StringUtils.EMPTY);
        // DataDate
        // row.createCell(temp++).setCellValue(String.valueOf(date));
        row.createCell(temp++).setCellValue(String.valueOf(data.getDataDate()));
        //Accuracy
        row.createCell(temp++).setCellValue(checkNull(data.getAccuracy()));
        //Carrier
        row.createCell(temp++).setCellValue(checkNull(data.getCarrier()));
        //Source Continent
        row.createCell(temp++).setCellValue(checkNull(data.getSourceContinent()));
        //Destination Continent
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationContinent()));
        //Destination Country Name
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationCountryName()));
        //Month Selected
        row.createCell(temp++).setCellValue(checkNull(data.getMonthSelected()));
        //Year Selected
        row.createCell(temp++).setCellValue(checkNull(data.getYearSelected()));

        return row;
    }

    public static Row createRowForRoad(Sheet sheet, int rowIndex, Scope3EntityNine data) {
        int temp;
        Row row = sheet.createRow(rowIndex);
        temp = 0;
        row.createCell(temp++).setCellValue("3");
        row.createCell(temp++).setCellValue("9");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getRegion())));
        // Region Name
        row.createCell(temp++).setCellValue(checkNull(data.getRegionName()));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getCountry())));
        row.createCell(temp++)
                .setCellValue(String.valueOf(checkNull(checkNull(String.valueOf(data.getBuID())))));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getBuName())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(checkNull(data.getTeamName()));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getActivity())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSubActivity())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getReferenceId())));
        row.createCell(temp++).setCellValue("Transportation");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getConsignmentStartDate())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getConsignmentReachDate())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getTransactionDate())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(data.getSourceCity() + "-" + data.getDestinationCity());
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getGoodsQuantity())));
        row.createCell(temp++).setCellValue("kg");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceLocationId())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceName())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceAddress())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceCity())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceCountry())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceZipcode())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceLatitude())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceLongitude())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSubActivity())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceLocationId())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSubActivity())));
        row.createCell(temp++).setCellValue(checkNull(data.getNode2Node3VehicleCategory()));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getNode2Node3VehicleDistanceType())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getNode2Node3VehicleId())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getNode2Node3Distance())));
        row.createCell(temp++)
                .setCellValue(String.valueOf(checkNull(data.getNode2Node3DistanceUnit())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationName())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationAddress())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationCity())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationCountry())));
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationZipcode())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationLat())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationLong())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getSourceActivity())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getDestinationActivity())));
        row.createCell(temp++).setCellValue(String.valueOf(checkNull(data.getMovementType())));
        row.createCell(temp++)
                .setCellValue(String.valueOf(String.valueOf(checkNull(data.getTotalCost()))));
        row.createCell(temp++).setCellValue("USD");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        row.createCell(temp++).setCellValue("");
        // row.createCell(temp++).setCellValue(String.valueOf(date));
        row.createCell(temp++).setCellValue(String.valueOf(data.getDataDate()));
        //Accuracy
        row.createCell(temp++).setCellValue(checkNull(data.getAccuracy()));
        //Carrier
        row.createCell(temp++).setCellValue(checkNull(data.getCarrier()));
        //Source Continent
        row.createCell(temp++).setCellValue(checkNull(data.getSourceContinent()));
        //Destination Continent
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationContinent()));
        //Destination Country Name
        row.createCell(temp++).setCellValue(checkNull(data.getDestinationCountryName()));
        //Month Selected
        row.createCell(temp++).setCellValue(checkNull(data.getMonthSelected()));
        //Year Selected
        row.createCell(temp++).setCellValue(checkNull(data.getYearSelected()));

        return row;
    }

    public static Row createHeaderRow(Sheet sheet, int rowIndex) {
        int count = 0;
        Row headerRow = sheet.createRow(rowIndex);

        headerRow.createCell(count++).setCellValue("Scope");
        headerRow.createCell(count++).setCellValue("Entity");
        headerRow.createCell(count++).setCellValue("Region");
        headerRow.createCell(count++).setCellValue("Region Name");
        headerRow.createCell(count++).setCellValue("Country");
        headerRow.createCell(count++).setCellValue("Bu ID");
        headerRow.createCell(count++).setCellValue("Bu Name");
        headerRow.createCell(count++).setCellValue("Team ID");
        headerRow.createCell(count++).setCellValue("Team Name");
        headerRow.createCell(count++).setCellValue("Activity");
        headerRow.createCell(count++).setCellValue("Sub-Activity");
        headerRow.createCell(count++).setCellValue("Reference ID");
        headerRow.createCell(count++).setCellValue("Transportation and Distribution Type");
        headerRow.createCell(count++).setCellValue("Consignment start date");
        headerRow.createCell(count++).setCellValue("Consignment reach date");
        headerRow.createCell(count++).setCellValue("Transaction date/month");
        headerRow.createCell(count++).setCellValue("Network/Leg ID");
        headerRow.createCell(count++).setCellValue("Lane Name/ID");
        headerRow.createCell(count++).setCellValue("Goods quantity (mass)");
        headerRow.createCell(count++).setCellValue("Goods quantity (mass) unit");
        headerRow.createCell(count++).setCellValue("Goods Volume");
        headerRow.createCell(count++).setCellValue("Goods Volume unit");
        headerRow.createCell(count++).setCellValue("Source Location ID(L1)");
        headerRow.createCell(count++).setCellValue("Source Name");
        headerRow.createCell(count++).setCellValue("Source Address");
        headerRow.createCell(count++).setCellValue("Source City");
        headerRow.createCell(count++).setCellValue("Source Country");
        headerRow.createCell(count++).setCellValue("Source Region");
        headerRow.createCell(count++).setCellValue("Source Zipcode");
        headerRow.createCell(count++).setCellValue("Source Latitude");
        headerRow.createCell(count++).setCellValue("Source Longitude");
        headerRow.createCell(count++).setCellValue("Source_Node-2 Mode");
        headerRow.createCell(count++).setCellValue("Source_Node-2 Vehicle Category");
        headerRow.createCell(count++).setCellValue("Source_Node-2 Vehicle Load");
        headerRow.createCell(count++).setCellValue("Source_Node-2 Vehicle Distance Type");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Vehicle ID");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Fuel Name");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Fuel Type");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Fuel quantity");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Fuel quantity unit");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Fuel Consumption");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Fuel Economy mpl,kmpl");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Distance");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Distance Unit");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Cost");
        headerRow.createCell(count++).setCellValue("Source_Node-2_Cost unit");
        headerRow.createCell(count++).setCellValue("Node-2 Location ID");
        headerRow.createCell(count++).setCellValue("Node-2 Name");
        headerRow.createCell(count++).setCellValue("Node-2 Address");
        headerRow.createCell(count++).setCellValue("Node-2 City");
        headerRow.createCell(count++).setCellValue("Node-2 Country");
        headerRow.createCell(count++).setCellValue("Node-2 Region");
        headerRow.createCell(count++).setCellValue("Node-2 Zipcode");
        headerRow.createCell(count++).setCellValue("Node-2 Latitude");
        headerRow.createCell(count++).setCellValue("Node-2 Longitude");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Mode");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3 Vehicle Category");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3 Vehicle Load");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3 Vehicle Distance Type");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Vehicle ID");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Fuel Name");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Fuel Type");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Fuel quantity");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Fuel quantity unit");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Fuel Consumption");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Fuel Economy mpl,kmpl");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Distance");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Distance Unit");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Cost");
        headerRow.createCell(count++).setCellValue("Node-2_Node-3_Cost unit");
        headerRow.createCell(count++).setCellValue("Node-3 Location ID");
        headerRow.createCell(count++).setCellValue("Node-3 Name");
        headerRow.createCell(count++).setCellValue("Node-3 Address");
        headerRow.createCell(count++).setCellValue("Node-3 City");
        headerRow.createCell(count++).setCellValue("Node-3 Country");
        headerRow.createCell(count++).setCellValue("Node-3 Region");
        headerRow.createCell(count++).setCellValue("Node-3 Zipcode");
        headerRow.createCell(count++).setCellValue("Node-3 Latitude");
        headerRow.createCell(count++).setCellValue("Node-3 Longitude");
        headerRow.createCell(count++).setCellValue("Node-3_Destination Mode");
        headerRow.createCell(count++).setCellValue("Node-3_Destination Vehicle Category");
        headerRow.createCell(count++).setCellValue("Node-3_Destination Vehicle Load");
        headerRow.createCell(count++).setCellValue("Node-3_Destination Vehicle Distance Type");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Vehicle ID");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Fuel Name");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Fuel Type");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Fuel quantity");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Fuel quantity unit");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Fuel Consumption");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Fuel Economy mpl,kmpl");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Distance");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Distance Unit");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Cost");
        headerRow.createCell(count++).setCellValue("Node-3_Destination_Cost unit");
        headerRow.createCell(count++).setCellValue("Destination Location ID");
        headerRow.createCell(count++).setCellValue("Destination Name");
        headerRow.createCell(count++).setCellValue("Destination Address");
        headerRow.createCell(count++).setCellValue("Destination City");
        headerRow.createCell(count++).setCellValue("Destination Country");
        headerRow.createCell(count++).setCellValue("Destination Region");
        headerRow.createCell(count++).setCellValue("Destination Zipcode");
        headerRow.createCell(count++).setCellValue("Destination Lat");
        headerRow.createCell(count++).setCellValue("Destination Long");
        headerRow.createCell(count++).setCellValue("Source Activity");
        headerRow.createCell(count++).setCellValue("Destination Activity");
        headerRow.createCell(count++).setCellValue("Movement Type");
        headerRow.createCell(count++).setCellValue("Total Cost");
        headerRow.createCell(count++).setCellValue("Total Cost Unit");
        headerRow.createCell(count++).setCellValue("Emissions-Source_Node-2");
        headerRow.createCell(count++).setCellValue("Emissions-Node-2_Node-3");
        headerRow.createCell(count++).setCellValue("Emissions-Node-4_Destination");
        headerRow.createCell(count++).setCellValue("Total Emission");
        headerRow.createCell(count++).setCellValue("DataDate");
        headerRow.createCell(count++).setCellValue("Accuracy");
        headerRow.createCell(count++).setCellValue("Carrier");
        headerRow.createCell(count++).setCellValue("Source Continent");
        headerRow.createCell(count++).setCellValue("Destination Continent");
        headerRow.createCell(count++).setCellValue("Destination Country Name");
        headerRow.createCell(count++).setCellValue("Month Selected");
        headerRow.createCell(count++).setCellValue("Year Selected");

        return headerRow;
    }

    public static Map<String, Object> getRawSheetInfo(MultipartFile file) {
        Map<String, Object> sheetInfo = new HashMap<>();
        try {
            List<String> sheetHeaders = new ArrayList<>();
            XSSFWorkbook rawDataWorkbook = new XSSFWorkbook(file.getInputStream());
            XSSFSheet sheet = rawDataWorkbook.getSheetAt(0);
            String sheetName = sheet.getSheetName();
            Row header = sheet.getRow(0);
            boolean hasNextHeader = true;
            int index = 0;
            String headerName = null;
            int blankRow = 0;
            while (hasNextHeader) {
                if (blankRow >= 5) {
                    break; // considering no further headers available
                }
                headerName = header.getCell(index++, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim();
                if (StringUtils.isBlank(headerName)) {
                    blankRow++;
                    continue;
                }
                sheetHeaders.add(headerName);
            }
            sheetInfo.put(SHEET_NAME, sheetName);
            sheetInfo.put(SHEET_HEADERS, sheetHeaders);
        } catch (Exception exception) {
            log.error("Error while fetching headers from raw sheet", exception);
            throw new CarbonXException("Error while fetching headers from raw sheet");
        }
        return sheetInfo;
    }

}
