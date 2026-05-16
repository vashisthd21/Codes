package com.carbonx.service.impl;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.carbonx.constants.AppConstants;
import com.carbonx.constants.Constants;
import com.carbonx.exception.CarbonXException;
import com.carbonx.model.*;
import com.carbonx.repository.*;
import com.carbonx.service.CarbonXService;
import com.carbonx.service.CarbonXStructureSheetService;
import com.carbonx.utils.CarbonXUtils;
import com.carbonx.utils.DMLUtils;
import com.carbonx.utils.ExternalApiUtils;
import com.carbonx.utils.UploadFileUtil;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import javax.net.ssl.SSLContext;
import javax.servlet.http.HttpServletRequest;
import java.io.*;
import java.security.cert.X509Certificate;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

import static com.carbonx.constants.DMLConstants.SHEET_HEADERS;
import static com.carbonx.constants.DMLConstants.months;
import static java.lang.Math.abs;

@Service
@Slf4j
public class CarbonXStructureSheetServiceImpl implements CarbonXStructureSheetService {

    public static final String TYPE =
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    public static final String defaultString = "DefaultEndpointsProtocol=https;AccountName=";
    public static final String suffix = "EndpointSuffix=core.windows.net";

    @Value("${authentication.allowed}")
    private Boolean authenticationAllowed;

    @Value("${api.base.url}")
    private String baseUrl;

    @Value("${carbonx.user.email}")
    private String carbonxUser;

    @Value("${carbonx.user.password}")
    private String userPassword;

    @Value("${azure.storage.account.name}")
    private String accountName;

    @Value("${azure.storage.account.key}")
    private String accountKey;

    @Value("${carbonx.api.base.url}")
    private String baseUrl2;

    @Value("${loghub.apikey}")
    private String loghubApiKey;

    @Autowired
    private DumpLoghubData loghubData;

    @Autowired
    private VehicleMasterRepository vehicleMasterRepository;

    @Autowired
    private CurrencyMasterRepository currencyMasterRepository;

    @Autowired
    private CountryMasterRepository countryMasterRepository;

    @Autowired
    private StructureSheetStatusRepository structureSheetStatusRepository;

    @Autowired
    private StructureRulesRepository structureRulesRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private RulesMasterRepository rulesMasterRepository;

    @Autowired
    private RawDataRulesStatusRepository rawDataRulesStatusRepository;

    @Autowired
    private ExternalApiUtils externalApiUtils;

    @Autowired
    private UploadFileUtil uploadFileUtil;

    @Autowired
    private AirportGeocodeDataRepository airportGeocodeDataRepository;

    @Autowired
    private SeaportDistanceDataRepository seaportDistanceDataRepository;

    @Autowired
    private L1L3DistanceMasterRepository l1L3DistanceMasterRepository;

    @Autowired
    private CarbonXService carbonxService;

    @Value("${azure.blob.folder.name}")
    private String blobFolderPrefix;

    public static double convertCubicMetersToLiters(double cubicMeters) {
        return cubicMeters * 1000;
    }

    public static String getVehicleDistanceType(String from, String to, Double distance) {
        if (distance == null) return "NA";
        if ("UK".equalsIgnoreCase(from) && "UK".equalsIgnoreCase(to)) {
            return "Domestic, to/from UK";
        } else if ("UK".equalsIgnoreCase(from) || "UK".equalsIgnoreCase(to)) {
            if (distance < 3700.00) {
                return "Short-haul, to/from UK";
            } else {
                return "Long-haul, to/from UK";
            }
        } else {
            return "International, to/from non-UK";
        }
    }

    public static String getActivityType(double weightInKg) {
        String activityType = "";
        double weightInTons = weightInKg / 1000.0;

        if (weightInTons <= 3.5) {
            activityType = "Vans";
        } else if (weightInTons >= 3.5) {
            activityType = "HGV (all diesel)";
        }
        return activityType;
    }

    public static String getActivityCategory(double weightInKg, String activityType) {
        String activityCategory = "";
        double weightInTons = weightInKg / 1000.0;
        if (activityType == "Vans") {
            if (weightInTons <= 1.305) {
                activityCategory = "Class I (up to 1.305 tonnes)";
            } else if (weightInTons > 1.305 && weightInTons <= 1.74) {
                activityCategory = "Class II (1.305 to 1.74 tonnes)";
            } else if (weightInTons > 1.74 && weightInTons <= 3.5) {
                activityCategory = "Class III (1.74 to 3.5 tonnes)";
            }
        } else if (activityType == "HGV (all diesel)") {

            if (weightInTons > 3.5 && weightInTons <= 7.5) {
                activityCategory = "Rigid (>3.5 - 7.5 tonnes)";
            } else if (weightInTons > 7.5 && weightInTons <= 17) {
                activityCategory = "Rigid (>7.5 tonnes-17 tonnes)";
            } else if (weightInTons > 17) {
                activityCategory = "Rigid (>17 tonnes)";
            }
        }
        return activityCategory;
    }


    public static double nauticalMilesToKm(double nauticalMiles) {
        double kmPerNauticalMile = 1.852;
        return nauticalMiles * kmPerNauticalMile;
    }

    private boolean validateHeaders(Map<String, Object> sheetInfo) {
        List<String> headerList = (List<String>) sheetInfo.get(SHEET_HEADERS);
        boolean hasSpace = false;
        for (String header : headerList) {
            hasSpace = header.contains(" ");
            if (hasSpace) {
                break;
            }
        }
        return hasSpace;
    }
    @Override
    public ResponseBody structuredSheetDataMappingOld(HttpServletRequest request, Integer scopeId, Integer entityId, String mode, MultipartFile file, String monthSelected, Integer yearSelected) throws CarbonXException {
        String tenantId = null;
        String token = null;
        CarbonXUtils carbonXUtils = new CarbonXUtils();
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        if (token != null && authenticationAllowed) {
            JSONObject claim = carbonXUtils.decodeToken(token, baseUrl);
            if (claim.has("tenant_id")) {
                tenantId = claim.getString("tenant_id");
            }
        }
        Map<String, Object> sheetInfo = DMLUtils.getRawSheetInfo(file);
        boolean hasHeaderWithSpace = validateHeaders(sheetInfo);
        if (hasHeaderWithSpace) {
            throw new CarbonXException("Uploaded Sheet has column(s) header with Space");
        }

        long referenceId = System.currentTimeMillis() / 1000;
        uploadFileUtil.uploadRawFile(referenceId, tenantId, scopeId, entityId, file);

        JsonObject fileJson = externalApiUtils.excelToJson(mode, sheetInfo, file);
        String getUserToken = null;
        if (tenantId != null) {
            getUserToken = carbonXUtils.getUserToken(carbonxUser, userPassword, baseUrl);
        }

        if (getUserToken != null) {
            JsonArray jsonBusinessUnit = carbonXUtils.getBusinessUnitList(getUserToken, tenantId, baseUrl);
            JsonArray regionData = carbonXUtils.getRegionData(getUserToken, tenantId, baseUrl);
            checkRulesOld(mode, jsonBusinessUnit, regionData, tenantId, getUserToken, fileJson, referenceId, scopeId, entityId, sheetInfo, monthSelected, yearSelected);
        }
        ResponseBody body = new ResponseBody(AppConstants.SUCCESS, "Uploaded the file successfully !!", String.valueOf(referenceId), true);

        return body;
    }

    public ResponseBody structuredSheetDataMappingOld2(HttpServletRequest request, Integer scopeId, Integer entityId, String mode, MultipartFile file, String monthSelected, Integer yearSelected) throws CarbonXException {
        String tenantId = null;
        String token = null;
        CarbonXUtils carbonXUtils = new CarbonXUtils();
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        if (token != null && authenticationAllowed) {
            JSONObject claim = carbonXUtils.decodeToken(token, baseUrl);
            if (claim.has("tenant_id")) {
                tenantId = claim.getString("tenant_id");
            }
        }
        Map<String, Object> sheetInfo = DMLUtils.getRawSheetInfo(file);
        boolean hasHeaderWithSpace = validateHeaders(sheetInfo);
        if (hasHeaderWithSpace) {
            throw new CarbonXException("Uploaded Sheet has column(s) header with Space");
        }

        long referenceId = System.currentTimeMillis() / 1000;
        uploadFileUtil.uploadRawFile(referenceId, tenantId, scopeId, entityId, file);

        JsonObject fileJson = externalApiUtils.excelToJson(mode, sheetInfo, file, token);
        String getUserToken = token;

        if (getUserToken != null) {
            JsonArray jsonBusinessUnit = carbonXUtils.getBusinessUnitList(getUserToken, tenantId, baseUrl);
            JsonArray regionData = carbonXUtils.getRegionData(getUserToken, tenantId, baseUrl);
            checkRulesOld2(mode, jsonBusinessUnit, regionData, tenantId, getUserToken, fileJson, referenceId, scopeId, entityId, sheetInfo, monthSelected, yearSelected);
        }
        ResponseBody body = new ResponseBody(AppConstants.SUCCESS, "Uploaded the file successfully !!", String.valueOf(referenceId), true);

        return body;
    }

    public ResponseBody structuredSheetDataMapping(HttpServletRequest request, Integer scopeId, Integer entityId, String mode, MultipartFile file, String monthSelected, Integer yearSelected) throws CarbonXException {
        String tenantId = null;
        String token = null;
        CarbonXUtils carbonXUtils = new CarbonXUtils();
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        if (token != null && authenticationAllowed) {
            JSONObject claim = carbonXUtils.decodeToken(token, baseUrl);
            if (claim.has("tenant_id")) {
                tenantId = claim.getString("tenant_id");
            }
        }
        Map<String, Object> sheetInfo = DMLUtils.getRawSheetInfo(file);
        boolean hasHeaderWithSpace = validateHeaders(sheetInfo);
        if (hasHeaderWithSpace) {
            throw new CarbonXException("Uploaded Sheet has column(s) header with Space");
        }

        long referenceId = System.currentTimeMillis() / 1000;
        String rawFilename = uploadFileUtil.uploadRawFile(referenceId, tenantId, scopeId, entityId, file);

        JsonObject fileJson = externalApiUtils.excelToJson(mode, sheetInfo, file, token);
        String getUserToken = token;

        if (getUserToken != null) {
            JsonArray jsonBusinessUnit = carbonXUtils.getBusinessUnitList(getUserToken, tenantId, baseUrl);
            JsonArray regionData = carbonXUtils.getRegionData(getUserToken, tenantId, baseUrl);
            checkRules(mode, jsonBusinessUnit, regionData, tenantId, getUserToken, fileJson, referenceId,
                    scopeId, entityId, sheetInfo, monthSelected, yearSelected, rawFilename);
        }
        ResponseBody body = new ResponseBody(AppConstants.SUCCESS, "Uploaded the file successfully !!", String.valueOf(referenceId), true);

        return body;
    }


    private  void setRegionNameFromData(JsonArray jsonRegionData, Scope3EntityNine entityNine){
        JsonObject regionObj = null;
        for(JsonElement element : jsonRegionData){
            JsonObject obj = element.getAsJsonObject();
            if(obj.has("id") && obj.get("id").getAsString().trim().equals(entityNine.getRegion().trim())) {
                regionObj = obj;
                break;
            }
        }

        if(regionObj != null){
            String regionName = regionObj.get("region_name").getAsString().trim();
            entityNine.setRegionName(regionName);
        }
    }

    private void setBuRegionAndCountry(
            JsonArray jsonBusinessUint, String buName, Scope3EntityNine entityNine) {
        JsonObject buObj = null;
        for (JsonElement element : jsonBusinessUint) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("name") && obj.get("name").getAsString().trim().equals(buName)) {
                buObj = obj;
                break;
            }
        }
        if (buObj != null) {
            String buId = buObj.get("id").getAsString().trim();
            entityNine.setBuID(UUID.fromString(buId));
//            String region = null;
//            JsonElement regionElement = buObj.get("region");
//            if (regionElement != null && !regionElement.isJsonNull()) {
//                region = buObj.get("region").getAsString().trim();
//            }
//            entityNine.setRegion(region);
            //String country_code = buObj.get("country").getAsString().trim();

        }
        entityNine.setBuName(buName);
    }

    private JsonArray getLocationMasterData(String token, String buId, String tenantId) {
        Gson gson = new Gson();
        JsonElement locationApiResponse =
                gson.fromJson(
                        new InputStreamReader(getClass().getResourceAsStream("/LocationApiResponse.json")),
                        JsonElement.class);
        JsonObject locationApiObj = locationApiResponse.getAsJsonObject();
        //		JsonObject locationApiObj = carbonXUtils.getShipperDetail(token, buId, tenantId, baseUrl1);
        JsonObject responseData = locationApiObj.get("responseData").getAsJsonObject();
        JsonArray locationsArray = responseData.getAsJsonArray("entities");

        return locationsArray;
    }

    private void setSourceActivity(JsonObject obj, Scope3EntityNine entityNine) {
        if (obj != null) {
            String locationId = obj.get("id").getAsString().trim();
            entityNine.setSourceLocationId(locationId);
            if (obj.has("activity") && StringUtils.isNotBlank(obj.get("activity").getAsString().trim())) {
                entityNine.setSourceActivity(obj.get("activity").getAsString().trim());
            }
        } else {
            String sourceActivity = null;
            if (StringUtils.isNotBlank(entityNine.getSourceName())) {
                if (entityNine.getSourceName().toLowerCase().contains("hitachi")) {
                    sourceActivity = "Plant";
                } else if (entityNine.getSourceName().toLowerCase().contains("abb")) {
                    sourceActivity = "Supplier";
                } else {
                    sourceActivity = "NA";
                }
            }
            entityNine.setSourceActivity(sourceActivity);
        }
    }

    private void setDestinationActivity(JsonObject obj, Scope3EntityNine entityNine) {
        if (obj != null) {
            String locationId = obj.get("id").getAsString().trim();
            entityNine.setSourceLocationId(locationId);
            if (obj.has("activity") && StringUtils.isNotBlank(obj.get("activity").getAsString().trim())) {
                entityNine.setDestinationActivity(obj.get("activity").getAsString().trim());
            }
        } else {
            String destinationActivity = null;
            if (StringUtils.isNotBlank(entityNine.getDestinationName())) {
                if (entityNine.getDestinationName().toLowerCase().contains("hitachi")) {
                    destinationActivity = "Plant";
                } else if (entityNine.getDestinationName().toLowerCase().contains("abb")) {
                    destinationActivity = "Supplier";
                } else {
                    destinationActivity = "Customer";
                }
            }
            entityNine.setDestinationActivity(destinationActivity);
        }
    }

    private void setMovementType(Scope3EntityNine entityNine) {
        String movementType = null;
        String destinationActivity = entityNine.getDestinationActivity();
        String sourceActivity = entityNine.getSourceActivity();
        if (StringUtils.isNotBlank(destinationActivity) && StringUtils.isNotBlank(sourceActivity)) {
            if (sourceActivity.equals("Plant") && destinationActivity.equals("Plant")) {
                movementType = "Inter-Plant";
            } else if (destinationActivity.equals("Customer")) {
                movementType = "Outbound";
            } else if (sourceActivity.equals("Supplier")) {
                movementType = "Inbound";
            } else if (sourceActivity.equals("Service") && destinationActivity.equals("Service")) {
                movementType = "Inter-Service";
            } else if (!sourceActivity.equals("Supplier") && !destinationActivity.equals("Customer")) {
                movementType = "Inter-Warehouse";
            }
        }
        entityNine.setMovementType(movementType);
    }

    private Date setDataDateInEntity(String arrivalDate, String depDate) {
        Date dataDate = null;
        if ("NaT".equalsIgnoreCase(depDate) || StringUtils.isBlank(depDate)) {
            if (!"NaT".equalsIgnoreCase(arrivalDate) && StringUtils.isNotBlank(arrivalDate)) {
                dataDate = convertDateFromddmmyyyyFormat(arrivalDate);
            } else {
                // TODO need to check why not working here
            }
        } else {
            dataDate = convertDateFromddmmyyyyFormat(depDate);
        }
        return dataDate;
    }

    private void setFailedCount(
            Map<Integer, List<JsonObject>> failedCountMap, Integer ruleId, List<RulesMaster> allRules, JsonObject failedRow) {
        Optional<RulesMaster> rule =
                allRules.stream().filter(a -> a.getId() == ruleId).findFirst();
        if (rule.isPresent()) {
            int id = rule.get().getId();
            if (failedCountMap.containsKey(id)) {
                List<JsonObject> existing = failedCountMap.get(id);
                existing.add(failedRow);
                failedCountMap.put(id, existing);
            } else {
                List<JsonObject> row = new ArrayList<>();
                row.add(failedRow);
                failedCountMap.put(id, row);
            }
            String reason = rule.get().getDescription();
            log.info("Skipped: {}", reason);
        }
    }


    private void checkRulesOld(String mode, JsonArray jsonBusinessUnit, JsonArray regionData, String tenantId, String token, JsonObject fileJson,
                            long referenceId, int scopeId, int entityId, Map<String, Object> sheetInfo, String monthSelected, int yearSelected) {
        int totalRow = 0;
        // process the record
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet("Scope3EntityNine");
        int batchSize = 1000;
        int rowIndex = 0;
        int batchIndex = 0;
        int startRowIndex = rowIndex;
        int failedRowsCount = 0;
        Map<Integer, List<JsonObject>> failedCountForRule = new HashMap<>();
        DMLUtils.createHeaderRow(sheet, rowIndex++);
        StructureSheetStatus sheetStatus = new StructureSheetStatus();
        List<Scope3EntityNine> recordToAdd = new ArrayList<>();
        try {
            List<RulesMaster> allRules = rulesMasterRepository.findAll();
            JsonObject apiResult = fileJson.get("result").getAsJsonObject();
            JsonArray dataArray = apiResult.getAsJsonArray("data");

            Map<Integer, List<Object>> failedBatchData = new HashMap<>();
            totalRow = dataArray.size();
            if (dataArray != null) {
                JsonArray locationsArray = getLocationMasterData(token, null, tenantId);
                Map<Integer, List<Object>> entityNineList = new HashMap<>();
                int counter = 0;
                JsonObject dataObject = null;
                for (int i = 0; i < totalRow; i++) {
                    log.info("index >>> {}", i);
                    log.info("batch size >>> {}", entityNineList.size());
                    log.info("record to add >> {}", recordToAdd.size());
                    try {
                        dataObject = dataArray.get(i).getAsJsonObject();
                        if (dataObject != null && !dataObject.isJsonNull()) {
                            Scope3EntityNine entityNine = new Scope3EntityNine();
                            /// Weight rule check ///
                            String weight = dataObject.get("gross_weight").getAsString().trim();
                            if (StringUtils.isBlank(weight)) {
                                setFailedCount(failedCountForRule, 1, allRules, dataObject);
                                continue;
                            }
                            String sCountry = null;
                            String sCity = null;
                            String sPostalCode = null;
                            String sAddress = null;
                            String dCountry = null;
                            String dCity = null;
                            String dPostalCode = null;
                            String dAddress = null;
                            if ("Road".equalsIgnoreCase(mode)) {
                                /// BU ID Rule Check ///
                                String buName = dataObject.get("bu").getAsString().trim();
                                if(buName == null || buName.isEmpty()){
                                    buName = "N A";
                                }
                                else{
                                    entityNine.setTeamName("Team-" + buName);
                                }

                                setBuRegionAndCountry(jsonBusinessUnit, buName, entityNine);
                                if (entityNine.getBuID() == null) {
                                    setFailedCount(failedCountForRule, 2, allRules, dataObject);
                                    continue;
                                }

                                //set Region Name
                                setRegionNameFromData(regionData, entityNine);

                                processRoadData(dataObject, entityNine, mode);
                                // vehicle Id setter
                                double weightDouble = Double.parseDouble(weight);
                                String defraVehicleType = getActivityType(weightDouble);
                                List<VehicleMaster> vehicle =
                                        vehicleMasterRepository.findByModeOfTransportAndDefraVehicleType(
                                                mode, defraVehicleType);
                                if (vehicle != null && vehicle.size() > 0) {
                                    // entityNine.setSourceNode2VehicleId(vehicle.get(0).getId());
                                    entityNine.setNode2Node3VehicleId(vehicle.get(0).getId());
                                } else {
                                    setFailedCount(failedCountForRule, 3, allRules, dataObject);
                                    continue;
                                }
                                dAddress = dataObject.get("delivery_address_street").getAsString().trim();
                                dCountry = dataObject.get("delivery_country").getAsString().trim();
                                dCity = dataObject.get("delivery_city").getAsString().trim();
                                dPostalCode = dataObject.get("delivery_postal_code").getAsString().trim();
                                sAddress = dataObject.get("origin_address_street").getAsString().trim();
                                sCountry = dataObject.get("origin_country").getAsString().trim();
                                sCity = dataObject.get("origin_city").getAsString().trim();
                                sPostalCode = dataObject.get("origin_postal_code").getAsString().trim();

                                //set Source Country-Continent details
                                processCountryContinent(sCountry,entityNine,"Source");

                                //set Destination-Continent details
                                processCountryContinent(dCountry,entityNine,"Destination");

                                entityNine.setDestinationAddress(dAddress);
                                entityNine.setSourceAddress(sAddress);

                                entityNine.setMonthSelected(months.get(monthSelected));
                                entityNine.setYearSelected(yearSelected);

                                Date derived_Datadate =  setDataDateInEntity(
                                        dataObject.get("actual_arrival_date").getAsString().trim(),
                                        dataObject.get("actual_departure_date").getAsString().trim());
                                //entityNine.setDataDate(derived_Datadate);

                                Date temp_transactionDate = Date.valueOf(String.valueOf(yearSelected) + "-" + String.valueOf(months.get(monthSelected)) + "-01");
                                //entityNine.setTransactionDate(transactionDate);

                                if(checkValid_DataDate_Road(derived_Datadate,temp_transactionDate)){
                                    entityNine.setDataDate(derived_Datadate);
                                    Calendar cal = Calendar.getInstance();
                                    cal.setTime(derived_Datadate);
                                    //derived_Datadate.setDate(1);
                                    cal.set(Calendar.DAY_OF_MONTH, 1);
                                    entityNine.setTransactionDate(new  Date(cal.getTimeInMillis()));
                                }
                                else{
                                    entityNine.setDataDate(temp_transactionDate);
                                    entityNine.setTransactionDate(temp_transactionDate);
                                }

                            } else if ("Air".equalsIgnoreCase(mode) || "Ocean".equalsIgnoreCase(mode)) {
                                /// BU ID Rule Check ///
                                String buName = dataObject.get("bu_mapped").getAsString().trim();
                                if(buName == null || buName.isEmpty()) {
                                    buName = "N A";
                                }
                                else{
                                    entityNine.setTeamName("Team-" + buName);
                                }

                                String excelDate = dataObject.get("month").getAsString().trim();
                                String dateTokens[];
                                if(excelDate.contains("T"))
                                    excelDate= excelDate.split("T")[0];
                                excelDate = excelDate.replace("/","-");
//                                if(excelDate.contains("/"))
//                                    dateTokens = excelDate.split("/");
//                                else
//                                    dateTokens = excelDate.split("-");
//                                String transactionDate = dateTokens[2].split(" ")[0] + "-" + dateTokens[0] + "-" + "01";
                                Date transactionDate = Date.valueOf((excelDate));
                                entityNine.setTransactionDate(transactionDate);

                                setBuRegionAndCountry(jsonBusinessUnit, buName, entityNine);
                                if (entityNine.getBuID() == null) {
                                    setFailedCount(failedCountForRule, 2, allRules, dataObject);
                                    continue;
                                }

                                //set Region Name
                                setRegionNameFromData(regionData, entityNine);

                                //set year and month
                                entityNine.setMonthSelected(months.get(monthSelected));
                                entityNine.setYearSelected(yearSelected);

                                processAirOceanData(dataObject, entityNine);
                                // vehicle Id setter
                                List<VehicleMaster> vehicle = vehicleMasterRepository.findByModeOfTransport(mode);
                                if (vehicle != null && vehicle.size() > 0) {
                                    // entityNine.setSourceNode2VehicleId(vehicle.get(0).getId());
                                    entityNine.setNode2Node3VehicleId(vehicle.get(0).getId());
                                } else {
                                    setFailedCount(failedCountForRule, 3, allRules, dataObject);
                                    continue;
                                }
                                dAddress = null;
                                dCountry = dataObject.get("delivery_country").getAsString().trim();
                                dCity = dataObject.get("delivery_city").getAsString().trim();
                                dPostalCode = dataObject.get("delivery_zip_code").getAsString().trim();
                                sAddress = null;
                                sCountry = dataObject.get("pickup_country").getAsString().trim();
                                sCity = dataObject.get("pickup_city").getAsString().trim();
                                sPostalCode = dataObject.get("pickup_zip_code").getAsString().trim();

                                //set Source Country-Continent details
                                processCountryContinent(sCountry,entityNine,"Source");

                                //set Destination Continent details
                                processCountryContinent(dCountry,entityNine,"Destination");

                                String actualArrivalDate =
                                        dataObject.has("actual_arrival_date")
                                                ? dataObject.get("actual_arrival_date").getAsString().trim()
                                                : null;
                                String actualPickupDate =
                                        dataObject.has("actual_pickup_date")
                                                ? dataObject.get("actual_pickup_date").getAsString().trim()
                                                : null;
                                //entityNine.setDataDate(setDataDateInEntity(actualArrivalDate, actualPickupDate));
                                Date derived_Datadate = setDataDateInEntity(actualArrivalDate, actualPickupDate);
                                if(checkValid_DataDate(derived_Datadate,transactionDate))
                                    entityNine.setDataDate(derived_Datadate);
                                else
                                    entityNine.setDataDate(transactionDate);

                            }
//                            if (entityNine.getDataDate() == null) {
//                                Calendar cal = Calendar.getInstance();
//                                cal.add(Calendar.MONTH, -1);
//                                cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
//                                Date dataDate = new Date(cal.getTimeInMillis());
//                                entityNine.setDataDate(dataDate);
//                            }

                            // Rule 1.1
                            if (StringUtils.isBlank(entityNine.getSourceName()) || entityNine.getSourceName().equals("-") || entityNine.getSourceName().equals("..") || entityNine.getSourceName().equals(("..."))) {
                                setFailedCount(failedCountForRule, 4, allRules, dataObject);
                                continue;
                            }
                            // Rule 2.1
                            if (StringUtils.isNotBlank(entityNine.getDestinationName())) {
                                entityNine.setDestinationName(entityNine.getDestinationName());
                            }
                            JsonObject locationObj = null;
                            for (JsonElement element : locationsArray) {
                                JsonObject obj = element.getAsJsonObject();
                                if (obj.has("node")) {
                                    String l = obj.get("node").getAsString().trim();
                                    if (entityNine.getSourceName().equalsIgnoreCase(l)) {
                                        locationObj = obj;
                                        break;
                                    }
                                }
                            }
                            // Rule 5.1
                            setSourceActivity(locationObj, entityNine);
                            // Rule 6.1
                            setDestinationActivity(locationObj, entityNine);
                            // Rule 7.1
                            setMovementType(entityNine);

                            if(!mode.equalsIgnoreCase("Ocean"))
                                checkAddressInReferenceMaster(entityNine, locationObj, sAddress, sCountry, sCity, sPostalCode, dAddress, dCountry, dCity, dPostalCode);
                            else{
                                entityNine.setSourceCity(sCity);
                                entityNine.setSourceCountry(sCountry);
                                entityNine.setSourceZipcode(sPostalCode);
                                entityNine.setDestinationCity(dCity);
                                entityNine.setDestinationCountry(dCountry);
                                entityNine.setDestinationZipcode(dPostalCode);
                            }

                            // adding to list
                            List<Object> objectList = new ArrayList<>(2);
                            objectList.add(entityNine);
                            objectList.add(locationObj);
                            objectList.add(dataObject);
                            entityNineList.put(counter, objectList);
                            counter++;
                        }

                        if (!mode.equalsIgnoreCase("Ocean") && (counter == 10 || i == dataArray.size() - 1)) {
                            List<Scope3EntityNine> r = checkforAddress(entityNineList, mode, failedCountForRule, allRules, "High");
                            if (!r.isEmpty()) recordToAdd.addAll(r);
                            entityNineList.clear();
                            counter = 0;
                        }

                        if(mode.equalsIgnoreCase("Ocean") && (counter == 10 || i == dataArray.size() - 1)){
                            List<Scope3EntityNine> r = new ArrayList<>();
                            findOceanDistance(entityNineList, failedCountForRule, allRules, r);
                            if (!r.isEmpty()) recordToAdd.addAll(r);
                            entityNineList.clear();
                            counter = 0;
                        }
                    } catch (Exception exception) {
                        log.error("Error in processing record [{}] :: reference id [{}]", i, referenceId, exception);
                        if (entityNineList != null && entityNineList.size() > 0) {
                            JsonObject object = null;
                            for(var entity: entityNineList.values()){
                                failedBatchData.put(failedRowsCount++,entity);
                            }
//                            for (Map.Entry<Integer, List<Object>> map : entityNineList.entrySet()) {
//                                object = (JsonObject) map.getValue().get(2);
//                                setFailedCount(failedCountForRule, 7, allRules, object);
//                            }
                        }
                        entityNineList.clear();
                        counter = 0;
                        //throw new CarbonXException("Error while processing data");
                    }
                }
                try {
                    if (!mode.equalsIgnoreCase("Ocean") && !entityNineList.isEmpty()) {
                        List<Scope3EntityNine> r = checkforAddress(entityNineList, mode, failedCountForRule, allRules, "High");
                        if (!r.isEmpty()) recordToAdd.addAll(r);
                        entityNineList.clear();
                        counter = 0;
                    }
                    if(mode.equalsIgnoreCase("Ocean") && !entityNineList.isEmpty()){
                        List<Scope3EntityNine> r = new ArrayList<>();
                        findOceanDistance(entityNineList, failedCountForRule, allRules, r);
                        if (!r.isEmpty()) recordToAdd.addAll(r);
                        entityNineList.clear();
                        counter = 0;
                    }
                }
                catch (Exception exception){
                    log.error("Error in calling checkfoAddress, saving batch for retry later", exception);
                    if (entityNineList != null && entityNineList.size() > 0) {
                        JsonObject object = null;
                        for(var entity: entityNineList.values()){
                            failedBatchData.put(failedRowsCount++,entity);
                        }
//                        for (Map.Entry<Integer, List<Object>> map : entityNineList.entrySet()) {
//                            object = (JsonObject) map.getValue().get(2);
//                            setFailedCount(failedCountForRule, 7, allRules, object);
//                        }
                    }
                }
            }

            log.info("Entering Retry Logic");
            if (!("Ocean".equalsIgnoreCase(mode)) && !failedBatchData.isEmpty()) {

                for (var entry : failedBatchData.entrySet()) {
                    try {
                        Map<Integer, List<Object>> temp = new HashMap<>();
                        temp.put(entry.getKey(),entry.getValue());
                        List<Scope3EntityNine> r = checkforAddress(temp, mode,  failedCountForRule, allRules, "Medium");
                        if (!r.isEmpty()) recordToAdd.addAll(r);

                    }
                    catch (Exception exception) {
                        try {
                            Map<Integer, List<Object>> temp = new HashMap<>();
                            temp.put(entry.getKey(), entry.getValue());
                            List<Scope3EntityNine> r = retryCheckforAddress(temp, mode, failedCountForRule, allRules, "Low");
                            if (!r.isEmpty()) recordToAdd.addAll(r);
                        }
                        catch(Exception exception1) {
                            log.error("Error in calling retryCheckforAddress", exception1);
                            if (entry != null) {
                                JsonObject object = null;
                                object = (JsonObject) entry.getValue().get(2);
                                setFailedCount(failedCountForRule, 7, allRules, object);
                            }
                        }
                    }
                }
            }

            StringBuilder fileName = new StringBuilder(String.valueOf(referenceId)).append("-S").append(scopeId);
            if (entityId > 0) {
                fileName.append("-").append(entityId);
            }
            fileName.append("-").append(mode);
            int fCount = saveFailedCountForEachRule(failedCountForRule, referenceId);
            sheetStatus.setCreateDate(System.currentTimeMillis() / 1000);
            sheetStatus.setFailedRow(fCount);
            sheetStatus.setTotalAvailableRow(totalRow);
            sheetStatus.setSuccessRow(totalRow - fCount);
            sheetStatus.setTransportMode(mode);
            sheetStatus.setSheetName(fileName.toString());
            sheetStatus.setReferenceId(String.valueOf(referenceId));
            sheetStatus.setEntityId(entityId);
            sheetStatus.setScopeId(scopeId);
            String filePath = uploadFileUtil.createAndUploadSkippedRawExcel(tenantId, scopeId, entityId, fileName.toString(), failedCountForRule, sheetInfo, allRules);
            sheetStatus.setSkippedDataFilePath(filePath);
            sheetStatus.setClientId(tenantId);
            structureSheetStatusRepository.save(sheetStatus);
            processRecord(mode, sheet, recordToAdd);
            createStructuredSheet(sheet, rowIndex, batchIndex, batchSize, startRowIndex, workbook, mode, referenceId, tenantId, monthSelected, yearSelected);
        } catch (CarbonXException exception) {
            throw exception;
        } catch (Exception e) {
            log.error("Error while validating rules",e);
            throw new CarbonXException("Error while validating rules");
        }
    }

    private void checkRulesOld2(String mode, JsonArray jsonBusinessUnit, JsonArray regionData, String tenantId, String token, JsonObject fileJson,
                            long referenceId, int scopeId, int entityId, Map<String, Object> sheetInfo, String monthSelected, int yearSelected) {
        int totalRow = 0;
        // process the record
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet("Scope3EntityNine");
        int batchSize = 1000;
        int rowIndex = 0;
        int batchIndex = 0;
        int startRowIndex = rowIndex;
        int failedRowsCount = 0;
        int geocodeApiCallBatchSize = 20;
        Map<Integer, List<JsonObject>> failedCountForRule = new HashMap<>();
        DMLUtils.createHeaderRow(sheet, rowIndex++);
        StructureSheetStatus sheetStatus = new StructureSheetStatus();
        List<Scope3EntityNine> recordToAdd = new ArrayList<>();
        Map<Integer, List<Object>> recordToFindDistance = new HashMap<>();
        try {
            List<RulesMaster> allRules = rulesMasterRepository.findAll();
            JsonObject apiResult = fileJson.get("result").getAsJsonObject();
            JsonArray dataArray = apiResult.getAsJsonArray("data");

            Map<Integer, List<Object>> failedBatchData = new HashMap<>();
            totalRow = dataArray.size();
            if (dataArray != null) {
                JsonArray locationsArray = getLocationMasterData(token, null, tenantId);
                Map<Integer, List<Object>> entityNineList = new HashMap<>();
                int counter = 0;
                int counter1 = 0;
                JsonObject dataObject = null;
                for (int i = 0; i < totalRow; i++) {
                    log.info("index >>> {}", i);
                    log.info("batch size >>> {}", entityNineList.size());
                    log.info("record to find distance >> {}", recordToFindDistance.size());
                    try {
                        dataObject = dataArray.get(i).getAsJsonObject();
                        if (dataObject != null && !dataObject.isJsonNull()) {
                            Scope3EntityNine entityNine = new Scope3EntityNine();
                            /// Weight rule check ///
                            String weight = dataObject.get("gross_weight").getAsString().trim();
                            if (StringUtils.isBlank(weight)) {
                                setFailedCount(failedCountForRule, 1, allRules, dataObject);
                                continue;
                            }
                            String sCountry = null;
                            String sCity = null;
                            String sPostalCode = null;
                            String sAddress = null;
                            String dCountry = null;
                            String dCity = null;
                            String dPostalCode = null;
                            String dAddress = null;
                            if ("Road".equalsIgnoreCase(mode)) {
                                /// BU ID Rule Check ///
                                String buName = dataObject.get("bu").getAsString().trim();
                                if(buName == null || buName.isEmpty()){
                                    buName = "N A";
                                }
                                else{
                                    entityNine.setTeamName("Team-" + buName);
                                }

                                setBuRegionAndCountry(jsonBusinessUnit, buName, entityNine);

                                //set Region Name
                                setRegionNameFromData(regionData, entityNine);

                                processRoadData(dataObject, entityNine, mode);
                                // vehicle Id setter
                                double weightDouble = Double.parseDouble(weight);
                                String defraVehicleType = getActivityType(weightDouble);
                                List<VehicleMaster> vehicle =
                                        vehicleMasterRepository.findByModeOfTransportAndDefraVehicleType(
                                                mode, defraVehicleType);
                                if (vehicle != null && vehicle.size() > 0) {
                                    // entityNine.setSourceNode2VehicleId(vehicle.get(0).getId());
                                    entityNine.setNode2Node3VehicleId(vehicle.get(0).getId());
                                }
                                dAddress = dataObject.get("delivery_address_street").getAsString().trim();
                                dCountry = dataObject.get("delivery_country").getAsString().trim();
                                dCity = dataObject.get("delivery_city").getAsString().trim();
                                dPostalCode = dataObject.get("delivery_postal_code").getAsString().trim();
                                sAddress = dataObject.get("origin_address_street").getAsString().trim();
                                sCountry = dataObject.get("origin_country").getAsString().trim();
                                sCity = dataObject.get("origin_city").getAsString().trim();
                                sPostalCode = dataObject.get("origin_postal_code").getAsString().trim();

                                //set Source Country-Continent details
                                processCountryContinent(sCountry,entityNine,"Source");

                                //set Destination-Continent details
                                processCountryContinent(dCountry,entityNine,"Destination");

                                entityNine.setDestinationAddress(dAddress);
                                entityNine.setSourceAddress(sAddress);

                                entityNine.setMonthSelected(months.get(monthSelected));
                                entityNine.setYearSelected(yearSelected);

                                Date derived_Datadate =  setDataDateInEntity(
                                        dataObject.get("actual_arrival_date").getAsString().trim(),
                                        dataObject.get("actual_departure_date").getAsString().trim());
                                //entityNine.setDataDate(derived_Datadate);

                                Date temp_transactionDate = Date.valueOf(String.valueOf(yearSelected) + "-" + String.valueOf(months.get(monthSelected)) + "-01");
                                //entityNine.setTransactionDate(transactionDate);

                                if(checkValid_DataDate_Road(derived_Datadate,temp_transactionDate)){
                                    entityNine.setDataDate(derived_Datadate);
                                    Calendar cal = Calendar.getInstance();
                                    cal.setTime(derived_Datadate);
                                    //derived_Datadate.setDate(1);
                                    cal.set(Calendar.DAY_OF_MONTH, 1);
                                    entityNine.setTransactionDate(new  Date(cal.getTimeInMillis()));
                                }
                                else{
                                    entityNine.setDataDate(temp_transactionDate);
                                    entityNine.setTransactionDate(temp_transactionDate);
                                }

                            } else if ("Air".equalsIgnoreCase(mode) || "Ocean".equalsIgnoreCase(mode)) {
                                /// BU ID Rule Check ///
                                String buName = dataObject.get("bu_mapped").getAsString().trim();
                                if(buName == null || buName.isEmpty()) {
                                    buName = "N A";
                                }
                                else{
                                    entityNine.setTeamName("Team-" + buName);
                                }

                                String excelDate = dataObject.get("month").getAsString().trim();
                                String dateTokens[];
                                if(excelDate.contains("T"))
                                    excelDate= excelDate.split("T")[0];
                                excelDate = excelDate.replace("/","-");
//                                if(excelDate.contains("/"))
//                                    dateTokens = excelDate.split("/");
//                                else
//                                    dateTokens = excelDate.split("-");
//                                String transactionDate = dateTokens[2].split(" ")[0] + "-" + dateTokens[0] + "-" + "01";
                                Date transactionDate = Date.valueOf((excelDate));
                                entityNine.setTransactionDate(transactionDate);

                                setBuRegionAndCountry(jsonBusinessUnit, buName, entityNine);

                                //set Region Name
                                setRegionNameFromData(regionData, entityNine);

                                //set year and month
                                entityNine.setMonthSelected(months.get(monthSelected));
                                entityNine.setYearSelected(yearSelected);

                                processAirOceanData(dataObject, entityNine);
                                // vehicle Id setter
                                List<VehicleMaster> vehicle = vehicleMasterRepository.findByModeOfTransport(mode);
                                if (vehicle != null && vehicle.size() > 0) {
                                    // entityNine.setSourceNode2VehicleId(vehicle.get(0).getId());
                                    entityNine.setNode2Node3VehicleId(vehicle.get(0).getId());
                                }
                                dAddress = dataObject.get("consignee_address").getAsString().trim();
                                dCountry = dataObject.get("delivery_country").getAsString().trim();
                                dCity = dataObject.get("delivery_city").getAsString().trim();
                                dPostalCode = dataObject.get("delivery_zip_code").getAsString().trim();
                                sAddress = dataObject.get("shipper_address").getAsString().trim();
                                sCountry = dataObject.get("pickup_country").getAsString().trim();
                                sCity = dataObject.get("pickup_city").getAsString().trim();
                                sPostalCode = dataObject.get("pickup_zip_code").getAsString().trim();

                                //set Source Country-Continent details
                                processCountryContinent(sCountry,entityNine,"Source");

                                //set Destination Continent details
                                processCountryContinent(dCountry,entityNine,"Destination");

                                String actualArrivalDate =
                                        dataObject.has("actual_arrival_date")
                                                ? dataObject.get("actual_arrival_date").getAsString().trim()
                                                : null;
                                String actualPickupDate =
                                        dataObject.has("actual_pickup_date")
                                                ? dataObject.get("actual_pickup_date").getAsString().trim()
                                                : null;
                                //entityNine.setDataDate(setDataDateInEntity(actualArrivalDate, actualPickupDate));
                                Date derived_Datadate = setDataDateInEntity(actualArrivalDate, actualPickupDate);
                                if(checkValid_DataDate(derived_Datadate,transactionDate))
                                    entityNine.setDataDate(derived_Datadate);
                                else
                                    entityNine.setDataDate(transactionDate);

                            }

                            // Rule 2.1
                            if (StringUtils.isNotBlank(entityNine.getDestinationName())) {
                                entityNine.setDestinationName(entityNine.getDestinationName());
                            }
                            JsonObject locationObj = null;
                            for (JsonElement element : locationsArray) {
                                JsonObject obj = element.getAsJsonObject();
                                if (obj.has("node")) {
                                    String l = obj.get("node").getAsString().trim();
                                    if (entityNine.getSourceName().equalsIgnoreCase(l)) {
                                        locationObj = obj;
                                        break;
                                    }
                                }
                            }
                            // Rule 5.1
                            setSourceActivity(locationObj, entityNine);
                            // Rule 6.1
                            setDestinationActivity(locationObj, entityNine);
                            // Rule 7.1
                            setMovementType(entityNine);

                            entityNine.setSourceCity(sCity);
                            entityNine.setSourceCountry(sCountry);
                            entityNine.setSourceZipcode(sPostalCode);
                            entityNine.setSourceAddress(sAddress);
                            entityNine.setDestinationCity(dCity);
                            entityNine.setDestinationCountry(dCountry);
                            entityNine.setDestinationZipcode(dPostalCode);
                            entityNine.setDestinationAddress(dAddress);

                            if(!isGeocodesPresent(entityNine)) {
                                checkAddressInReferenceMaster(entityNine, locationObj, sAddress, sCountry, sCity, sPostalCode, dAddress, dCountry, dCity, dPostalCode);
                            }
                            if(isGeocodesPresent(entityNine)){
                                List<Object> objectList = new ArrayList<>(2);
                                objectList.add(entityNine);
                                objectList.add(locationObj);
                                objectList.add(dataObject);
                                recordToFindDistance.put(counter1, objectList);
                                counter1++;
                            }
                            else{
                                List<Object> objectList = new ArrayList<>(2);
                                objectList.add(entityNine);
                                objectList.add(locationObj);
                                objectList.add(dataObject);
                                entityNineList.put(counter, objectList);
                                counter++;
                            }
                        }

                        //if (entityNineList.size() > 0 && (counter == geocodeApiCallBatchSize || i == dataArray.size() - 1)) {
                        if (entityNineList.size() > 0 && i == dataArray.size() - 1) {
                            Map<Integer, List<Object>> r = checkforGeocodesOld(entityNineList, mode, failedCountForRule, allRules, "High");
                            if (!r.isEmpty()){
                                counter1 = counter1 + r.size();
                                recordToFindDistance.putAll(r);
                            }
                            entityNineList.clear();
                            counter = 0;
                        }
                    } catch (Exception exception) {
                        log.error("Error in processing record [{}] :: reference id [{}]", i, referenceId, exception);
                        if (entityNineList != null && entityNineList.size() > 0) {
                            JsonObject object = null;
                            for(var entity: entityNineList.values()){
                                failedBatchData.put(failedRowsCount++,entity);
                            }
                        }
                        entityNineList.clear();
                        counter = 0;
                        //throw new CarbonXException("Error while processing data");
                    }
                }
            }

            if(!failedBatchData.isEmpty()){
                log.info("Entering Retry Logic");
                Map<Integer, List<Object>> failedBatchData1 = new HashMap<>();
                for(int i=geocodeApiCallBatchSize/2; i>=5; i/=2){
                    failedRowsCount = 0;
                    Map<Integer, List<Object>> temp = new HashMap<>();
                    int counter = 0;
                    for (var entry : failedBatchData.entrySet()){
                        counter++;
                        temp.put(entry.getKey(),entry.getValue());
                        if(temp.size() == i || counter == failedBatchData.size()){
                            try {
                                Map<Integer, List<Object>> r = checkforGeocodesOld(temp, mode, failedCountForRule, allRules, "High");
                                if (!r.isEmpty()) recordToFindDistance.putAll(r);
                                temp.clear();
                            }catch (Exception exception){
                                log.error("Error in calling retryCheckforAddress", exception);
                                if (temp != null && temp.size() > 0) {
                                    JsonObject object = null;
                                    for(var entity: temp.values()){
                                        failedBatchData1.put(failedRowsCount++,entity);
                                    }
                                }
                                temp.clear();
                            }
                        }
                    }
                    failedBatchData.clear();
                    failedBatchData.putAll(failedBatchData1);
                }
                failedBatchData.clear();
                failedBatchData.putAll(failedBatchData1);
                for (var entry : failedBatchData.entrySet()){
                    try{
                        Map<Integer, List<Object>> temp = new HashMap<>();
                        temp.put(entry.getKey(),entry.getValue());
                        Map<Integer, List<Object>> r = checkforGeocodesOld(temp, mode, failedCountForRule, allRules, "High");
                        if (!r.isEmpty()) recordToFindDistance.putAll(r);
                    }catch (Exception exception){
                        try{
                            Map<Integer, List<Object>> temp = new HashMap<>();
                            temp.put(entry.getKey(),entry.getValue());
                            Map<Integer, List<Object>> r = checkforGeocodesOld(temp, mode, failedCountForRule, allRules, "High");
                            if (!r.isEmpty()) recordToFindDistance.putAll(r);
                        }catch (Exception exception1){
                            log.error("Error in calling retryCheckforGeocodes", exception1);
                            if (entry != null) {
                                JsonObject object = null;
                                object = (JsonObject) entry.getValue().get(2);
                                setFailedCount(failedCountForRule, 7, allRules, object);
                            }
                        }
                    }
                }
                log.info("End Retry Logic");
            }

            log.info("Entering Distance Calculation Logic");
            try{
                if ("Air".equalsIgnoreCase(mode) || "Ocean".equalsIgnoreCase(mode)){
                    Map<Integer, List<Object>> recordToFindDistanceTemp = new HashMap<>();
                    int counter2 = 0;
                    for (var entry : recordToFindDistance.entrySet()){
                        Scope3EntityNine entityNine = (Scope3EntityNine) entry.getValue().get(0);
                        checkL1andL3DistanceInDB(entityNine, mode);
                        JsonObject dataObject = (JsonObject) entry.getValue().get(2);
                        List<Object> objectList = new ArrayList<>(2);
                        objectList.add(entityNine);
                        objectList.add(null);
                        objectList.add(dataObject);
                        recordToFindDistanceTemp.put(counter2, objectList);
                        counter2++;
                    }
                    recordToFindDistance.clear();
                    Map<Integer, List<Object>> r = calculateDistanceForL1andL3(recordToFindDistanceTemp, mode, failedCountForRule, allRules);
                    if (!r.isEmpty()) recordToFindDistance.putAll(r);
                }
                List<Scope3EntityNine> r = checkforGeocodesDistances(recordToFindDistance, mode, failedCountForRule, allRules, "High");
                if (!r.isEmpty()) recordToAdd.addAll(r);
            }catch (Exception exception){
                log.error("Error in calling Distance Calculation Logic ", exception);
            }
            log.info("End Distance Calculation Logic");

            StringBuilder fileName = new StringBuilder(String.valueOf(referenceId)).append("-S").append(scopeId);
            if (entityId > 0) {
                fileName.append("-").append(entityId);
            }
            fileName.append("-").append(mode);
            int fCount = saveFailedCountForEachRule(failedCountForRule, referenceId);
            sheetStatus.setCreateDate(System.currentTimeMillis() / 1000);
            sheetStatus.setFailedRow(fCount);
            sheetStatus.setTotalAvailableRow(totalRow);
            sheetStatus.setSuccessRow(totalRow - fCount);
            sheetStatus.setTransportMode(mode);
            sheetStatus.setSheetName(fileName.toString());
            sheetStatus.setReferenceId(String.valueOf(referenceId));
            sheetStatus.setEntityId(entityId);
            sheetStatus.setScopeId(scopeId);
            String filePath = uploadFileUtil.createAndUploadSkippedRawExcel(tenantId, scopeId, entityId, fileName.toString(), failedCountForRule, sheetInfo, allRules);
            sheetStatus.setSkippedDataFilePath(filePath);
            sheetStatus.setClientId(tenantId);
            structureSheetStatusRepository.save(sheetStatus);
            processRecord(mode, sheet, recordToAdd);
            createStructuredSheet(sheet, rowIndex, batchIndex, batchSize, startRowIndex, workbook, mode, referenceId, tenantId, monthSelected, yearSelected);
        } catch (CarbonXException exception) {
            throw exception;
        } catch (Exception e) {
            log.error("Error while validating rules",e);
            throw new CarbonXException("Error while validating rules");
        }
    }

    private void checkRules(String mode, JsonArray jsonBusinessUnit, JsonArray regionData, String tenantId, String token, JsonObject fileJson,
                            long referenceId, int scopeId, int entityId, Map<String, Object> sheetInfo, String monthSelected, int yearSelected, String OrgFilename) {
        int totalRow = 0;
        // process the record
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet("Scope3EntityNine");
        int batchSize = 1000;
        int rowIndex = 0;
        int batchIndex = 0;
        int startRowIndex = rowIndex;
        int failedRowsCount = 0;
        int geocodeApiCallBatchSize = 20;
        Date transactionDate_for_DataProcessingApi = null;
        Map<Integer, List<JsonObject>> failedCountForRule = new HashMap<>();
        DMLUtils.createHeaderRow(sheet, rowIndex++);
        StructureSheetStatus sheetStatus = new StructureSheetStatus();
        List<Scope3EntityNine> recordToAdd = new ArrayList<>();
        Map<Integer, List<Object>> recordToFindDistance = new HashMap<>();
        try {
            List<RulesMaster> allRules = rulesMasterRepository.findAll();
            JsonObject apiResult = fileJson.get("result").getAsJsonObject();
            JsonArray dataArray = apiResult.getAsJsonArray("data");

            Map<Integer, List<Object>> failedBatchData = new HashMap<>();
            totalRow = dataArray.size();
            if (dataArray != null) {
                JsonArray locationsArray = getLocationMasterData(token, null, tenantId);
                Map<Integer, List<Object>> entityNineList = new HashMap<>();
                int counter = 0;
                int counter1 = 0;
                JsonObject dataObject = null;
                log.info("Fetching records from Excel...Please wait");
                for (int i = 0; i < totalRow; i++) {
//                    log.info("index >>> {}", i);
//                    log.info("batch size >>> {}", entityNineList.size());
//                    log.info("record to find distance >> {}", recordToFindDistance.size());
                    try {
                        dataObject = dataArray.get(i).getAsJsonObject();
                        if (dataObject != null && !dataObject.isJsonNull()) {
                            Scope3EntityNine entityNine = new Scope3EntityNine();
                            /// Weight rule check ///
                            String weight = dataObject.get("gross_weight").getAsString().trim();
                            if (StringUtils.isBlank(weight)) {
                                setFailedCount(failedCountForRule, 1, allRules, dataObject);
                                continue;
                            }
                            // Add one more condition to check if weight contains anything other than numbers
                            if (!weight.matches("\\d*\\.?\\d+")) {
                                setFailedCount(failedCountForRule, 10, allRules, dataObject);
                                continue;
                            }
                            String sCountry = null;
                            String sCity = null;
                            String sPostalCode = null;
                            String sAddress = null;
                            String dCountry = null;
                            String dCity = null;
                            String dPostalCode = null;
                            String dAddress = null;
                            if ("Road".equalsIgnoreCase(mode)) {
                                /// BU ID Rule Check ///
                                String buName = dataObject.get("bu").getAsString().trim();
                                if(buName == null || buName.isEmpty()){
                                    buName = "N A";
                                }
                                else{
                                    entityNine.setTeamName("Team-" + buName);
                                }

                                //validate date format in excel
                                if (!isValidDate(dataObject.get("actual_departure_date").getAsString().trim(), "yyyy-MM-dd'T'HH:mm:ss")){
                                    setFailedCount(failedCountForRule, 9, allRules, dataObject);
                                    continue;
                                }

                                if (!isValidDate(dataObject.get("actual_arrival_date").getAsString().trim(), "yyyy-MM-dd'T'HH:mm:ss")){
                                    setFailedCount(failedCountForRule, 9, allRules, dataObject);
                                    continue;
                                }

                                setBuRegionAndCountry(jsonBusinessUnit, buName, entityNine);

                                if(entityNine.getBuID() == null){
                                    setFailedCount(failedCountForRule, 2, allRules, dataObject);
                                    continue;
                                }
                                //set Region Name
                                //setRegionNameFromData(regionData, entityNine);

                                processRoadData(dataObject, entityNine, mode);
                                // vehicle Id setter
                                double weightDouble = Double.parseDouble(weight);
                                String defraVehicleType = getActivityType(weightDouble);
                                List<VehicleMaster> vehicle =
                                        vehicleMasterRepository.findByModeOfTransportAndDefraVehicleType(
                                                mode, defraVehicleType);
                                if (vehicle != null && vehicle.size() > 0) {
                                    // entityNine.setSourceNode2VehicleId(vehicle.get(0).getId());
                                    entityNine.setNode2Node3VehicleId(vehicle.get(0).getId());
                                }
                                dAddress = dataObject.get("delivery_address_street").getAsString().trim();
                                dCountry = dataObject.get("delivery_country").getAsString().trim();
                                dCity = dataObject.get("delivery_city").getAsString().trim();
                                dPostalCode = dataObject.get("delivery_postal_code").getAsString().trim();
                                sAddress = dataObject.get("origin_address_street").getAsString().trim();
                                sCountry = dataObject.get("origin_country").getAsString().trim();
                                sCity = dataObject.get("origin_city").getAsString().trim();
                                sPostalCode = dataObject.get("origin_postal_code").getAsString().trim();

                                //set Source Country-Continent details
                                processCountryContinent(sCountry,entityNine,"Source");

                                //set Destination-Continent details
                                processCountryContinent(dCountry,entityNine,"Destination");

                                entityNine.setDestinationAddress(dAddress);
                                entityNine.setSourceAddress(sAddress);

                                entityNine.setMonthSelected(months.get(monthSelected));
                                entityNine.setYearSelected(yearSelected);

                                Date derived_Datadate =  setDataDateInEntity(
                                        dataObject.get("actual_arrival_date").getAsString().trim(),
                                        dataObject.get("actual_departure_date").getAsString().trim());
                                //entityNine.setDataDate(derived_Datadate);

                                Date temp_transactionDate = Date.valueOf(String.valueOf(yearSelected) + "-" + String.valueOf(months.get(monthSelected)) + "-01");
                                //entityNine.setTransactionDate(transactionDate);

                                if(checkValid_DataDate_Road(derived_Datadate,temp_transactionDate)){
                                    entityNine.setDataDate(derived_Datadate);
                                    Calendar cal = Calendar.getInstance();
                                    cal.setTime(derived_Datadate);
                                    //derived_Datadate.setDate(1);
                                    cal.set(Calendar.DAY_OF_MONTH, 1);
                                    entityNine.setTransactionDate(new  Date(cal.getTimeInMillis()));
                                }
                                else{
                                    entityNine.setDataDate(temp_transactionDate);
                                    entityNine.setTransactionDate(temp_transactionDate);
                                }

                            } else if ("Air".equalsIgnoreCase(mode) || "Ocean".equalsIgnoreCase(mode)) {
                                /// BU ID Rule Check ///
                                String buName = dataObject.get("bu_mapped").getAsString().trim();
                                if(buName == null || buName.isEmpty()) {
                                    buName = "N A";
                                }
                                else{
                                    entityNine.setTeamName("Team-" + buName);
                                }

                                String excelDate = dataObject.get("month").getAsString().trim();

                                //validate date format in excel
                                if (!isValidDate(excelDate, "yyyy-MM-dd'T'HH:mm:ss")){
                                    setFailedCount(failedCountForRule, 9, allRules, dataObject);
                                    continue;
                                }

                                String dateTokens[];
                                if(excelDate.contains("T"))
                                    excelDate= excelDate.split("T")[0];
                                excelDate = excelDate.replace("/","-");
//                                if(excelDate.contains("/"))
//                                    dateTokens = excelDate.split("/");
//                                else
//                                    dateTokens = excelDate.split("-");
//                                String transactionDate = dateTokens[2].split(" ")[0] + "-" + dateTokens[0] + "-" + "01";
                                Date transactionDate = Date.valueOf((excelDate));
                                entityNine.setTransactionDate(transactionDate);

                                setBuRegionAndCountry(jsonBusinessUnit, buName, entityNine);
                                if(entityNine.getBuID() == null){
                                    setFailedCount(failedCountForRule, 2, allRules, dataObject);
                                    continue;
                                }
                                //set Region Name
                                //setRegionNameFromData(regionData, entityNine);

                                //set year and month
                                entityNine.setMonthSelected(months.get(monthSelected));
                                entityNine.setYearSelected(yearSelected);

                                processAirOceanData(dataObject, entityNine);
                                // vehicle Id setter
                                List<VehicleMaster> vehicle = vehicleMasterRepository.findByModeOfTransport(mode);
                                if (vehicle != null && vehicle.size() > 0) {
                                    // entityNine.setSourceNode2VehicleId(vehicle.get(0).getId());
                                    entityNine.setNode2Node3VehicleId(vehicle.get(0).getId());
                                }

                                double weightDouble = Double.parseDouble(weight);
                                String defraVehicleType = getActivityType(weightDouble);
                                List<VehicleMaster> vehicleType =
                                        vehicleMasterRepository.findByModeOfTransportAndDefraVehicleType(
                                                "Road", defraVehicleType);
                                if (vehicleType != null && vehicleType.size() > 0) {
                                    entityNine.setSourceNode2VehicleId(vehicleType.get(0).getId());
                                    entityNine.setNode3DestinationVehicleId(vehicleType.get(0).getId());
                                }

                                dAddress = dataObject.get("consignee_address").getAsString().trim();
                                dCountry = dataObject.get("consignee_country").getAsString().trim();
                                dCity = dataObject.get("consignee_city").getAsString().trim();
                                dPostalCode = dataObject.get("consignee_zip_code").getAsString().trim();
                                sAddress = dataObject.get("shipper_address").getAsString().trim();
                                sCountry = dataObject.get("shipper_country").getAsString().trim();
                                sCity = dataObject.get("shipper_city").getAsString().trim();
                                sPostalCode = dataObject.get("shipper_zip_code").getAsString().trim();

                                //Country Rule Check
                                if (StringUtils.isBlank(sCountry) || sCountry.equals("-") || sCountry.equals("..") || sCountry.equals(("..."))
                                    || StringUtils.isBlank(dCountry) || dCountry.equals("-") || dCountry.equals("..") || dCountry.equals(("..."))) {
                                    setFailedCount(failedCountForRule, 5, allRules, dataObject);
                                    continue;
                                }
                                //set Source Country-Continent details
                                processCountryContinent(sCountry,entityNine,"Source");

                                //set Destination Continent details
                                processCountryContinent(dCountry,entityNine,"Destination");

                                String actualArrivalDate =
                                        dataObject.has("actual_arrival_date")
                                                ? dataObject.get("actual_arrival_date").getAsString().trim()
                                                : null;
                                String actualPickupDate =
                                        dataObject.has("actual_pickup_date")
                                                ? dataObject.get("actual_pickup_date").getAsString().trim()
                                                : null;
                                //entityNine.setDataDate(setDataDateInEntity(actualArrivalDate, actualPickupDate));
                                Date derived_Datadate = setDataDateInEntity(actualArrivalDate, actualPickupDate);
                                if(checkValid_DataDate(derived_Datadate,transactionDate))
                                    entityNine.setDataDate(derived_Datadate);
                                else
                                    entityNine.setDataDate(transactionDate);

                            }

                            // Rule 2.1
                            if (StringUtils.isNotBlank(entityNine.getDestinationName())) {
                                entityNine.setDestinationName(entityNine.getDestinationName());
                            }
                            JsonObject locationObj = null;
                            for (JsonElement element : locationsArray) {
                                JsonObject obj = element.getAsJsonObject();
                                if (obj.has("node")) {
                                    String l = obj.get("node").getAsString().trim();
                                    if (entityNine.getSourceName().equalsIgnoreCase(l)) {
                                        locationObj = obj;
                                        break;
                                    }
                                }
                            }
                            // Rule 5.1
                            setSourceActivity(locationObj, entityNine);
                            // Rule 6.1
                            setDestinationActivity(locationObj, entityNine);
                            // Rule 7.1
                            setMovementType(entityNine);

                            entityNine.setSourceCity(sCity);
                            entityNine.setSourceCountry(sCountry);
                            entityNine.setSourceZipcode(sPostalCode);
                            entityNine.setSourceAddress(sAddress);
                            entityNine.setDestinationCity(dCity);
                            entityNine.setDestinationCountry(dCountry);
                            entityNine.setDestinationZipcode(dPostalCode);
                            entityNine.setDestinationAddress(dAddress);

                            if(transactionDate_for_DataProcessingApi == null){
                                transactionDate_for_DataProcessingApi = entityNine.getTransactionDate();
                            }

                            // check geocode from DB
                            checkAddressInReferenceMaster(entityNine, locationObj, sAddress, sCountry, sCity, sPostalCode, dAddress, dCountry, dCity, dPostalCode);

                            // if geocode present in DB collect record (in recordToFindDistance) for distance calculation
                            if(isGeocodesPresent(entityNine)){
                                entityNine.setAccuracy("High");
                                List<Object> objectList = new ArrayList<>(2);
                                objectList.add(entityNine);
                                objectList.add(locationObj);
                                objectList.add(dataObject);
                                recordToFindDistance.put(counter1, objectList);
                                counter1++;
                            }
                            else{ //if geocodes not available in DB then collect this record (in entityNineList) for geocode calculation
                                List<Object> objectList = new ArrayList<>(2);
                                objectList.add(entityNine);
                                objectList.add(locationObj);
                                objectList.add(dataObject);
                                entityNineList.put(counter, objectList);
                                counter++;
                            }
                        }

                        //if (entityNineList.size() > 0 && (counter == geocodeApiCallBatchSize || i == dataArray.size() - 1)) {
                        if (entityNineList.size() > 0 && i == dataArray.size() - 1) {
                            Map<Integer, List<Object>> r = checkforGeocodes(entityNineList, mode, failedCountForRule, allRules, "High");
                            if (!r.isEmpty()){
                                for (Map.Entry<Integer, List<Object>> entry : r.entrySet()) {
                                    recordToFindDistance.put(counter1++, entry.getValue());
                                }
                            }
                            entityNineList.clear();
                            counter = 0;
                        }
                    } catch (Exception exception) {
                        log.error("Error in processing record [{}] :: reference id [{}]", i, referenceId, exception);
                        if (entityNineList != null && entityNineList.size() > 0) {
                            Map<Integer, List<Object>> r = checkforGeocodes(entityNineList, mode, failedCountForRule, allRules, "High");
                            if (!r.isEmpty()){
                                for (Map.Entry<Integer, List<Object>> entry : r.entrySet()) {
                                    recordToFindDistance.put(counter1++, entry.getValue());
                                }
                            }
                        }
                        entityNineList.clear();
                        counter = 0;
                        //throw new CarbonXException("Error while processing data");
                    }
                }
            }

            log.info("Entering Distance Calculation Logic");
            try{
                if ("Air".equalsIgnoreCase(mode) || "Ocean".equalsIgnoreCase(mode)){
                    Map<Integer, List<Object>> recordToFindDistanceTemp = new HashMap<>();
                    int counter2 = 0;
                    for (var entry : recordToFindDistance.entrySet()){
                        Scope3EntityNine entityNine = (Scope3EntityNine) entry.getValue().get(0);
                        checkL1andL3DistanceInDB(entityNine, mode);
                        JsonObject dataObject = (JsonObject) entry.getValue().get(2);
                        List<Object> objectList = new ArrayList<>(2);
                        objectList.add(entityNine);
                        objectList.add(null);
                        objectList.add(dataObject);
                        recordToFindDistanceTemp.put(counter2, objectList);
                        counter2++;
                    }
                    Map<Integer, List<Object>> r = calculateDistanceForL1andL3(recordToFindDistanceTemp, mode, failedCountForRule, allRules);
                    if (!r.isEmpty()){
                        recordToFindDistance.clear();
                        recordToFindDistance.putAll(r);
                    }
                }
                List<Scope3EntityNine> r = checkforGeocodesDistances(recordToFindDistance, mode, failedCountForRule, allRules, "High");
                if (!r.isEmpty()) recordToAdd.addAll(r);
            }catch (Exception exception){
                log.error("Error in calling Distance Calculation Logic ", exception);
            }
            log.info("End Distance Calculation Logic");
//            StringBuilder fileName = new StringBuilder(String.valueOf(referenceId)).append("-S").append(scopeId);
//            if (entityId > 0) {
//                fileName.append("-").append(entityId);
//            }
//            fileName.append("-").append(mode);

            StringBuilder fileName = new StringBuilder("S").append(scopeId);
            if (entityId > 0) {
                fileName.append("-").append(entityId);
            }
            fileName.append("-").append(mode).append("-").append(monthSelected).append("-")
                    .append(yearSelected).append("-").append(String.valueOf(referenceId));

            StringBuilder rawFinalPath = new StringBuilder(blobFolderPrefix).append("-").append("RawData/").append(tenantId).append("/s")
                    .append(scopeId);
            if (entityId > 0) {
                rawFinalPath.append("-").append(entityId).append("/");
            }
            rawFinalPath.append(OrgFilename);
            //rawFinalPath.append(fileName.toString()).append(".xlsx");

            StringBuilder archiveFinalPath = new StringBuilder(blobFolderPrefix).append("-").append("archive/").append(tenantId)
                    .append("/scope3").append("/s").append(scopeId);
            if (entityId > 0) {
                archiveFinalPath.append("-").append(entityId).append("/");
            }
            archiveFinalPath.append(fileName.toString()).append(".xlsx");

            int fCount = saveFailedCountForEachRule(failedCountForRule, referenceId);
            sheetStatus.setCreateDate(System.currentTimeMillis() / 1000);
            sheetStatus.setFailedRow(fCount);
            sheetStatus.setTotalAvailableRow(totalRow);
            sheetStatus.setSuccessRow(totalRow - fCount);
            sheetStatus.setTransportMode(mode);
            sheetStatus.setSheetName(fileName.toString());
            sheetStatus.setReferenceId(String.valueOf(referenceId));
            sheetStatus.setEntityId(entityId);
            sheetStatus.setScopeId(scopeId);
            String filePath = uploadFileUtil.createAndUploadSkippedRawExcel(tenantId, scopeId, entityId, fileName.toString(), failedCountForRule, sheetInfo, allRules);
            sheetStatus.setSkippedDataFilePath(filePath);
            sheetStatus.setClientId(tenantId);
            sheetStatus.setMonthSelected(monthSelected);
            sheetStatus.setYearSelected(yearSelected);
            sheetStatus.setRawDataFilePath(rawFinalPath.toString());
            sheetStatus.setArchiveDataFilePath(archiveFinalPath.toString());
            structureSheetStatusRepository.save(sheetStatus);
            processRecord(mode, sheet, recordToAdd);
            log.info("Entries Processed " + totalRow + " Rows Uploaded: " + (totalRow - fCount) + " Rows Skipped: " + fCount);
            String liveFilePath = createStructuredSheet(sheet, rowIndex, batchIndex, batchSize, startRowIndex, workbook, mode, referenceId, tenantId, monthSelected, yearSelected);
            carbonxService.fileSaveWithPath(liveFilePath, token, mode, transactionDate_for_DataProcessingApi.toString());
        } catch (CarbonXException exception) {
            throw exception;
        } catch (Exception e) {
            log.error("Error while validating rules",e);
            throw new CarbonXException("Error while validating rules");
        }
    }


    private void findOceanDistance(Map<Integer, List<Object>> entityNineList, Map<Integer, List<JsonObject>> failedCountForRule, List<RulesMaster> allRules, List<Scope3EntityNine> r) {
        for (Map.Entry<Integer, List<Object>> map : entityNineList.entrySet()) {
            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
            double d = 0D;
            JsonObject distanceObject = calculateSeaDistance(entityNine.getNode2Name(), entityNine.getNode3Name(), baseUrl2);
            if (distanceObject != null) {
                JsonObject jsonResult = distanceObject.get("result").getAsJsonObject();
                if (!jsonResult.entrySet().isEmpty()) {
                    if (jsonResult.get("data") != null) {
                        for (JsonElement element : jsonResult.get("data").getAsJsonArray()) {
                            JsonObject distanceObj = element.getAsJsonObject();
                            Double distance1 = distanceObj.get("distance_via_1").getAsDouble();
                            d = nauticalMilesToKm(distance1);
                            break;
                        }
                    }
                    if (d <= 0D) {
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        setFailedCount(failedCountForRule, 6, allRules, jsonObject);
                    } else {
                        // entityNine.setSourceNode2Distance(d);
                        // entityNine.setSourceNode2DistanceUnit("km");
                        entityNine.setNode2Node3Distance(d);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setAccuracy("High");
                        r.add(entityNine);
                        //processedRow.add(map.getKey());
                    }
                } else {
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    setFailedCount(failedCountForRule, 8, allRules, jsonObject);
                }
            }
            else{
                JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                setFailedCount(failedCountForRule, 8, allRules, jsonObject);
            }

        }

    }


    private boolean checkValid_DataDate_Road(Date derivedDatadate, Date transactionDate) {
        if(derivedDatadate == null)
            return false;

        Calendar cal_derivedDatadate = Calendar.getInstance();
        Calendar cal_transactionDate= Calendar.getInstance();
        cal_derivedDatadate.setTime(derivedDatadate);
        cal_transactionDate.setTime(transactionDate);

        if(abs(cal_derivedDatadate.get(Calendar.YEAR) - cal_transactionDate.get(Calendar.YEAR)) <= 3)
            return true;

        return false;
    }
    private boolean checkValid_DataDate(Date derivedDatadate, Date transactionDate) {
        if(derivedDatadate == null)
            return false;

        Calendar cal_derivedDatadate = Calendar.getInstance();
        Calendar cal_transactionDate= Calendar.getInstance();
        cal_derivedDatadate.setTime(derivedDatadate);
        cal_transactionDate.setTime(transactionDate);

        if(cal_derivedDatadate.get(Calendar.YEAR) == cal_transactionDate.get(Calendar.YEAR)){
            if(cal_derivedDatadate.get(Calendar.MONTH) == cal_transactionDate.get(Calendar.MONTH))
                return true;
        }

        return false;
    }


    public String createStructuredSheet(Sheet sheet, int rowIndex, int batchIndex, int batchSize, int startRowIndex, SXSSFWorkbook workbook,
                                        String mode, long referenceId, String clientId, String monthSelected, int yearSelected) throws IOException {
        // ByteArrayOutputStream out = new ByteArrayOutputStream();

        if (batchIndex == batchSize) {
            // Flush the batch to the Excel file
            ((SXSSFSheet) sheet).flushRows(batchSize);
            // Delete the rows in the batch to clear them from memory
            sheet.shiftRows(startRowIndex + batchSize, rowIndex - 1, -batchSize);
            // Reset the batch index
            batchIndex = 0;
        }

        // Flush the remaining batch to the Excel file
        ((SXSSFSheet) sheet).flushRows(batchSize);

        String tmpdir = System.getProperty("java.io.tmpdir");
        File f = new File(tmpdir + "workbookStructureSheet.xlsx");
        f.delete();

        FileOutputStream outputStream = new FileOutputStream(tmpdir + "workbookStructureSheet.xlsx");
        workbook.write(outputStream);
        workbook.close();

        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;

        BlobContainerClient blobContainerClient =
                new BlobContainerClientBuilder()
                        .connectionString(constr)
                        .containerName(accountName)
                        .buildClient();

        Integer scopeId = 3;
        Integer entityId = 9;
        String finalPath = "", scopePath = "";

        if ((clientId != null && scopeId != null) && (scopeId > 0 && scopeId <= 3)) {
            scopePath = CarbonXUtils.getEntityName(scopeId, entityId);
            finalPath = blobFolderPrefix + "-" + Constants.Live + "/" + clientId + "/" + scopePath;
        }

        // Write the workbook to a file
//        BlobClient blobClientFailed =
//                blobContainerClient.getBlobClient(
//                        finalPath + "/" + referenceId + "-S3-9-" + mode + ".xlsx");

        BlobClient blobClientFailed =
                blobContainerClient.getBlobClient(finalPath + "/" + "S3-9-" + mode + "-" +
                        monthSelected + "-" + yearSelected + "-" + referenceId + ".xlsx");

        // Specify the Path of the Excel file
        String path = tmpdir + "workbookStructureSheet.xlsx";
        File excelFile = new File(path);

        // Create an input stream from the file
        InputStream inputStreamFailed = new FileInputStream(excelFile);
        blobClientFailed.upload(inputStreamFailed, excelFile.length(), true);

        return "carbnonx/" + blobClientFailed.getBlobName();
    }

    private int saveFailedCountForEachRule(Map<Integer, List<JsonObject>> failedCount, long referenceId) {
        int failedRecords = 0;
        for (Map.Entry<Integer, List<JsonObject>> failRule : failedCount.entrySet()) {
            List<JsonObject> failedRows = failRule.getValue();
            failedRecords += failedRows.size();
            if (CollectionUtils.isNotEmpty(failedRows)) {
                RawDataRulesStatus dataRulesStatus = new RawDataRulesStatus();
                dataRulesStatus.setRuleId(failRule.getKey());
                dataRulesStatus.setCount(failedRows.size());
                dataRulesStatus.setReferenceId(String.valueOf(referenceId));
                rawDataRulesStatusRepository.save(dataRulesStatus);
            }
        }
        return failedRecords;
    }

    private void checkAddressInReferenceMaster(Scope3EntityNine entityNine, JsonObject locationObj, String sAddress, String sCountry,
                                               String sCity, String sPostalCode, String dAddress, String dCountry, String dCity, String dPostalCode) {
        if (StringUtils.isBlank(dAddress)) {
            if (locationObj != null && !locationObj.isJsonNull()) {
                if (locationObj.has("node")
                        && locationObj.get("node").getAsString().trim().equals(entityNine.getDestinationName())) {
                    String responseAddress = locationObj.get("address_line_1").getAsString().trim();
                    JsonObject coordinates = locationObj.get("coordinates").getAsJsonObject();
                    entityNine.setDestinationAddress(responseAddress);
                    entityNine.setDestinationLat(coordinates.get("x").getAsString().trim());
                    entityNine.setDestinationLong(coordinates.get("y").getAsString().trim());
                    entityNine.setDestinationCountry(
                            locationObj.get("locationHierarchyLevel1").getAsString().trim());
                    entityNine.setDestinationCity(locationObj.get("locationHierarchyLevel2").getAsString().trim());
                    entityNine.setDestinationZipcode(
                            locationObj.get("locationHierarchyLevel3").getAsString().trim());
                }
            }
            if (StringUtils.isBlank(entityNine.getDestinationAddress())) {
                Optional<LogHubGeoCodeData> existingGeoCodeData = loghubData.getGeoCodeDataFromDb(dCountry, dCity, dPostalCode, dAddress);
                if (existingGeoCodeData.isPresent()) {
                    LogHubGeoCodeData geoCodeData = existingGeoCodeData.get();
                    entityNine.setDestinationLat(String.valueOf(geoCodeData.getParsedLatitude()));
                    entityNine.setDestinationLong(String.valueOf(geoCodeData.getParsedLongitude()));
                    entityNine.setDestinationCountry(geoCodeData.getParsedCountry());
                    if(geoCodeData.getParsedCountry()==null || geoCodeData.getParsedCountry().isEmpty()){
                        entityNine.setDestinationCountry(dCountry);
                    }
                    entityNine.setDestinationCity(geoCodeData.getParsedCity());
                    if(geoCodeData.getParsedCity()==null || geoCodeData.getParsedCity().isEmpty()){
                        entityNine.setDestinationCity(dCity);
                    }
                    entityNine.setDestinationZipcode(geoCodeData.getParsedPostalCode());
                    if(geoCodeData.getParsedPostalCode()==null || geoCodeData.getParsedPostalCode().isEmpty()){
                        entityNine.setDestinationZipcode(dPostalCode);
                    }
                } else {
                    entityNine.setDestinationCountry(dCountry);
                    entityNine.setDestinationCity(dCity);
                    entityNine.setDestinationZipcode(dPostalCode);
                    entityNine.setDestinationAddress(dAddress);
                    entityNine.setDGeoCodeNotFound(true);
                }
            }
        } else {
            Optional<LogHubGeoCodeData> existingGeoCodeData = loghubData.getGeoCodeDataFromDb(dCountry, dCity, dPostalCode, dAddress);
            if (existingGeoCodeData.isPresent()) {
                LogHubGeoCodeData geoCodeData = existingGeoCodeData.get();
                entityNine.setDestinationLat(String.valueOf(geoCodeData.getParsedLatitude()));
                entityNine.setDestinationLong(String.valueOf(geoCodeData.getParsedLongitude()));
                entityNine.setDestinationCountry(geoCodeData.getParsedCountry());
                if(geoCodeData.getParsedCountry()==null || geoCodeData.getParsedCountry().isEmpty()){
                    entityNine.setDestinationCountry(dCountry);
                }
                entityNine.setDestinationCity(geoCodeData.getParsedCity());
                if(geoCodeData.getParsedCity()==null || geoCodeData.getParsedCity().isEmpty()){
                    entityNine.setDestinationCity(dCity);
                }
                entityNine.setDestinationZipcode(geoCodeData.getParsedPostalCode());
                if(geoCodeData.getParsedPostalCode()==null || geoCodeData.getParsedPostalCode().isEmpty()){
                    entityNine.setDestinationZipcode(dPostalCode);
                }
            } else {
                entityNine.setDestinationCountry(dCountry);
                entityNine.setDestinationCity(dCity);
                entityNine.setDestinationZipcode(dPostalCode);
                entityNine.setDestinationAddress(dAddress);
                entityNine.setDGeoCodeNotFound(true);
            }
        }
        if (StringUtils.isBlank(sAddress)) {
            if (locationObj != null && !locationObj.isJsonNull()) {
                if (locationObj.has("node")
                        && locationObj.get("node").getAsString().trim().equals(entityNine.getSourceName())) {
                    String responseAddress = locationObj.get("address_line_1").getAsString().trim();
                    JsonObject coordinates = locationObj.get("coordinates").getAsJsonObject();
                    entityNine.setSourceAddress(responseAddress);
                    entityNine.setSourceLatitude(coordinates.get("x").getAsString().trim());
                    entityNine.setSourceLongitude(coordinates.get("y").getAsString().trim());
                    entityNine.setSourceCountry(locationObj.get("locationHierarchyLevel1").getAsString().trim());
                    entityNine.setSourceCity(locationObj.get("locationHierarchyLevel2").getAsString().trim());
                    entityNine.setSourceZipcode(locationObj.get("locationHierarchyLevel3").getAsString().trim());
                }
            }
            if (StringUtils.isBlank(entityNine.getSourceAddress())) {
                Optional<LogHubGeoCodeData> existingGeoCodeData = loghubData.getGeoCodeDataFromDb(sCountry, sCity, sPostalCode, sAddress);
                if (existingGeoCodeData.isPresent()) {
                    LogHubGeoCodeData geoCodeData = existingGeoCodeData.get();
                    entityNine.setSourceLatitude(String.valueOf(geoCodeData.getParsedLatitude()));
                    entityNine.setSourceLongitude(String.valueOf(geoCodeData.getParsedLongitude()));
                    entityNine.setSourceCountry(geoCodeData.getParsedCountry());
                    if(geoCodeData.getParsedCountry()==null || geoCodeData.getParsedCountry().isEmpty()){
                        entityNine.setSourceCountry(sCountry);
                    }
                    entityNine.setSourceCity(geoCodeData.getParsedCity());
                    if(geoCodeData.getParsedCity()==null || geoCodeData.getParsedCity().isEmpty()){
                        entityNine.setSourceCity(sCity);
                    }
                    entityNine.setSourceZipcode(geoCodeData.getParsedPostalCode());
                    if(geoCodeData.getParsedPostalCode()==null || geoCodeData.getParsedPostalCode().isEmpty()){
                        entityNine.setSourceZipcode(sPostalCode);
                    }
                } else {
                    entityNine.setSourceCountry(sCountry);
                    entityNine.setSourceCity(sCity);
                    entityNine.setSourceZipcode(sPostalCode);
                    entityNine.setSourceAddress(sAddress);
                    entityNine.setGeoCodeNotFound(true);
                }
            }
        } else {
            Optional<LogHubGeoCodeData> existingGeoCodeData = loghubData.getGeoCodeDataFromDb(sCountry, sCity, sPostalCode, sAddress);
            if (existingGeoCodeData.isPresent()) {
                LogHubGeoCodeData geoCodeData = existingGeoCodeData.get();
                entityNine.setSourceLatitude(String.valueOf(geoCodeData.getParsedLatitude()));
                entityNine.setSourceLongitude(String.valueOf(geoCodeData.getParsedLongitude()));
                entityNine.setSourceCountry(geoCodeData.getParsedCountry());
                if(geoCodeData.getParsedCountry()==null || geoCodeData.getParsedCountry().isEmpty()){
                    entityNine.setSourceCountry(sCountry);
                }
                entityNine.setSourceCity(geoCodeData.getParsedCity());
                if(geoCodeData.getParsedCity()==null || geoCodeData.getParsedCity().isEmpty()){
                    entityNine.setSourceCity(sCity);
                }
                entityNine.setSourceZipcode(geoCodeData.getParsedPostalCode());
                if(geoCodeData.getParsedPostalCode()==null || geoCodeData.getParsedPostalCode().isEmpty()){
                    entityNine.setSourceZipcode(sPostalCode);
                }
            } else {
                entityNine.setSourceCountry(sCountry);
                entityNine.setSourceCity(sCity);
                entityNine.setSourceZipcode(sPostalCode);
                entityNine.setSourceAddress(sAddress);
                entityNine.setGeoCodeNotFound(true);
            }
        }
    }

    private List<Scope3EntityNine> checkforAddress(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        log.info("Enter checkforAddress method");
        boolean geoCodeFailed = false;
        List<Scope3EntityNine> list = new ArrayList<>();
        List<Integer> processedRow = new ArrayList<>();

        List<Scope3EntityNine> entityNineList = new ArrayList<>();
        int faildCount = 0;
        JsonArray jsonArray = new JsonArray();

        if (Constants.MODE_AIR.equalsIgnoreCase(mode)) {
            int c = 0;
            for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                if (StringUtils.isBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry().equals("-") && entityNine.getSourceCountry().equals("..") && entityNine.getSourceCountry().equals("...")) {
                    faildCount++;
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    jsonArray.add(jsonObject);
                    //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                }
                else{
                    double distance = calculateAirDistance(entityNine);
                    if (distance <= 0D) {
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        //setFailedCount(failedCountMap, 6, allRules, jsonObject);
                    } else {
                        // entityNine.setSourceNode2Distance(d);
                        // entityNine.setSourceNode2DistanceUnit("km");
                        entityNine.setNode2Node3Distance(distance);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setNode2Node3VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));
                        entityNine.setAccuracy(accuracy);
                        list.add(entityNine);
                        //processedRow.add(map.getKey());
                    }
                }
            }
            if(jsonArray.size() != 0){
                for(var ele : jsonArray){
                    var jsonObject = ele.getAsJsonObject();
                    setFailedCount(failedCountMap, 8, allRules, jsonObject);
                }
            }
        }
        else {
            JsonArray distanceAddress = new JsonArray();
            for (Iterator<Map.Entry<Integer, List<Object>>> it = dataList.entrySet().iterator();
                 it.hasNext(); ) {
                // for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Map.Entry<Integer, List<Object>> map = it.next();
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                if (StringUtils.isNotBlank(entityNine.getDestinationCountry()) && entityNine.getDestinationCountry() != "-" && entityNine.getDestinationCountry() != ".." && entityNine.getDestinationCountry() != "..."
                        && StringUtils.isNotBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry() != "-" && entityNine.getSourceCountry() != ".." && entityNine.getSourceCountry() != "...") {
                    Optional<LogHubDistanceData> existingDistanceData =
                            loghubData.getDistanceFromDb(
                                    entityNine.getSourceCountry(), entityNine.getSourceCity(),
                                    String.valueOf(entityNine.getSourceZipcode()), entityNine.getDestinationCountry(),
                                    entityNine.getDestinationCity(), String.valueOf(entityNine.getDestinationZipcode()));
                    if (existingDistanceData.isPresent()) {
                        LogHubDistanceData distanceData = existingDistanceData.get();
                        double distance = distanceData.getDist();
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = distanceData.getBeeline();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = distanceData.getDist();
                        }
                        if (distance == 0D) {
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                            continue;
                        }
                        if ("Air".equalsIgnoreCase(mode)) {
                            // entityNine.setSourceNode2Distance(distance);
                            // entityNine.setSourceNode2DistanceUnit("km");
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                            entityNine.setAccuracy(accuracy);
                        } else {
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setAccuracy(accuracy);
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                        }
                        list.add(entityNine);
                        processedRow.add(map.getKey());
                    }else {
                        JsonObject address = new JsonObject();
                        address.addProperty("senderCountry", entityNine.getSourceCountry());
                        address.addProperty("senderState", "");
                        address.addProperty("senderCity", entityNine.getSourceCity());
                        address.addProperty(
                                "senderPostalCode", String.valueOf(entityNine.getSourceZipcode()));
                        address.addProperty("senderStreet", "");
                        address.addProperty("recipientCountry", entityNine.getDestinationCountry());
                        address.addProperty("recipientState", "");
                        address.addProperty("recipientCity", entityNine.getDestinationCity());
                        address.addProperty(
                                "recipientPostalCode", String.valueOf(entityNine.getDestinationZipcode()));
                        address.addProperty("recipientStreet", "");
                        distanceAddress.add(address);
                    }
                } else {
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                    it.remove();
                }
            }
            if (!distanceAddress.isEmpty()) {
                JsonArray calcualtedDArray = externalApiUtils.getDistance(distanceAddress);
                if (calcualtedDArray != null) {
                    int c = 0;
                    for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                        if (processedRow.contains(map.getKey())) continue;

                        Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                        if (StringUtils.isBlank(entityNine.getSourceCountry())
                                || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                        JsonElement ele = calcualtedDArray.get(c++);
                        JsonObject jsonObject = ele.getAsJsonObject();

                        jsonObject.addProperty("parsedCountry", jsonObject.get("senderCountry").getAsString().trim());
                        jsonObject.addProperty("parsedCity", jsonObject.get("senderCity").getAsString().trim());
                        jsonObject.addProperty("parsedPostalCode", jsonObject.get("senderPostalCode").getAsString().trim());
                        jsonObject.addProperty("parsedStreet", jsonObject.get("senderStreet").getAsString().trim());
                        jsonObject.addProperty("parsedState", jsonObject.get("senderState").getAsString().trim());
                        jsonObject.addProperty("parsedLatitude", jsonObject.get("parsedSenderLatitude").getAsString().trim());
                        jsonObject.addProperty("parsedLongitude", jsonObject.get("parsedSenderLongitude").getAsString().trim());
                        loghubData.saveGeoCodeSenderRecipient(jsonObject);

                        jsonObject.addProperty("parsedCountry", jsonObject.get("recipientCountry").getAsString().trim());
                        jsonObject.addProperty("parsedCity", jsonObject.get("recipientCity").getAsString().trim());
                        jsonObject.addProperty("parsedPostalCode", jsonObject.get("recipientPostalCode").getAsString().trim());
                        jsonObject.addProperty("parsedStreet", jsonObject.get("recipientStreet").getAsString().trim());
                        jsonObject.addProperty("parsedState", jsonObject.get("recipientState").getAsString().trim());
                        jsonObject.addProperty("parsedLatitude", jsonObject.get("parsedRecipientLatitude").getAsString().trim());
                        jsonObject.addProperty("parsedLongitude", jsonObject.get("parsedRecipientLongitude").getAsString().trim());
                        loghubData.saveGeoCodeSenderRecipient(jsonObject);

                        loghubData.saveDistanceData(jsonObject);

                        entityNine.setSourceLatitude((String) jsonObject.get("parsedSenderLatitude").getAsString());
                        entityNine.setSourceLongitude((String) jsonObject.get("parsedSenderLongitude").getAsString());
                        entityNine.setSourceCountry((String) jsonObject.get("senderCountry").getAsString());
                        entityNine.setSourceCity((String) jsonObject.get("senderCity").getAsString());
                        entityNine.setSourceZipcode((String) jsonObject.get("senderPostalCode").getAsString());
                        entityNine.setDestinationLat((String) jsonObject.get("parsedRecipientLatitude").getAsString());
                        entityNine.setDestinationLong((String) jsonObject.get("parsedRecipientLongitude").getAsString());
                        entityNine.setDestinationCountry((String) jsonObject.get("recipientCountry").getAsString());
                        entityNine.setDestinationCity((String) jsonObject.get("recipientCity").getAsString());
                        entityNine.setDestinationZipcode((String) jsonObject.get("recipientPostalCode").getAsString());

                        double distance = 0d;
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = jsonObject.get("beeline").getAsDouble();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = jsonObject.get("dist").getAsDouble();
                        }
                        if (distance <= 0d) {
                            faildCount++;
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                        } else {
                            if ("Air".equalsIgnoreCase(mode)) {
                                entityNine.setSourceNode2Distance(distance);
                                entityNine.setSourceNode2DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            } else {
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            }
                            list.add(entityNine);
                        }
                    }
                }
            }
        }

        log.info("Exit checkforAddress method");
        return list;
    }

    private List<Scope3EntityNine> checkforAddressNew(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        log.info("Enter checkforAddress method");
        boolean geoCodeFailed = false;
        List<Scope3EntityNine> list = new ArrayList<>();
        List<Integer> processedRow = new ArrayList<>();

        List<Scope3EntityNine> entityNineList = new ArrayList<>();
        int faildCount = 0;
        JsonArray jsonArray = new JsonArray();

        if (Constants.MODE_AIR.equalsIgnoreCase(mode)) {
            int c = 0;
            for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                if (StringUtils.isBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry().equals("-") && entityNine.getSourceCountry().equals("..") && entityNine.getSourceCountry().equals("...")) {
                    faildCount++;
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    jsonArray.add(jsonObject);
                    //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                }
                else{
                    double distance = calculateAirDistance(entityNine);
                    if (distance <= 0D) {
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        //setFailedCount(failedCountMap, 6, allRules, jsonObject);
                    } else {
                        // entityNine.setSourceNode2Distance(d);
                        // entityNine.setSourceNode2DistanceUnit("km");
                        entityNine.setNode2Node3Distance(distance);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setNode2Node3VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));
                        entityNine.setAccuracy(accuracy);
                        list.add(entityNine);
                        //processedRow.add(map.getKey());
                    }
                }
            }
            if(jsonArray.size() != 0){
                for(var ele : jsonArray){
                    var jsonObject = ele.getAsJsonObject();
                    setFailedCount(failedCountMap, 8, allRules, jsonObject);
                }
            }
        }
        else {
            JsonArray distanceGeocode = new JsonArray();
            JsonArray distanceAddress = new JsonArray();
            for (Iterator<Map.Entry<Integer, List<Object>>> it = dataList.entrySet().iterator();
                 it.hasNext(); ) {
                // for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Map.Entry<Integer, List<Object>> map = it.next();
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);

                if(StringUtils.isNotBlank(entityNine.getSourceLatitude()) && entityNine.getSourceLatitude() != "-" && entityNine.getSourceLatitude() != ".." && entityNine.getSourceLatitude() != "..." && !entityNine.getSourceLatitude().equals("\"\"\"\"")
                        && StringUtils.isNotBlank(entityNine.getSourceLongitude()) && entityNine.getSourceLongitude() != "-" && entityNine.getSourceLongitude() != ".." && entityNine.getSourceLongitude() != "..." && !entityNine.getSourceLongitude().equals("\"\"\"\"")
                        && StringUtils.isNotBlank(entityNine.getDestinationLat()) && entityNine.getDestinationLat() != "-" && entityNine.getDestinationLat() != ".." && entityNine.getDestinationLat() != "..." && !entityNine.getDestinationLat().equals("\"\"\"\"")
                        && StringUtils.isNotBlank(entityNine.getDestinationLong()) && entityNine.getDestinationLong() != "-" && entityNine.getDestinationLong() != ".." && entityNine.getDestinationLong() != "..." && !entityNine.getDestinationLong().equals("\"\"\"\"")){
                    Optional<LogHubDistanceData> existingDistanceData =
                            loghubData.getDistanceFromDbUsingGeocodes(Double.parseDouble(entityNine.getSourceLatitude()), Double.parseDouble(entityNine.getSourceLongitude()),
                                    Double.parseDouble(entityNine.getDestinationLat()), Double.parseDouble(entityNine.getDestinationLong()));

                    if (existingDistanceData.isPresent()){
                        LogHubDistanceData distanceData = existingDistanceData.get();
                        double distance = distanceData.getDist();
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = distanceData.getBeeline();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = distanceData.getDist();
                        }
                        if (distance == 0D) {
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                            continue;
                        }
                        if ("Air".equalsIgnoreCase(mode)) {
                            // entityNine.setSourceNode2Distance(distance);
                            // entityNine.setSourceNode2DistanceUnit("km");
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                            entityNine.setAccuracy(accuracy);
                        } else {
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setAccuracy(accuracy);
                        }
                        list.add(entityNine);
                        processedRow.add(map.getKey());
                    }
                    else{
                        JsonObject geocode = new JsonObject();
                        geocode.addProperty("senderLocation", " ");
                        geocode.addProperty("senderLatitude", Double.parseDouble(entityNine.getSourceLatitude()));
                        geocode.addProperty("senderLongitude", Double.parseDouble(entityNine.getSourceLongitude()));
                        geocode.addProperty("recipientLocation", " ");
                        geocode.addProperty("recipientLatitude", Double.parseDouble(entityNine.getDestinationLat()));
                        geocode.addProperty("recipientLongitude", Double.parseDouble(entityNine.getDestinationLong()));
                        distanceGeocode.add(geocode);
                    }
                }
                else if (StringUtils.isNotBlank(entityNine.getDestinationCountry()) && entityNine.getDestinationCountry() != "-" && entityNine.getDestinationCountry() != ".." && entityNine.getDestinationCountry() != "..."
                        && StringUtils.isNotBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry() != "-" && entityNine.getSourceCountry() != ".." && entityNine.getSourceCountry() != "...") {
                    Optional<LogHubDistanceData> existingDistanceData =
                            loghubData.getDistanceFromDb(
                                    entityNine.getSourceCountry(), entityNine.getSourceCity(),
                                    String.valueOf(entityNine.getSourceZipcode()), entityNine.getDestinationCountry(),
                                    entityNine.getDestinationCity(), String.valueOf(entityNine.getDestinationZipcode()));
                    if (existingDistanceData.isPresent()) {
                        LogHubDistanceData distanceData = existingDistanceData.get();
                        double distance = distanceData.getDist();
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = distanceData.getBeeline();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = distanceData.getDist();
                        }
                        if (distance == 0D) {
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                            continue;
                        }
                        if ("Air".equalsIgnoreCase(mode)) {
                            // entityNine.setSourceNode2Distance(distance);
                            // entityNine.setSourceNode2DistanceUnit("km");
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                            entityNine.setAccuracy(accuracy);
                        } else {
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setAccuracy(accuracy);
                        }
                        list.add(entityNine);
                        processedRow.add(map.getKey());
                    }else {
                        JsonObject address = new JsonObject();
                        address.addProperty("senderCountry", entityNine.getSourceCountry());
                        address.addProperty("senderState", "");
                        address.addProperty("senderCity", entityNine.getSourceCity());
                        address.addProperty(
                                "senderPostalCode", String.valueOf(entityNine.getSourceZipcode()));
                        address.addProperty("senderStreet", "");
                        address.addProperty("recipientCountry", entityNine.getDestinationCountry());
                        address.addProperty("recipientState", "");
                        address.addProperty("recipientCity", entityNine.getDestinationCity());
                        address.addProperty(
                                "recipientPostalCode", String.valueOf(entityNine.getDestinationZipcode()));
                        address.addProperty("recipientStreet", "");
                        distanceAddress.add(address);
                    }
                } else {
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                    it.remove();
                }
            }
            if(!distanceGeocode.isEmpty()){
                JsonArray calcualtedDArray = externalApiUtils.getReverseDistance(distanceGeocode);
                if (calcualtedDArray != null){
                    int c = 0;
                    for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()){
                        if (processedRow.contains(map.getKey())) continue;

                        Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                        if (StringUtils.isBlank(entityNine.getSourceCountry())
                                || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                        JsonElement ele = calcualtedDArray.get(c++);
                        JsonObject jsonObject = ele.getAsJsonObject();

//                        Optional<LogHubDistanceData> existingDistanceData =
//                                loghubData.getDistanceFromDbUsingGeocodes(Double.parseDouble(entityNine.getSourceLatitude()), Double.parseDouble(entityNine.getSourceLongitude()),
//                                        Double.parseDouble(entityNine.getDestinationLat()), Double.parseDouble(entityNine.getDestinationLong()));
//                        if(!existingDistanceData.isPresent())
                            loghubData.saveReverseDistanceData(jsonObject);

                        double distance = 0d;
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = jsonObject.get("beeline").getAsDouble();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = jsonObject.get("dist").getAsDouble();
                            accuracy = "High";
                            if(distance == 0D){
                                distance = jsonObject.get("beeline").getAsDouble();
                                accuracy = "Medium";
                            }
                        }
                        if (distance <= 0d) {
                            faildCount++;
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                        } else {
                            if ("Air".equalsIgnoreCase(mode)) {
                                entityNine.setSourceNode2Distance(distance);
                                entityNine.setSourceNode2DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            } else {
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            }
                            list.add(entityNine);
                        }
                    }
                }
            }
            if (!distanceAddress.isEmpty()) {
                JsonArray calcualtedDArray = externalApiUtils.getDistance(distanceAddress);
                if (calcualtedDArray != null) {
                    int c = 0;
                    for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                        if (processedRow.contains(map.getKey())) continue;

                        Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                        if (StringUtils.isBlank(entityNine.getSourceCountry())
                                || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                        JsonElement ele = calcualtedDArray.get(c++);
                        JsonObject jsonObject = ele.getAsJsonObject();

                        jsonObject.addProperty("parsedCountry", jsonObject.get("senderCountry").getAsString().trim());
                        jsonObject.addProperty("parsedCity", jsonObject.get("senderCity").getAsString().trim());
                        jsonObject.addProperty("parsedPostalCode", jsonObject.get("senderPostalCode").getAsString().trim());
                        jsonObject.addProperty("parsedStreet", jsonObject.get("senderStreet").getAsString().trim());
                        jsonObject.addProperty("parsedState", jsonObject.get("senderState").getAsString().trim());
                        jsonObject.addProperty("parsedLatitude", jsonObject.get("parsedSenderLatitude").getAsString().trim());
                        jsonObject.addProperty("parsedLongitude", jsonObject.get("parsedSenderLongitude").getAsString().trim());
                        loghubData.saveGeoCodeSenderRecipient(jsonObject);

                        jsonObject.addProperty("parsedCountry", jsonObject.get("recipientCountry").getAsString().trim());
                        jsonObject.addProperty("parsedCity", jsonObject.get("recipientCity").getAsString().trim());
                        jsonObject.addProperty("parsedPostalCode", jsonObject.get("recipientPostalCode").getAsString().trim());
                        jsonObject.addProperty("parsedStreet", jsonObject.get("recipientStreet").getAsString().trim());
                        jsonObject.addProperty("parsedState", jsonObject.get("recipientState").getAsString().trim());
                        jsonObject.addProperty("parsedLatitude", jsonObject.get("parsedRecipientLatitude").getAsString().trim());
                        jsonObject.addProperty("parsedLongitude", jsonObject.get("parsedRecipientLongitude").getAsString().trim());
                        loghubData.saveGeoCodeSenderRecipient(jsonObject);

                        loghubData.saveDistanceData(jsonObject);

                        entityNine.setSourceLatitude((String) jsonObject.get("parsedSenderLatitude").getAsString());
                        entityNine.setSourceLongitude((String) jsonObject.get("parsedSenderLongitude").getAsString());
                        entityNine.setSourceCountry((String) jsonObject.get("senderCountry").getAsString());
                        entityNine.setSourceCity((String) jsonObject.get("senderCity").getAsString());
                        entityNine.setSourceZipcode((String) jsonObject.get("senderPostalCode").getAsString());
                        entityNine.setDestinationLat((String) jsonObject.get("parsedRecipientLatitude").getAsString());
                        entityNine.setDestinationLong((String) jsonObject.get("parsedRecipientLongitude").getAsString());
                        entityNine.setDestinationCountry((String) jsonObject.get("recipientCountry").getAsString());
                        entityNine.setDestinationCity((String) jsonObject.get("recipientCity").getAsString());
                        entityNine.setDestinationZipcode((String) jsonObject.get("recipientPostalCode").getAsString());

                        double distance = 0d;
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = jsonObject.get("beeline").getAsDouble();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = jsonObject.get("dist").getAsDouble();
                        }
                        if (distance <= 0d) {
                            faildCount++;
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                        } else {
                            if ("Air".equalsIgnoreCase(mode)) {
                                entityNine.setSourceNode2Distance(distance);
                                entityNine.setSourceNode2DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            } else {
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            }
                            list.add(entityNine);
                        }
                    }
                }
            }
        }

        log.info("Exit checkforAddress method");
        return list;
    }

    private List<Scope3EntityNine> checkforAddress2(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        Map<Integer, Map<String, Object>> mapToProcess = new HashMap<>();
        log.info("Enter checkforAddress method");
        boolean geoCodeFailed = false;
        List<Scope3EntityNine> list = new ArrayList<>();
        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
            int counter = map.getKey();
            if (entityNine.isGeoCodeNotFound() && StringUtils.isNotBlank(entityNine.getSourceCountry())) {
                Map<String, Object> m = new HashMap<>();
                m.put("s", entityNine);
                mapToProcess.put(counter, m);
            }
            if (entityNine.isDGeoCodeNotFound()
                    && StringUtils.isNotBlank(entityNine.getDestinationCountry())) {
                Map<String, Object> md = new HashMap<>();
                md.put("d", entityNine);
                mapToProcess.put(counter, md);
            }
        }

        List<Map<String, Object>> addresses = new ArrayList<>();
        for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
            Map<String, Object> v = mp.getValue();
            if (v.containsKey("s")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getSourceCountry()));
                address.put("postalCode", String.valueOf(entityNine.getSourceZipcode()));
                address.put("city", String.valueOf(entityNine.getSourceCity()));
                addresses.add(address);
            }
            if (v.containsKey("d")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getDestinationCountry()));
                address.put("postalCode", String.valueOf(entityNine.getDestinationZipcode()));
                address.put("city", String.valueOf(entityNine.getDestinationCity()));
                addresses.add(address);
            }
        }
        if (addresses != null && !addresses.isEmpty()) {
            JsonObject geoCodingResponse = externalApiUtils.getGeoCodingDetail(addresses);
            if (geoCodingResponse != null) {
                JsonArray getGeoCode = geoCodingResponse.get("geocodes").getAsJsonArray();
                Map<Integer, Map<String, Object>> geoCodes = new HashMap<>();
                if (getGeoCode.size() > 0) {
                    int c = 0;
                    for (JsonElement element : getGeoCode) {
                        JsonObject obj = element.getAsJsonObject();
                        Scope3EntityNine entityNine = (Scope3EntityNine) dataList.get(c).get(0);
//                        loghubData.saveGeoCode(obj);
                        Map<String, Object> g = new HashMap<>();
                        g.put("lat", obj.get("parsedLatitude").getAsString().trim());
                        g.put("lng", obj.get("parsedLongitude").getAsString().trim());
                        g.put("country", obj.get("parsedCountry").getAsString().trim());
                        g.put("city", obj.get("parsedCity").getAsString().trim());
                        g.put("postcode", obj.get("postalCode").getAsString().trim());

                        if(obj.get("parsedCountry").getAsString().isEmpty() || obj.get("parsedCountry").getAsString()==null){
                            obj.addProperty("parsedCountry", obj.get("country").getAsString().trim());
                        }
                        if(obj.get("parsedCity").getAsString().isEmpty() || obj.get("parsedCity").getAsString()==null){
                            obj.addProperty("parsedCity", obj.get("city").getAsString().trim());
                        }
                        if(obj.get("parsedPostalCode").getAsString().isEmpty() || obj.get("parsedPostalCode").getAsString()==null){
                            obj.addProperty("parsedPostalCode", obj.get("postalCode").getAsString().trim());
                        }
                        loghubData.saveGeoCode(obj);

                        geoCodes.put(c, g);
                        c++;
                    }
                    int cn = 0;
                    for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
                        Map<String, Object> v = mp.getValue();
                        if (v.containsKey("s")) {
                            Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            entityNine.setSourceLatitude((String) gMap.get("lat"));
                            entityNine.setSourceLongitude((String) gMap.get("lng"));
                            entityNine.setSourceCountry((String) gMap.get("country"));
                            entityNine.setSourceCity((String) gMap.get("city"));
                            entityNine.setSourceZipcode((String) gMap.get("postCode"));
                            cn++;
                        }
                        if (v.containsKey("d")) {
                            Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            entityNine.setDestinationLat((String) gMap.get("lat"));
                            entityNine.setDestinationLong((String) gMap.get("lng"));
                            entityNine.setDestinationCountry((String) gMap.get("country"));
                            entityNine.setDestinationCity((String) gMap.get("city"));
                            entityNine.setDestinationZipcode((String) gMap.get("postCode"));
                            cn++;
                        }
                    }
                }
            } else {
                geoCodeFailed = true;
            }
        }

        List<Integer> processedRow = new ArrayList<>();
        if (!geoCodeFailed) {
            List<Scope3EntityNine> entityNineList = new ArrayList<>();
            int faildCount = 0;
            JsonArray jsonArray = new JsonArray();

            if (Constants.MODE_AIR.equalsIgnoreCase(mode)) {
                int c = 0;
                for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                    Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                    if (StringUtils.isBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry().equals("-") && entityNine.getSourceCountry().equals("..") && entityNine.getSourceCountry().equals("...")) {
                        faildCount++;
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        jsonArray.add(jsonObject);
                        //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                    }
                    else{
                        double distance = calculateAirDistance(entityNine);
                        if (distance <= 0D) {
                            JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject);
                        } else {
                            // entityNine.setSourceNode2Distance(d);
                            // entityNine.setSourceNode2DistanceUnit("km");
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                            entityNine.setAccuracy(accuracy);
                            list.add(entityNine);
                            //processedRow.add(map.getKey());
                        }
                    }
                }
                if(jsonArray.size() != 0){
                    for(var ele : jsonArray){
                        var jsonObject = ele.getAsJsonObject();
                        setFailedCount(failedCountMap, 8, allRules, jsonObject);
                    }
                }
            }
            else {
                JsonArray distanceAddress = new JsonArray();
                for (Iterator<Map.Entry<Integer, List<Object>>> it = dataList.entrySet().iterator();
                     it.hasNext(); ) {
                    // for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                    Map.Entry<Integer, List<Object>> map = it.next();
                    Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                    if (StringUtils.isNotBlank(entityNine.getDestinationCountry()) && entityNine.getDestinationCountry() != "-" && entityNine.getDestinationCountry() != ".." && entityNine.getDestinationCountry() != "..."
                            && StringUtils.isNotBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry() != "-" && entityNine.getSourceCountry() != ".." && entityNine.getSourceCountry() != "...") {
                        Optional<LogHubDistanceData> existingDistanceData =
                                loghubData.getDistanceFromDb(
                                        entityNine.getSourceCountry(), entityNine.getSourceCity(),
                                        String.valueOf(entityNine.getSourceZipcode()), entityNine.getDestinationCountry(),
                                        entityNine.getDestinationCity(), String.valueOf(entityNine.getDestinationZipcode()));
                        if (existingDistanceData.isPresent()) {
                            LogHubDistanceData distanceData = existingDistanceData.get();
                            double distance = distanceData.getDist();
                            if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                                distance = distanceData.getBeeline();
                            } else if (mode.equalsIgnoreCase("Road")) {
                                distance = distanceData.getDist();
                            }
                            if (distance == 0D) {
                                JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                                //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                                continue;
                            }
                            if ("Air".equalsIgnoreCase(mode)) {
                                // entityNine.setSourceNode2Distance(distance);
                                // entityNine.setSourceNode2DistanceUnit("km");
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setNode2Node3VehicleDistanceType(
                                        getVehicleDistanceType(
                                                entityNine.getSourceCountry(),
                                                entityNine.getDestinationCountry(),
                                                distance));
                                entityNine.setAccuracy(accuracy);
                            } else {
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            }
                            list.add(entityNine);
                            processedRow.add(map.getKey());
                        }else {
                            JsonObject address = new JsonObject();
                            address.addProperty("senderCountry", entityNine.getSourceCountry());
                            address.addProperty("senderState", "");
                            address.addProperty("senderCity", entityNine.getSourceCity());
                            address.addProperty(
                                    "senderPostalCode", String.valueOf(entityNine.getSourceZipcode()));
                            address.addProperty("senderStreet", "");
                            address.addProperty("recipientCountry", entityNine.getDestinationCountry());
                            address.addProperty("recipientState", "");
                            address.addProperty("recipientCity", entityNine.getDestinationCity());
                            address.addProperty(
                                    "recipientPostalCode", String.valueOf(entityNine.getDestinationZipcode()));
                            address.addProperty("recipientStreet", "");
                            distanceAddress.add(address);
                        }
                    } else {
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                        it.remove();
                    }
                }
                if (!distanceAddress.isEmpty()) {
                    JsonArray calcualtedDArray = externalApiUtils.getDistance(distanceAddress);
                    if (calcualtedDArray != null) {
                        int c = 0;
                        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                            if (processedRow.contains(map.getKey())) continue;

                            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                            if (StringUtils.isBlank(entityNine.getSourceCountry())
                                    || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                            JsonElement ele = calcualtedDArray.get(c++);
                            JsonObject jsonObject = ele.getAsJsonObject();
                            loghubData.saveDistanceData(jsonObject);
                            double distance = 0d;
                            if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                                distance = jsonObject.get("beeline").getAsDouble();
                            } else if (mode.equalsIgnoreCase("Road")) {
                                distance = jsonObject.get("dist").getAsDouble();
                            }
                            if (distance <= 0d) {
                                faildCount++;
                                JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                                //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                            } else {
                                if ("Air".equalsIgnoreCase(mode)) {
                                    entityNine.setSourceNode2Distance(distance);
                                    entityNine.setSourceNode2DistanceUnit("km");
                                    entityNine.setAccuracy(accuracy);
                                } else {
                                    entityNine.setNode2Node3Distance(distance);
                                    entityNine.setNode2Node3DistanceUnit("km");
                                    entityNine.setAccuracy(accuracy);
                                }
                                list.add(entityNine);
                            }
                        }
                    }
                }
            }
        } else {
            // TODO need to chk
        }
        log.info("Exit checkforAddress method");
        return list;
    }

    private List<Scope3EntityNine> retryCheckforAddress(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException{
        log.info("Enter retryCheckforAddress method");
        boolean geoCodeFailed = false;
        List<Scope3EntityNine> list = new ArrayList<>();

        List<Integer> processedRow = new ArrayList<>();
        List<Scope3EntityNine> entityNineList = new ArrayList<>();
        int faildCount = 0;

        if (Constants.MODE_AIR.equalsIgnoreCase(mode)) {
            int c = 0;
            for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                if (StringUtils.isBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry().equals("-") && entityNine.getSourceCountry().equals("..") && entityNine.getSourceCountry().equals("...")) {
                    faildCount++;
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    setFailedCount(failedCountMap, 5, allRules, jsonObject);
                }
                else{
                    double distance = calculateAirDistance(entityNine);
                    if (distance <= 0D) {
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        //setFailedCount(failedCountMap, 6, allRules, jsonObject);
                    } else {
                        // entityNine.setSourceNode2Distance(d);
                        // entityNine.setSourceNode2DistanceUnit("km");
                        entityNine.setNode2Node3Distance(distance);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setNode2Node3VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));
                        entityNine.setAccuracy(accuracy);
                        list.add(entityNine);
                        //processedRow.add(map.getKey());
                    }
                }
            }
        } else {
            JsonArray distanceAddress = new JsonArray();
            for (Iterator<Map.Entry<Integer, List<Object>>> it = dataList.entrySet().iterator();
                 it.hasNext(); ) {
                // for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Map.Entry<Integer, List<Object>> map = it.next();
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                if (StringUtils.isNotBlank(entityNine.getDestinationCountry()) && entityNine.getDestinationCountry() != "-" && entityNine.getDestinationCountry() != ".." && entityNine.getDestinationCountry() != "..."
                        && StringUtils.isNotBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry() != "-" && entityNine.getSourceCountry() != ".." && entityNine.getSourceCountry() != "...") {
                    Optional<LogHubDistanceData> existingDistanceData =
                            loghubData.getDistanceFromDb(
                                    entityNine.getSourceCountry(), entityNine.getSourceCity(),
                                    String.valueOf(entityNine.getSourceZipcode()), entityNine.getDestinationCountry(),
                                    entityNine.getDestinationCity(), String.valueOf(entityNine.getDestinationZipcode()));
                    if (existingDistanceData.isPresent()) {
                        LogHubDistanceData distanceData = existingDistanceData.get();
                        double distance = distanceData.getDist();
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = distanceData.getBeeline();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = distanceData.getDist();
                        }
                        if (distance == 0D) {
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                            continue;
                        }
                        if ("Air".equalsIgnoreCase(mode)) {
                            // entityNine.setSourceNode2Distance(distance);
                            // entityNine.setSourceNode2DistanceUnit("km");
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                            entityNine.setAccuracy(accuracy);
                        } else {
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setAccuracy(accuracy);
                        }
                        list.add(entityNine);
                        processedRow.add(map.getKey());
                    } else {
                        JsonObject address = new JsonObject();
                        address.addProperty("senderCountry", entityNine.getSourceCountry());
                        address.addProperty("senderState", "");
                        address.addProperty("senderCity", entityNine.getSourceCity());
                        address.addProperty(
                                "senderPostalCode", String.valueOf(entityNine.getSourceZipcode()));
                        address.addProperty("senderStreet", "");
                        address.addProperty("recipientCountry", entityNine.getDestinationCountry());
                        address.addProperty("recipientState", "");
                        address.addProperty("recipientCity", entityNine.getDestinationCity());
                        address.addProperty(
                                "recipientPostalCode", String.valueOf(entityNine.getDestinationZipcode()));
                        address.addProperty("recipientStreet", "");
                        distanceAddress.add(address);
                    }
                } else {
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    setFailedCount(failedCountMap, 5, allRules, jsonObject);
                    it.remove();
                }
            }
            if (!distanceAddress.isEmpty()) {
                JsonArray calcualtedDArray = externalApiUtils.getDistance(distanceAddress);
                if (calcualtedDArray != null) {
                    int c = 0;
                    for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                        if (processedRow.contains(map.getKey())) continue;

                        Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                        if (StringUtils.isBlank(entityNine.getSourceCountry())
                                || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                        JsonElement ele = calcualtedDArray.get(c++);
                        JsonObject jsonObject = ele.getAsJsonObject();

                        jsonObject.addProperty("parsedCountry", jsonObject.get("senderCountry").getAsString().trim());
                        jsonObject.addProperty("parsedCity", jsonObject.get("senderCity").getAsString().trim());
                        jsonObject.addProperty("parsedPostalCode", jsonObject.get("senderPostalCode").getAsString().trim());
                        jsonObject.addProperty("parsedStreet", jsonObject.get("senderStreet").getAsString().trim());
                        jsonObject.addProperty("parsedState", jsonObject.get("senderState").getAsString().trim());
                        jsonObject.addProperty("parsedLatitude", jsonObject.get("parsedSenderLatitude").getAsString().trim());
                        jsonObject.addProperty("parsedLongitude", jsonObject.get("parsedSenderLongitude").getAsString().trim());
                        loghubData.saveGeoCodeSenderRecipient(jsonObject);

                        jsonObject.addProperty("parsedCountry", jsonObject.get("recipientCountry").getAsString().trim());
                        jsonObject.addProperty("parsedCity", jsonObject.get("recipientCity").getAsString().trim());
                        jsonObject.addProperty("parsedPostalCode", jsonObject.get("recipientPostalCode").getAsString().trim());
                        jsonObject.addProperty("parsedStreet", jsonObject.get("recipientStreet").getAsString().trim());
                        jsonObject.addProperty("parsedState", jsonObject.get("recipientState").getAsString().trim());
                        jsonObject.addProperty("parsedLatitude", jsonObject.get("parsedRecipientLatitude").getAsString().trim());
                        jsonObject.addProperty("parsedLongitude", jsonObject.get("parsedRecipientLongitude").getAsString().trim());
                        loghubData.saveGeoCodeSenderRecipient(jsonObject);

                        loghubData.saveDistanceData(jsonObject);

                        entityNine.setSourceLatitude((String) jsonObject.get("parsedSenderLatitude").getAsString());
                        entityNine.setSourceLongitude((String) jsonObject.get("parsedSenderLongitude").getAsString());
                        entityNine.setSourceCountry((String) jsonObject.get("senderCountry").getAsString());
                        entityNine.setSourceCity((String) jsonObject.get("senderCity").getAsString());
                        entityNine.setSourceZipcode((String) jsonObject.get("senderPostalCode").getAsString());
                        entityNine.setDestinationLat((String) jsonObject.get("parsedRecipientLatitude").getAsString());
                        entityNine.setDestinationLong((String) jsonObject.get("parsedRecipientLongitude").getAsString());
                        entityNine.setDestinationCountry((String) jsonObject.get("recipientCountry").getAsString());
                        entityNine.setDestinationCity((String) jsonObject.get("recipientCity").getAsString());
                        entityNine.setDestinationZipcode((String) jsonObject.get("recipientPostalCode").getAsString());

                        double distance = 0d;
                        if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                            distance = jsonObject.get("beeline").getAsDouble();
                        } else if (mode.equalsIgnoreCase("Road")) {
                            distance = jsonObject.get("dist").getAsDouble();
                        }
                        if (distance <= 0d) {
                            faildCount++;
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                        } else {
                            if ("Air".equalsIgnoreCase(mode)) {
                                entityNine.setSourceNode2Distance(distance);
                                entityNine.setSourceNode2DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            } else {
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            }
                            list.add(entityNine);
                        }
                    }
                }
            }
        }
        log.info("Exit retryCheckforAddress method");
        return list;
    }

    private List<Scope3EntityNine> retryCheckforAddress2(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        Map<Integer, Map<String, Object>> mapToProcess = new HashMap<>();
        log.info("Enter retryCheckforAddress method");
        boolean geoCodeFailed = false;
        List<Scope3EntityNine> list = new ArrayList<>();
        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
            int counter = map.getKey();
            if (entityNine.isGeoCodeNotFound() && StringUtils.isNotBlank(entityNine.getSourceCountry())) {
                Map<String, Object> m = new HashMap<>();
                m.put("s", entityNine);
                mapToProcess.put(counter, m);
            }
            if (entityNine.isDGeoCodeNotFound()
                    && StringUtils.isNotBlank(entityNine.getDestinationCountry())) {
                Map<String, Object> md = new HashMap<>();
                md.put("d", entityNine);
                mapToProcess.put(counter, md);
            }
        }


        //geoCodeFailed = true;
        List<Map<String, Object>> retryAddresses = new ArrayList<>();
        for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
            Map<String, Object> v = mp.getValue();
            if (v.containsKey("s")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getSourceCountry()));
                //address.put("postalCode", String.valueOf(entityNine.getSourceZipcode()));
                address.put("city", String.valueOf(entityNine.getSourceCity()));
                retryAddresses.add(address);
            }
            if (v.containsKey("d")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getDestinationCountry()));
                //address.put("postalCode", String.valueOf(entityNine.getDestinationZipcode()));
                address.put("city", String.valueOf(entityNine.getDestinationCity()));
                retryAddresses.add(address);
            }
        }
        if (retryAddresses != null && !retryAddresses.isEmpty()) {
            JsonObject geoCodingResponse = externalApiUtils.getGeoCodingDetail(retryAddresses);
            if (geoCodingResponse != null) {
                JsonArray getGeoCode = geoCodingResponse.get("geocodes").getAsJsonArray();
                Map<Integer, Map<String, Object>> geoCodes = new HashMap<>();
                if (getGeoCode.size() > 0) {
                    int c = 0;
                    for (JsonElement element : getGeoCode) {
                        JsonObject obj = element.getAsJsonObject();
                        Scope3EntityNine entityNine = (Scope3EntityNine) dataList.get(c).get(0);
                        //                        loghubData.saveGeoCode(obj);
                        Map<String, Object> g = new HashMap<>();
                        g.put("lat", obj.get("parsedLatitude").getAsString().trim());
                        g.put("lng", obj.get("parsedLongitude").getAsString().trim());
                        g.put("country", obj.get("parsedCountry").getAsString().trim());
                        g.put("city", obj.get("parsedCity").getAsString().trim());
                        g.put("postcode", obj.get("postalCode").getAsString().trim());

                        if (obj.get("parsedCountry").getAsString().isEmpty() || obj.get("parsedCountry").getAsString() == null) {
                            obj.addProperty("parsedCountry", obj.get("country").getAsString().trim());
                        }
                        if (obj.get("parsedCity").getAsString().isEmpty() || obj.get("parsedCity").getAsString() == null) {
                            obj.addProperty("parsedCity", obj.get("city").getAsString().trim());
                        }
                        if (obj.get("parsedPostalCode").getAsString().isEmpty() || obj.get("parsedPostalCode").getAsString() == null) {
                            obj.addProperty("parsedPostalCode", obj.get("postalCode").getAsString().trim());
                        }
                        loghubData.saveGeoCode(obj);

                        geoCodes.put(c, g);
                        c++;
                    }
                    int cn = 0;
                    for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
                        Map<String, Object> v = mp.getValue();
                        if (v.containsKey("s")) {
                            Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            entityNine.setSourceLatitude((String) gMap.get("lat"));
                            entityNine.setSourceLongitude((String) gMap.get("lng"));
                            entityNine.setSourceCountry((String) gMap.get("country"));
                            entityNine.setSourceCity((String) gMap.get("city"));
                            entityNine.setSourceZipcode((String) gMap.get("postCode"));
                            cn++;
                        }
                        if (v.containsKey("d")) {
                            Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            entityNine.setDestinationLat((String) gMap.get("lat"));
                            entityNine.setDestinationLong((String) gMap.get("lng"));
                            entityNine.setDestinationCountry((String) gMap.get("country"));
                            entityNine.setDestinationCity((String) gMap.get("city"));
                            entityNine.setDestinationZipcode((String) gMap.get("postCode"));
                            cn++;
                        }
                    }
                }
            }
            else{
                geoCodeFailed = true;
            }
        }



        List<Integer> processedRow = new ArrayList<>();
        if (!geoCodeFailed) {
            List<Scope3EntityNine> entityNineList = new ArrayList<>();
            int faildCount = 0;

            if (Constants.MODE_AIR.equalsIgnoreCase(mode)) {
                int c = 0;
                for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                    Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                    if (StringUtils.isBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry().equals("-") && entityNine.getSourceCountry().equals("..") && entityNine.getSourceCountry().equals("...")) {
                        faildCount++;
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        setFailedCount(failedCountMap, 5, allRules, jsonObject);
                    }
                    else{
                        double distance = calculateAirDistance(entityNine);
                        if (distance <= 0D) {
                            JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject);
                        } else {
                            // entityNine.setSourceNode2Distance(d);
                            // entityNine.setSourceNode2DistanceUnit("km");
                            entityNine.setNode2Node3Distance(distance);
                            entityNine.setNode2Node3DistanceUnit("km");
                            entityNine.setNode2Node3VehicleDistanceType(
                                    getVehicleDistanceType(
                                            entityNine.getSourceCountry(),
                                            entityNine.getDestinationCountry(),
                                            distance));
                            entityNine.setAccuracy(accuracy);
                            list.add(entityNine);
                            //processedRow.add(map.getKey());
                        }
                    }
                }
            } else {
                JsonArray distanceAddress = new JsonArray();
                for (Iterator<Map.Entry<Integer, List<Object>>> it = dataList.entrySet().iterator();
                     it.hasNext(); ) {
                    // for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                    Map.Entry<Integer, List<Object>> map = it.next();
                    Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                    if (StringUtils.isNotBlank(entityNine.getDestinationCountry()) && entityNine.getDestinationCountry() != "-" && entityNine.getDestinationCountry() != ".." && entityNine.getDestinationCountry() != "..."
                            && StringUtils.isNotBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry() != "-" && entityNine.getSourceCountry() != ".." && entityNine.getSourceCountry() != "...") {
                        Optional<LogHubDistanceData> existingDistanceData =
                                loghubData.getDistanceFromDb(
                                        entityNine.getSourceCountry(), entityNine.getSourceCity(),
                                        String.valueOf(entityNine.getSourceZipcode()), entityNine.getDestinationCountry(),
                                        entityNine.getDestinationCity(), String.valueOf(entityNine.getDestinationZipcode()));
                        if (existingDistanceData.isPresent()) {
                            LogHubDistanceData distanceData = existingDistanceData.get();
                            double distance = distanceData.getDist();
                            if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                                distance = distanceData.getBeeline();
                            } else if (mode.equalsIgnoreCase("Road")) {
                                distance = distanceData.getDist();
                            }
                            if (distance == 0D) {
                                JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                                setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                                continue;
                            }
                            if ("Air".equalsIgnoreCase(mode)) {
                                // entityNine.setSourceNode2Distance(distance);
                                // entityNine.setSourceNode2DistanceUnit("km");
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setNode2Node3VehicleDistanceType(
                                        getVehicleDistanceType(
                                                entityNine.getSourceCountry(),
                                                entityNine.getDestinationCountry(),
                                                distance));
                                entityNine.setAccuracy(accuracy);
                            } else {
                                entityNine.setNode2Node3Distance(distance);
                                entityNine.setNode2Node3DistanceUnit("km");
                                entityNine.setAccuracy(accuracy);
                            }
                            list.add(entityNine);
                            processedRow.add(map.getKey());
                        } else {
                            JsonObject address = new JsonObject();
                            address.addProperty("senderCountry", entityNine.getSourceCountry());
                            address.addProperty("senderState", "");
                            address.addProperty("senderCity", entityNine.getSourceCity());
                            address.addProperty(
                                    "senderPostalCode", String.valueOf(entityNine.getSourceZipcode()));
                            address.addProperty("senderStreet", "");
                            address.addProperty("recipientCountry", entityNine.getDestinationCountry());
                            address.addProperty("recipientState", "");
                            address.addProperty("recipientCity", entityNine.getDestinationCity());
                            address.addProperty(
                                    "recipientPostalCode", String.valueOf(entityNine.getDestinationZipcode()));
                            address.addProperty("recipientStreet", "");
                            distanceAddress.add(address);
                        }
                    } else {
                        JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                        setFailedCount(failedCountMap, 5, allRules, jsonObject);
                        it.remove();
                    }
                }
                if (!distanceAddress.isEmpty()) {
                    JsonArray calcualtedDArray = externalApiUtils.getDistance(distanceAddress);
                    if (calcualtedDArray != null) {
                        int c = 0;
                        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                            if (processedRow.contains(map.getKey())) continue;

                            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                            if (StringUtils.isBlank(entityNine.getSourceCountry())
                                    || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                            JsonElement ele = calcualtedDArray.get(c++);
                            JsonObject jsonObject = ele.getAsJsonObject();
                            loghubData.saveDistanceData(jsonObject);
                            double distance = 0d;
                            if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                                distance = jsonObject.get("beeline").getAsDouble();
                            } else if (mode.equalsIgnoreCase("Road")) {
                                distance = jsonObject.get("dist").getAsDouble();
                            }
                            if (distance <= 0d) {
                                faildCount++;
                                JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                                setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                            } else {
                                if ("Air".equalsIgnoreCase(mode)) {
                                    entityNine.setSourceNode2Distance(distance);
                                    entityNine.setSourceNode2DistanceUnit("km");
                                } else {
                                    entityNine.setNode2Node3Distance(distance);
                                    entityNine.setNode2Node3DistanceUnit("km");
                                }
                                entityNine.setAccuracy(accuracy);
                                list.add(entityNine);
                            }
                        }
                    }
                }
            }
        } else {
            // TODO need to chk
        }
        log.info("Exit retryCheckforAddress method");
        return list;
    }

    private void processRecord(String mode, Sheet sheet, List<Scope3EntityNine> records) {

        if ("Air-Ocean".equalsIgnoreCase(mode)
                || "Air".equalsIgnoreCase(mode)
                || "Ocean".equalsIgnoreCase(mode)
                || "Sea".equalsIgnoreCase(mode)) {
            int rowIndex = 1;
            for (Scope3EntityNine entityNine : records) {
                DMLUtils.createRowForAirOcean(sheet, rowIndex++, entityNine);
            }

        } else if ("Road".equalsIgnoreCase(mode)) {
            int rowIndex = 1;
            for (Scope3EntityNine entityNine : records) {
                DMLUtils.createRowForRoad(sheet, rowIndex++, entityNine);
            }
        }
    }

    public JsonObject calculateSeaDistance(String startPort, String endPort, String baseUrl2) {
        log.info("Enter calculateSeaDistance method");
        //double distance = 0D;
        JsonObject result = null;
        String apiUrl = baseUrl2 + "/api/sea-distance/";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        UriComponents uriComponents =
                UriComponentsBuilder.fromHttpUrl(apiUrl)
                        .queryParam("type", "code")
                        .queryParam("start_port_code", startPort)
                        .queryParam("end_port_code", endPort)
                        .build();
        String uri = uriComponents.toUriString();
        // RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = null;
        JsonObject jsonObject = null;
        try {
            //Code to disable SSL cert verification
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
            requestFactory.setHttpClient(httpClient);
            RestTemplate r1 = new RestTemplate(requestFactory);

            response =
                    r1.exchange(uri, HttpMethod.GET, new HttpEntity<>(headers), String.class);
            Gson gson = new Gson();
            result = gson.fromJson(response.getBody(), JsonObject.class);
            /*JsonObject jsonResult = jsonObject.get("result").getAsJsonObject();
            if (jsonResult.get("data") != null) {
                JsonArray responseData = jsonResult.get("data").getAsJsonArray();
                for (JsonElement element : responseData) {
                    JsonObject distanceObject = element.getAsJsonObject();
                    Double distance1 = distanceObject.get("distance_via_1").getAsDouble();
                    distance = nauticalMilesToKm(distance1);
                }
            }*/
        } catch (Exception e) {
            System.out.println(e);
        }
        log.info("Exit calculateSeaDistance method");
        return result;
    }

    public Double calculateAirDistance(Scope3EntityNine scope3EntityNine){

        String startPort = scope3EntityNine.getNode2Name();
        String endPort = scope3EntityNine.getNode3Name();
        double lat1 = 0D, lat2 = 0D, lon1 = 0D, lon2 = 0D;

        List<AirportGeocodeData> airportDistance = airportGeocodeDataRepository.getGeocodes(startPort, endPort);
        if(airportDistance.size() == 2){
            if(airportDistance.get(0).getIataCode().equals(startPort)){
                lat1 = Double.valueOf(airportDistance.get(0).getLatitude());
                lon1 = Double.valueOf(airportDistance.get(0).getLongitude());
            }else{
                lat2 = Double.valueOf(airportDistance.get(1).getLatitude());
                lon2 = Double.valueOf(airportDistance.get(1).getLongitude());
            }

            if(airportDistance.get(1).getIataCode().equals(endPort)){
                lat2 = Double.valueOf(airportDistance.get(1).getLatitude());
                lon2 = Double.valueOf(airportDistance.get(1).getLongitude());
            }else{
                lat1 = Double.valueOf(airportDistance.get(0).getLatitude());
                lon1 = Double.valueOf(airportDistance.get(0).getLongitude());
            }
        }else{
            return  0D;
        }

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        // convert to radians
        lat1 = Math.toRadians(lat1);
        lat2 = Math.toRadians(lat2);

        // apply formula
        double a = Math.pow(Math.sin(dLat / 2), 2) +
                Math.pow(Math.sin(dLon / 2), 2) *
                        Math.cos(lat1) *
                        Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));
        return rad * c;
    }

    public Double calculateAirDistance(Scope3EntityNine entityNine, JsonObject jsonObject, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules){

        String startPort = entityNine.getNode2Name();
        String endPort = entityNine.getNode3Name();
        double lat1 = 0D, lat2 = 0D, lon1 = 0D, lon2 = 0D;

        List<AirportGeocodeData> airportDistance = airportGeocodeDataRepository.getGeocodes(startPort, endPort);
        if(airportDistance.size() == 2){
            if(airportDistance.get(0).getIataCode().equals(startPort)){
                lat1 = Double.valueOf(airportDistance.get(0).getLatitude());
                lon1 = Double.valueOf(airportDistance.get(0).getLongitude());
            }else{
                lat2 = Double.valueOf(airportDistance.get(1).getLatitude());
                lon2 = Double.valueOf(airportDistance.get(1).getLongitude());
            }

            if(airportDistance.get(1).getIataCode().equals(endPort)){
                lat2 = Double.valueOf(airportDistance.get(1).getLatitude());
                lon2 = Double.valueOf(airportDistance.get(1).getLongitude());
            }else{
                lat1 = Double.valueOf(airportDistance.get(0).getLatitude());
                lon1 = Double.valueOf(airportDistance.get(0).getLongitude());
            }
        }else{
            setFailedCount(failedCountMap, 8, allRules, jsonObject);
        }

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        // convert to radians
        lat1 = Math.toRadians(lat1);
        lat2 = Math.toRadians(lat2);

        // apply formula
        double a = Math.pow(Math.sin(dLat / 2), 2) +
                Math.pow(Math.sin(dLon / 2), 2) *
                        Math.cos(lat1) *
                        Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));
        return rad * c;
    }

    public Double calculateOceanDistance(Scope3EntityNine scope3EntityNine){
        String startPort = scope3EntityNine.getNode2Name();
        String endPort = scope3EntityNine.getNode3Name();

        Optional<SeaportDistanceData> seaportDistance = seaportDistanceDataRepository.findByStartPortCodeAndEndPortCode(startPort, endPort);
        if(seaportDistance.isPresent()){
            double distance = Double.valueOf(seaportDistance.get().getDistance());
            return distance;
        }
        return 0D;
    }

    public Double calculateOceanDistance(Scope3EntityNine entityNine, JsonObject jsonObject, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules){
        String startPort = entityNine.getNode2Name();
        String endPort = entityNine.getNode3Name();
        double distance = 0D;
        Optional<SeaportDistanceData> seaportDistance = seaportDistanceDataRepository.findByStartPortCodeAndEndPortCode(startPort, endPort);
        if(seaportDistance.isPresent()){
            distance = Double.valueOf(seaportDistance.get().getDistance());
        }else {
            setFailedCount(failedCountMap, 8, allRules, jsonObject);
        }
        return distance;
    }

    private void processCountryContinent(String countryCode, Scope3EntityNine entityNine, String type){
        CountryMaster country = countryMasterRepository.findByCountryCode(countryCode);

        if(type.equalsIgnoreCase("Source")) {
            entityNine.setCountry(country.getCountryName());
            entityNine.setSourceContinent(country.getContinent());
        }
        else{
            entityNine.setDestinationCountryName(country.getCountryName());
            entityNine.setDestinationContinent(country.getContinent());
        }
    }

    private void processRoadDataOld(
            JsonObject paythonApiDataObject, Scope3EntityNine entityNine, String mode) {
        entityNine.setActivity("Transportation");
        entityNine.setSubActivity(mode);
        String shipmentNumber = paythonApiDataObject.get("shipment_number").getAsString().trim();
        entityNine.setReferenceId(shipmentNumber);

        String actualDepartureDate = paythonApiDataObject.get("actual_departure_date").getAsString().trim();
        Date departureDate = convertDateFromddmmyyyyFormat(actualDepartureDate);
        entityNine.setConsignmentStartDate(departureDate);

        String actualArrivalDate = paythonApiDataObject.get("actual_arrival_date").getAsString().trim();
        Date arrivalDate = convertDateFromddmmyyyyFormat(actualArrivalDate);
        entityNine.setConsignmentReachDate(arrivalDate);

        String weight = paythonApiDataObject.get("gross_weight").getAsString().trim();
        double weightDouble = Double.parseDouble(weight);
        entityNine.setGoodsQuantity(weightDouble);
        entityNine.setGoodsQuantityUnit("kg");
        entityNine.setNode2Node3VehicleCategory(
                getActivityCategory(weightDouble, getActivityType(weightDouble)));

        String actualCost = paythonApiDataObject.get("actual_cost_[usd]").getAsString().trim();
        Double actualCostParsed = Double.parseDouble(actualCost);
        entityNine.setTotalCost(convertEURtoUSD(actualCostParsed));
        entityNine.setTotalCostUnit("USD");

        String shipperName = paythonApiDataObject.get("origin_name").getAsString().trim();
        if(shipperName.isEmpty() || shipperName == null)
            shipperName = "Hitachi Energy";
        entityNine.setSourceName(shipperName);

        String deliveryName = paythonApiDataObject.get("delivery_name").getAsString().trim();
        entityNine.setDestinationName(deliveryName);

        String carrier = paythonApiDataObject.get("carrier").getAsString().trim();
        entityNine.setCarrier(carrier);

        entityNine.setSourceLatitude(paythonApiDataObject.get("source_latitude").getAsString().trim());
        entityNine.setSourceLongitude(paythonApiDataObject.get("source_longitude").getAsString().trim());
        entityNine.setDestinationLat(paythonApiDataObject.get("destination_latitude").getAsString().trim());
        entityNine.setDestinationLong(paythonApiDataObject.get("destination_longitude").getAsString().trim());
    }

    private void processAirOceanDataOld(JsonObject paythonApiDataObject, Scope3EntityNine entityNine) {
        entityNine.setActivity("Transportation");

        String shipperName = paythonApiDataObject.get("shipper_name").getAsString().trim();
        if(shipperName.isEmpty() || shipperName == null)
            shipperName = "Hitachi Energy";
        entityNine.setSourceName(shipperName);

        String primaryMode = paythonApiDataObject.get("primary_mode").getAsString().trim();
        entityNine.setNode2Node3Mode(primaryMode);

        if ("Sea".equalsIgnoreCase(primaryMode)) {
            entityNine.setSubActivity("Ocean");
        } else {
            entityNine.setSubActivity(primaryMode);
        }

        entityNine.setReferenceId(paythonApiDataObject.get("global_id").getAsString().trim());

        String actualCost = paythonApiDataObject.get("total_amount").getAsString().trim();
        Double actualCostParsed = Double.parseDouble(actualCost);
        entityNine.setTotalCost(convertEURtoUSD(actualCostParsed));

//        String buMapped = paythonApiDataObject.get("bu_mapped").getAsString().trim();
//        entityNine.setBuName(buMapped);

        Double volume = paythonApiDataObject.get("volume").getAsDouble();
        Double volumeLitre = convertCubicMetersToLiters(volume);
        entityNine.setGoodsVolume(volumeLitre);

        String weight = paythonApiDataObject.get("gross_weight").getAsString().trim();
        double weightDouble = Double.parseDouble(weight);
        entityNine.setGoodsQuantity(weightDouble);

        String originPort = paythonApiDataObject.get("origin_port").getAsString().trim();
        String originAirport = paythonApiDataObject.get("origin_airport").getAsString().trim();
        if ("Air".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(originAirport)) {
            entityNine.setNode2Name(originAirport);
        } else if ("sea".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(originPort)) {
            entityNine.setNode2Name(originPort);
        }

        String deliveryName = paythonApiDataObject.get("consignee_name").getAsString().trim();
        entityNine.setDestinationName(deliveryName);

        String destinationPort = paythonApiDataObject.get("destination_port").getAsString().trim();
        String destinationAirport = paythonApiDataObject.get("destination_airport").getAsString().trim();

        if ("Air".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(destinationAirport)) {
            entityNine.setNode3Name(destinationAirport);
        } else if ("sea".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(destinationPort)) {
            entityNine.setNode3Name(destinationPort);
        }

        entityNine.setSourceLatitude(paythonApiDataObject.get("source_latitude").getAsString().trim());
        entityNine.setSourceLongitude(paythonApiDataObject.get("source_longitude").getAsString().trim());
        entityNine.setDestinationLat(paythonApiDataObject.get("destination_latitude").getAsString().trim());
        entityNine.setDestinationLong(paythonApiDataObject.get("destination_longitude").getAsString().trim());
    }

    private void processRoadData(JsonObject paythonApiDataObject, Scope3EntityNine entityNine, String mode) {
        entityNine.setActivity("Transportation");
        entityNine.setSubActivity(mode);
        String shipmentNumber = paythonApiDataObject.get("shipment_number").getAsString().trim();
        entityNine.setReferenceId(shipmentNumber);

        String actualDepartureDate = paythonApiDataObject.get("actual_departure_date").getAsString().trim();
        Date departureDate = convertDateFromddmmyyyyFormat(actualDepartureDate);
        entityNine.setConsignmentStartDate(departureDate);

        String actualArrivalDate = paythonApiDataObject.get("actual_arrival_date").getAsString().trim();
        Date arrivalDate = convertDateFromddmmyyyyFormat(actualArrivalDate);
        entityNine.setConsignmentReachDate(arrivalDate);

        String weight = paythonApiDataObject.get("gross_weight").getAsString().trim();
        double weightDouble = Double.parseDouble(weight);
        entityNine.setGoodsQuantity(weightDouble);
        entityNine.setGoodsQuantityUnit("kg");
        entityNine.setNode2Node3VehicleCategory(
                getActivityCategory(weightDouble, getActivityType(weightDouble)));

        String actualCost = paythonApiDataObject.get("actual_cost_[usd]").getAsString().trim();
        Double actualCostParsed = (actualCost == null || actualCost.isEmpty()) ? 0D : Double.parseDouble(actualCost);
        entityNine.setTotalCost(convertEURtoUSD(actualCostParsed));
        entityNine.setTotalCostUnit("USD");

        String shipperName = paythonApiDataObject.get("origin_name").getAsString().trim();
        if(shipperName.isEmpty() || shipperName == null)
            shipperName = "Hitachi Energy";
        entityNine.setSourceName(shipperName);

        String deliveryName = paythonApiDataObject.get("delivery_name").getAsString().trim();
        entityNine.setDestinationName(deliveryName);

        String carrier = paythonApiDataObject.get("carrier").getAsString().trim();
        entityNine.setCarrier(carrier);
    }

    private void processAirOceanData(JsonObject paythonApiDataObject, Scope3EntityNine entityNine) {
        entityNine.setActivity("Transportation");

        String shipperName = paythonApiDataObject.get("shipper_name").getAsString().trim();
        if(shipperName.isEmpty() || shipperName == null)
            shipperName = "Hitachi Energy";
        entityNine.setSourceName(shipperName);

        String primaryMode = paythonApiDataObject.get("primary_mode").getAsString().trim();
        entityNine.setNode2Node3Mode(primaryMode);

        if ("Sea".equalsIgnoreCase(primaryMode)) {
            entityNine.setSubActivity("Ocean");
        } else {
            entityNine.setSubActivity(primaryMode);
        }

        entityNine.setReferenceId(paythonApiDataObject.get("global_id").getAsString().trim());

        String actualCost = paythonApiDataObject.get("total_amount").getAsString().trim();
        Double actualCostParsed = (actualCost == null || actualCost.isEmpty()) ? 0D : Double.parseDouble(actualCost);
        entityNine.setTotalCost(convertEURtoUSD(actualCostParsed));

//        String buMapped = paythonApiDataObject.get("bu_mapped").getAsString().trim();
//        entityNine.setBuName(buMapped);

        Double volume = paythonApiDataObject.get("volume").getAsDouble();
        Double volumeLitre = convertCubicMetersToLiters(volume);
        entityNine.setGoodsVolume(volumeLitre);

        String weight = paythonApiDataObject.get("gross_weight").getAsString().trim();
        double weightDouble = Double.parseDouble(weight);
        entityNine.setGoodsQuantity(weightDouble);

        String originPort = paythonApiDataObject.get("origin_port").getAsString().trim();
        String originAirport = paythonApiDataObject.get("origin_airport").getAsString().trim();
        if ("Air".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(originAirport)) {
            entityNine.setNode2Name(originAirport);
        } else if ("sea".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(originPort)) {
            entityNine.setNode2Name(originPort);
        }

        String deliveryName = paythonApiDataObject.get("consignee_name").getAsString().trim();
        entityNine.setDestinationName(deliveryName);

        String destinationPort = paythonApiDataObject.get("destination_port").getAsString().trim();
        String destinationAirport = paythonApiDataObject.get("destination_airport").getAsString().trim();

        if ("Air".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(destinationAirport)) {
            entityNine.setNode3Name(destinationAirport);
        } else if ("sea".equalsIgnoreCase(primaryMode) && StringUtils.isNotBlank(destinationPort)) {
            entityNine.setNode3Name(destinationPort);
        }
    }


    private Date convertDateFromddmmyyyyFormat(String inputDate) {
        Date returnValue = null;
        if (StringUtils.isBlank(inputDate) || "NaT".equalsIgnoreCase(inputDate)) {
            returnValue = null;
        }
        List<SimpleDateFormat> knownPatterns = new ArrayList<SimpleDateFormat>();
        knownPatterns.add(new SimpleDateFormat(Constants.DATE_FORMAT_YYYY_MM_DD_SEPERATOR_DASH));
        knownPatterns.add(
                new SimpleDateFormat(Constants.DATE_FORMAT_YYYY_MM_DDT_HH_MM_SS_SEPERATOR_DASH));
        knownPatterns.add(new SimpleDateFormat(Constants.DATE_FORMAT_DD_MM_YYYY_SEPERATOR_SLASH, Locale.ENGLISH));

        for (SimpleDateFormat pattern : knownPatterns) {
            try {
                return new Date(pattern.parse(inputDate).getTime());
            } catch (ParseException pe) {
                log.debug("Given date {} in not in desired format.", inputDate);
            }
        }
        return returnValue;
    }


    public ResponseEntity<ResponseBody> structureSheetStatus(
            StructureSheetStatus structureSheetStatus) {
        String message = null;
        try {
            structureSheetStatusRepository.save(structureSheetStatus);
        } catch (Exception e) {
            message = "Error! Data Not Save Successfully !!";
            return new ResponseEntity<ResponseBody>(
                    new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message), HttpStatus.BAD_REQUEST);
        }
        message = "Data Save Successfully !!";
        return new ResponseEntity<ResponseBody>(
                new ResponseBody(AppConstants.SUCCESS, message), HttpStatus.OK);
    }

    public double convertEURtoUSD(double eurAmount) {
        CurrencyMaster currencyMaster = null;
        double usdAmount = 0.0;
        try {
            currencyMaster = currencyMasterRepository.findByCountryCode("EURO");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (currencyMaster != null) {
            usdAmount = eurAmount * (currencyMaster.getCurrencyRateInUSD());
        }
        return usdAmount;
    }

    @Override
    public ApiResponse getStructuredSheetRecords(String startDate, String endDate, Integer pageNumber, Integer pageSize) {
        Pageable p = PageRequest.of(pageNumber, pageSize, Sort.by("createDate").descending());

        long startTime = 0;
        long endTime = 0;
        if (StringUtils.isBlank(startDate) && StringUtils.isBlank(endDate)) {
            Calendar start = Calendar.getInstance();
            start.add(Calendar.MONTH, -1);
            start.set(Calendar.HOUR_OF_DAY, 0);
            start.set(Calendar.MINUTE, 0);
            start.set(Calendar.SECOND, 0);
            start.set(Calendar.DAY_OF_MONTH, 1);
            startTime = start.getTimeInMillis() / 1000;
            start.add(Calendar.MONTH, 1);
            start.add(Calendar.DAY_OF_MONTH, -1);
            start.set(Calendar.HOUR_OF_DAY, 23);
            start.set(Calendar.MINUTE, 59);
            start.set(Calendar.SECOND, 59);
            endTime = start.getTimeInMillis() / 1000;
        } else if (StringUtils.isNotBlank(startDate) && StringUtils.isBlank(endDate)) {
            startTime = CarbonXUtils.convertDateToTimestamp(startDate);
            endTime = System.currentTimeMillis() / 1000;
        } else if (StringUtils.isBlank(startDate) && StringUtils.isNotBlank(endDate)) {
            startTime = 0;
            endTime = CarbonXUtils.convertDateToEndOfDayTimestamp(endDate);
        } else if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
            startTime = CarbonXUtils.convertDateToTimestamp(startDate);
            endTime = CarbonXUtils.convertDateToEndOfDayTimestamp(endDate);
        }

        Page<StructureSheetStatus> structureSheetStatus = structureSheetStatusRepository.findByCreateDateBetween(startTime, endTime, p);
        ApiResponse apiResponse = new ApiResponse();
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        data.setData(structureSheetStatus.getContent());
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setPageNumber(structureSheetStatus.getNumber());
        apiResponse.setPageSize(structureSheetStatus.getSize());
        apiResponse.setTotalElement(structureSheetStatus.getTotalElements());
        apiResponse.setTotalPages(structureSheetStatus.getTotalPages());
        apiResponse.setLastPage(structureSheetStatus.isLast());
        apiResponse.setMessage("Data fetched successfully");
        return apiResponse;
    }

    @Override
    public StructuredSheetStatusApiResponse getStructuredSheetStatus(
            String startDate, String endDate) {
        StructuredSheetStatusApiResponse apiResponse = new StructuredSheetStatusApiResponse();
        StructuredSheetStatusApiResponse.EDMData data = new StructuredSheetStatusApiResponse.EDMData();
        List<StructureStatus> sheetStatus = new ArrayList<>();

        long startTime = 0;
        long endTime = 0;
        if (StringUtils.isBlank(startDate) && StringUtils.isBlank(endDate)) {
            Calendar start = Calendar.getInstance();
            start.add(Calendar.MONTH, -1);
            start.set(Calendar.HOUR_OF_DAY, 0);
            start.set(Calendar.MINUTE, 0);
            start.set(Calendar.SECOND, 0);
            start.set(Calendar.DAY_OF_MONTH, 1);
            startTime = start.getTimeInMillis() / 1000;
            start.add(Calendar.MONTH, 1);
            start.add(Calendar.DAY_OF_MONTH, -1);
            start.set(Calendar.HOUR_OF_DAY, 23);
            start.set(Calendar.MINUTE, 59);
            start.set(Calendar.SECOND, 59);
            endTime = start.getTimeInMillis() / 1000;
        } else if (StringUtils.isNotBlank(startDate) && StringUtils.isBlank(endDate)) {
            startTime = CarbonXUtils.convertDateToTimestamp(startDate);
            endTime = System.currentTimeMillis() / 1000;
        } else if (StringUtils.isBlank(startDate) && StringUtils.isNotBlank(endDate)) {
            startTime = 0;
            endTime = CarbonXUtils.convertDateToEndOfDayTimestamp(endDate);
        } else if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
            startTime = CarbonXUtils.convertDateToTimestamp(startDate);
            endTime = CarbonXUtils.convertDateToEndOfDayTimestamp(endDate);
        }
        Map<String, Object> structureSheetStatus = structureSheetStatusRepository.getCountBCreateDateBetween(startTime, endTime);

        int totalAvailableRow = 0;
        int successRow = 0;
        int failedRow = 0;
        //int uniqueRow = 0;
        if (structureSheetStatus.get("totalAvailableRow") != null) {
            totalAvailableRow =
                    Integer.parseInt(structureSheetStatus.get("totalAvailableRow").toString());
        }
        if (structureSheetStatus.get("successRow") != null) {
            successRow = Integer.parseInt(structureSheetStatus.get("successRow").toString());
        }
        if (structureSheetStatus.get("failedRow") != null) {
            failedRow = Integer.parseInt(structureSheetStatus.get("failedRow").toString());
        }
//        if (structureSheetStatus.get("uniqueRow") != null) {
//            uniqueRow = Integer.parseInt(structureSheetStatus.get("uniqueRow").toString());
//        }

        StructureStatus sheetStatusdata = new StructureStatus();

        sheetStatusdata.setCount(totalAvailableRow);
        sheetStatusdata.setLabel("Entries Processed");
        if (totalAvailableRow > 0) {
            sheetStatusdata.setPercent("100.00");
        } else {
            sheetStatusdata.setPercent("0.0");
        }
        sheetStatusdata.setStatus("Raw Data");
        sheetStatus.add(sheetStatusdata);

        StructureStatus sheetStatusdata1 = new StructureStatus();

        sheetStatusdata1.setCount(successRow);
        sheetStatusdata1.setLabel("Rows Uploaded");
        sheetStatusdata1.setPercent(calculatePercentage(successRow, totalAvailableRow));
        sheetStatusdata1.setStatus("Success");
        sheetStatus.add(sheetStatusdata1);

        StructureStatus sheetStatusdata2 = new StructureStatus();

        sheetStatusdata2.setCount(failedRow);
        sheetStatusdata2.setLabel("Rows Skipped");
        sheetStatusdata2.setPercent(calculatePercentage(failedRow, totalAvailableRow));
        sheetStatusdata2.setStatus("Skipped");
        sheetStatus.add(sheetStatusdata2);

//        StructureStatus sheetStatusdata3 = new StructureStatus();
//
//        sheetStatusdata3.setCount(uniqueRow);
//        sheetStatusdata3.setLabel("Unique Records Saved");
//        sheetStatusdata3.setPercent(calculatePercentage(uniqueRow, totalAvailableRow));
//        sheetStatusdata3.setStatus("Records Saved");
//        sheetStatus.add(sheetStatusdata3);

        data.setData(sheetStatus);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setStatus_code(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
        return apiResponse;
    }

    public String calculatePercentage(int obtain, int total) {
        if (total == 0) {
            return "0.0";
        }
        double percentage = ((double) obtain / (double) total) * 100.0;
        return String.format("%.2f", percentage);
    }

    @Override
    public ApiResponse getStructureScopesRules(
            Integer pageNumber, Integer pageSize, String sortBy, String sortDir) {
        Sort sort =
                sortDir.equalsIgnoreCase("asc")
                        ? Sort.by(sortBy).ascending()
                        : Sort.by(sortBy).descending();
        Pageable p = PageRequest.of(pageNumber, pageSize, sort);
        ApiResponse apiResponse = new ApiResponse();
        Page<StructureRules> StructureRules = structureRulesRepository.findAll(p);
        List<StructureRules> StructureRulesContent = StructureRules.getContent();
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        data.setData(StructureRulesContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(StructureRules.getNumber());
        apiResponse.setPageSize(StructureRules.getSize());
        apiResponse.setTotalElement(StructureRules.getTotalElements());
        apiResponse.setTotalPages(StructureRules.getTotalPages());
        apiResponse.setLastPage(StructureRules.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
        return apiResponse;
    }

    private Map<Integer, List<Object>> checkforGeocodesOld(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        Map<Integer, Map<String, Object>> mapToProcess = new HashMap<>();
        int counter1 = 0;
        log.info("Enter checkforGeocodes method");
        boolean geoCodeFailed = false;
        Map<Integer, List<Object>> list = new HashMap<>();
        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
            int counter = map.getKey();
            if (entityNine.isGeoCodeNotFound() && StringUtils.isNotBlank(entityNine.getSourceCountry())) {
                Map<String, Object> m = mapToProcess.getOrDefault(counter, new HashMap<>());
                m.put("s", entityNine);
                mapToProcess.put(counter, m);
            }
            if (entityNine.isDGeoCodeNotFound()
                    && StringUtils.isNotBlank(entityNine.getDestinationCountry())) {
                Map<String, Object> md = mapToProcess.getOrDefault(counter, new HashMap<>());
                md.put("d", entityNine);
                mapToProcess.put(counter, md);
            }
        }

        List<Map<String, Object>> addresses = new ArrayList<>();
        for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
            Map<String, Object> v = mp.getValue();
            if (v.containsKey("s")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getSourceCountry()));
                address.put("city", String.valueOf(entityNine.getSourceCity()));
                if(accuracy == "High"){
                    address.put("postalCode", String.valueOf(entityNine.getSourceZipcode()));
                    address.put("street", String.valueOf(entityNine.getSourceAddress()));
                }
                addresses.add(address);
            }
            if (v.containsKey("d")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getDestinationCountry()));
                address.put("city", String.valueOf(entityNine.getDestinationCity()));
                if(accuracy == "High"){
                    address.put("postalCode", String.valueOf(entityNine.getDestinationZipcode()));
                    address.put("street", String.valueOf(entityNine.getDestinationAddress()));
                }
                addresses.add(address);
            }
        }
        if (addresses != null && !addresses.isEmpty()) {
            JsonObject geoCodingResponse = externalApiUtils.getGeoCodingDetail(addresses);
            if (geoCodingResponse != null) {
                JsonArray getGeoCode = geoCodingResponse.get("geocodes").getAsJsonArray();
                Map<Integer, Map<String, Object>> geoCodes = new HashMap<>();
                if (getGeoCode.size() > 0) {
                    int c = 0;
                    for (JsonElement element : getGeoCode) {
                        JsonObject obj = element.getAsJsonObject();
                        Map<String, Object> g = new HashMap<>();
                        g.put("lat", obj.get("parsedLatitude").getAsString().trim());
                        g.put("lng", obj.get("parsedLongitude").getAsString().trim());
                        g.put("country", obj.get("parsedCountry").getAsString().trim());
                        g.put("city", obj.get("parsedCity").getAsString().trim());
                        g.put("postcode", obj.get("postalCode").getAsString().trim());
                        g.put("street", obj.get("street").getAsString().trim());

                        if(obj.get("parsedCountry").getAsString().isEmpty() || obj.get("parsedCountry").getAsString()==null){
                            obj.addProperty("parsedCountry", obj.get("country").getAsString().trim());
                        }
                        if(obj.get("parsedCity").getAsString().isEmpty() || obj.get("parsedCity").getAsString()==null){
                            obj.addProperty("parsedCity", obj.get("city").getAsString().trim());
                        }
                        if(obj.get("parsedPostalCode").getAsString().isEmpty() || obj.get("parsedPostalCode").getAsString()==null){
                            obj.addProperty("parsedPostalCode", obj.get("postalCode").getAsString().trim());
                        }
                        if(obj.get("parsedStreet").getAsString().isEmpty() || obj.get("parsedStreet").getAsString()==null){
                            obj.addProperty("parsedStreet", obj.get("street").getAsString().trim());
                        }
                        loghubData.saveGeoCode(obj);

                        geoCodes.put(c, g);
                        c++;
                    }
                    c = 0;
                    int cn = 0;
                    for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
                        Map<String, Object> v = mp.getValue();
                        Scope3EntityNine entityNine = new Scope3EntityNine();
                        if (v.containsKey("s")) {
                            entityNine = (Scope3EntityNine) v.get("s");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            entityNine.setSourceLatitude((String) gMap.get("lat"));
                            entityNine.setSourceLongitude((String) gMap.get("lng"));
                            entityNine.setSourceCountry((String) gMap.get("country"));
                            entityNine.setSourceCity((String) gMap.get("city"));
                            entityNine.setSourceZipcode((String) gMap.get("postCode"));
                            entityNine.setSourceAddress((String) gMap.get("street"));
                            cn++;
                        }
                        if (v.containsKey("d")) {
                            entityNine = (Scope3EntityNine) v.get("d");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            entityNine.setDestinationLat((String) gMap.get("lat"));
                            entityNine.setDestinationLong((String) gMap.get("lng"));
                            entityNine.setDestinationCountry((String) gMap.get("country"));
                            entityNine.setDestinationCity((String) gMap.get("city"));
                            entityNine.setDestinationZipcode((String) gMap.get("postCode"));
                            entityNine.setDestinationAddress((String) gMap.get("street"));
                            cn++;
                        }
                        entityNine.setAccuracy(accuracy);
                        //list.add(entityNine);
                        JsonObject jsonObject = (JsonObject) dataList.get(c).get(2);
                        List<Object> objectList = new ArrayList<>(2);
                        objectList.add(entityNine);
                        objectList.add(null);
                        objectList.add(jsonObject);
                        list.put(counter1, objectList);
                        counter1++;
                    }
                }
            } else {
                geoCodeFailed = true;
            }
        }
        log.info("Exit checkforGeocodes method");
        return list;
    }

    private Map<Integer, List<Object>> checkforGeocodes(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        Map<Integer, Map<String, Object>> mapToProcess = new HashMap<>();
        int counter1 = 0;
        log.info("Enter checkforGeocodes method");
        boolean geoCodeFailed = false;
        Map<Integer, List<Object>> list = new HashMap<>();
        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
            int counter = map.getKey();
            if (entityNine.isGeoCodeNotFound() && StringUtils.isNotBlank(entityNine.getSourceCountry())) {
                Map<String, Object> m = mapToProcess.getOrDefault(counter, new HashMap<>());
                m.put("s", entityNine);
                mapToProcess.put(counter, m);
            }
            if (entityNine.isDGeoCodeNotFound()
                    && StringUtils.isNotBlank(entityNine.getDestinationCountry())) {
                Map<String, Object> md = mapToProcess.getOrDefault(counter, new HashMap<>());
                md.put("d", entityNine);
                mapToProcess.put(counter, md);
            }
        }

        List<Map<String, Object>> addresses = new ArrayList<>();
        List<Map<String, Object>> addressesToRetry = new ArrayList<>();
        List<Map<String, Object>> addressesToRetry2 = new ArrayList<>();
        for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
            Map<String, Object> v = mp.getValue();
            if (v.containsKey("s")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getSourceCountry()));
                address.put("city", String.valueOf(entityNine.getSourceCity()));
                address.put("postalCode", String.valueOf(entityNine.getSourceZipcode()));
                address.put("street", String.valueOf(entityNine.getSourceAddress()));
                addresses.add(address);
            }
            if (v.containsKey("d")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");
                Map<String, Object> address = new HashMap<>();
                address.put("country", String.valueOf(entityNine.getDestinationCountry()));
                address.put("city", String.valueOf(entityNine.getDestinationCity()));
                address.put("postalCode", String.valueOf(entityNine.getDestinationZipcode()));
                address.put("street", String.valueOf(entityNine.getDestinationAddress()));
                addresses.add(address);
            }
        }
        if (addresses != null && !addresses.isEmpty()) {
            JsonObject geoCodingResponse = externalApiUtils.getGeoCodingDetail(addresses);
            if (geoCodingResponse != null) {
                JsonArray getGeoCode = geoCodingResponse.get("geocodes").getAsJsonArray();

                int index = 0;
                for (JsonElement element : getGeoCode) {
                    JsonObject obj = element.getAsJsonObject();
                    double latitude = obj.get("parsedLatitude").getAsDouble();
                    double longitude = obj.get("parsedLongitude").getAsDouble();

                    Map<String, Object> address = addresses.get(index);
                    // Update the address payload if latitude and longitude are both zero
                    if (latitude == 0 && longitude == 0) {
                        address.remove("street"); // Remove street parameter from the corresponding address
                        //addressesToRetry.add(address); // Add the address for retry
                    }
                    addressesToRetry.add(address);
                    index++;
                }

                if (!addressesToRetry.isEmpty()) {
                    JsonObject retryGeoCodingResponse = externalApiUtils.getGeoCodingDetail(addressesToRetry);
                    if (retryGeoCodingResponse != null) {
                        getGeoCode = null;
                        getGeoCode = retryGeoCodingResponse.get("geocodes").getAsJsonArray();

                        int index1 = 0;
                        for (JsonElement element : getGeoCode) {
                            JsonObject obj = element.getAsJsonObject();
                            double latitude = obj.get("parsedLatitude").getAsDouble();
                            double longitude = obj.get("parsedLongitude").getAsDouble();

                            Map<String, Object> address = addressesToRetry.get(index1);
                            // Update the address payload if latitude and longitude are both zero
                            if (latitude == 0 && longitude == 0) {
                                address.remove("postalCode"); // Remove street parameter from the corresponding address
                                //addressesToRetry2.add(address); // Add the address for retry
                            }
                            addressesToRetry2.add(address);
                            index1++;
                        }
                    }
                }
                addresses.clear();
                addresses.addAll(addressesToRetry);

                if (!addressesToRetry2.isEmpty() && Constants.MODE_ROAD.equalsIgnoreCase(mode)){
                    JsonObject retryGeoCoding2Response = externalApiUtils.getGeoCodingDetail(addressesToRetry2);
                    if (retryGeoCoding2Response != null){
                        getGeoCode = null;
                        getGeoCode = retryGeoCoding2Response.get("geocodes").getAsJsonArray();
                    }
                    addresses.clear();
                    addresses.addAll(addressesToRetry2);
                }

                Map<Integer, Map<String, Object>> geoCodes = new HashMap<>();
                if (getGeoCode.size() > 0) {
                    int c = 0;
                    for (JsonElement element : getGeoCode) {
                        JsonObject obj = element.getAsJsonObject();
                        Map<String, Object> g = new HashMap<>();
                        g.put("lat", obj.get("parsedLatitude").getAsString().trim());
                        g.put("lng", obj.get("parsedLongitude").getAsString().trim());
                        g.put("country", obj.get("parsedCountry").getAsString().trim());
                        g.put("city", obj.get("parsedCity").getAsString().trim());
                        g.put("postcode", obj.get("postalCode").getAsString().trim());
                        g.put("street", obj.get("street").getAsString().trim());

                        if(obj.get("parsedCountry").getAsString().isEmpty() || obj.get("parsedCountry").getAsString()==null){
                            obj.addProperty("parsedCountry", obj.get("country").getAsString().trim());
                        }
                        if(obj.get("parsedCity").getAsString().isEmpty() || obj.get("parsedCity").getAsString()==null){
                            obj.addProperty("parsedCity", obj.get("city").getAsString().trim());
                        }
                        if(obj.get("parsedPostalCode").getAsString().isEmpty() || obj.get("parsedPostalCode").getAsString()==null){
                            obj.addProperty("parsedPostalCode", obj.get("postalCode").getAsString().trim());
                        }
                        if(obj.get("parsedStreet").getAsString().isEmpty() || obj.get("parsedStreet").getAsString()==null){
                            obj.addProperty("parsedStreet", obj.get("street").getAsString().trim());
                        }
                        loghubData.saveGeoCode(obj);

                        geoCodes.put(c, g);
                        c++;
                    }
                    c = 0;
                    int cn = 0;
                    for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
                        Map<String, Object> v = mp.getValue();
                        Scope3EntityNine entityNine = new Scope3EntityNine();
                        int sizeOfRequest1 = 4;
                        int sizeOfRequest2 = 4;
                        if (v.containsKey("s")) {
                            entityNine = (Scope3EntityNine) v.get("s");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            sizeOfRequest1 = addresses.get(cn).size();
                            entityNine.setSourceLatitude((String) gMap.get("lat"));
                            entityNine.setSourceLongitude((String) gMap.get("lng"));
//                            entityNine.setSourceCountry((String) gMap.get("country"));
//                            entityNine.setSourceCity((String) gMap.get("city"));
//                            entityNine.setSourceZipcode((String) gMap.get("postcode"));
//                            entityNine.setSourceAddress((String) gMap.get("street"));
                            cn++;
                        }
                        if (v.containsKey("d")) {
                            entityNine = (Scope3EntityNine) v.get("d");
                            Map<String, Object> gMap = geoCodes.get(cn);
                            sizeOfRequest2 = addresses.get(cn).size();
                            entityNine.setDestinationLat((String) gMap.get("lat"));
                            entityNine.setDestinationLong((String) gMap.get("lng"));
//                            entityNine.setDestinationCountry((String) gMap.get("country"));
//                            entityNine.setDestinationCity((String) gMap.get("city"));
//                            entityNine.setDestinationZipcode((String) gMap.get("postcode"));
//                            entityNine.setDestinationAddress((String) gMap.get("street"));
                            cn++;
                        }
                        int size = Math.min(sizeOfRequest1, sizeOfRequest2);
                        if(size == 4){
                            entityNine.setAccuracy("High");
                        } else if (size == 3) {
                            entityNine.setAccuracy("Medium");
                        } else if (size == 2) {
                            entityNine.setAccuracy("Low");
                        }
                        //list.add(entityNine);
                        JsonObject jsonObject = (JsonObject) dataList.get(c).get(2);
                        List<Object> objectList = new ArrayList<>(2);
                        objectList.add(entityNine);
                        objectList.add(null);
                        objectList.add(jsonObject);
                        list.put(counter1, objectList);
                        c++;
                        counter1++;
                    }
                }
            } else {
                geoCodeFailed = true;
            }
        }
        log.info("Exit checkforGeocodes method");
        return list;
    }

    private List<Scope3EntityNine> checkforGeocodesDistances(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules, String accuracy)
            throws IOException {
        List<Scope3EntityNine> list = new ArrayList<>();
        List<Integer> processedRow = new ArrayList<>();

        int faildCount = 0;
        JsonArray jsonArray = new JsonArray();

        if (Constants.MODE_AIR.equalsIgnoreCase(mode) || Constants.MODE_OCEAN.equalsIgnoreCase(mode)) {
            int c = 0;
            for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()) {
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                if (StringUtils.isBlank(entityNine.getSourceCountry()) && entityNine.getSourceCountry().equals("-") && entityNine.getSourceCountry().equals("..") && entityNine.getSourceCountry().equals("...")) {
                    faildCount++;
                    jsonArray.add(jsonObject);
                    //setFailedCount(failedCountMap, 5, allRules, jsonObject);
                }
                else{
                    double distance = 0D;
                    if("Air".equalsIgnoreCase(mode)){
                        distance = calculateAirDistance(entityNine);
                        //distance = calculateAirDistance(entityNine, jsonObject, mode, failedCountMap, allRules);
                    }
                    else if("Ocean".equalsIgnoreCase(mode)){
                        distance = calculateOceanDistance(entityNine);
                        //distance = calculateOceanDistance(entityNine, jsonObject, mode, failedCountMap, allRules);
                    }
                    if (distance <= 0D) {
                        jsonObject = (JsonObject) map.getValue().get(2);
                        //jsonArray.add(jsonObject);
                        setFailedCount(failedCountMap, 8, allRules, jsonObject);
                        continue;
                    } else {
                        entityNine.setNode2Node3Distance(distance);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setNode2Node3VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));
                        //entityNine.setAccuracy(accuracy);
                        list.add(entityNine);
                        //processedRow.add(map.getKey());
                    }
                }
            }
//            if(jsonArray.size() != 0){
//                for(var ele : jsonArray){
//                    var jsonObject = ele.getAsJsonObject();
//                    setFailedCount(failedCountMap, 8, allRules, jsonObject);
//                }
//            }
        }
        else {
            JsonArray distanceGeocode = new JsonArray();
            for (Iterator<Map.Entry<Integer, List<Object>>> it = dataList.entrySet().iterator();
                 it.hasNext(); ) {
                Map.Entry<Integer, List<Object>> map = it.next();
                Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);

                if(Double.parseDouble(entityNine.getSourceLatitude())!=0D && StringUtils.isNotBlank(entityNine.getSourceLatitude()) && entityNine.getSourceLatitude() != "-" && entityNine.getSourceLatitude() != ".." && entityNine.getSourceLatitude() != "..." && !entityNine.getSourceLatitude().equals("\"\"\"\"")
                        && Double.parseDouble(entityNine.getSourceLongitude())!=0D && StringUtils.isNotBlank(entityNine.getSourceLongitude()) && entityNine.getSourceLongitude() != "-" && entityNine.getSourceLongitude() != ".." && entityNine.getSourceLongitude() != "..." && !entityNine.getSourceLongitude().equals("\"\"\"\"")
                        && Double.parseDouble(entityNine.getDestinationLat())!=0D && StringUtils.isNotBlank(entityNine.getDestinationLat()) && entityNine.getDestinationLat() != "-" && entityNine.getDestinationLat() != ".." && entityNine.getDestinationLat() != "..." && !entityNine.getDestinationLat().equals("\"\"\"\"")
                        && Double.parseDouble(entityNine.getDestinationLong())!=0D && StringUtils.isNotBlank(entityNine.getDestinationLong()) && entityNine.getDestinationLong() != "-" && entityNine.getDestinationLong() != ".." && entityNine.getDestinationLong() != "..." && !entityNine.getDestinationLong().equals("\"\"\"\"")){
                    Optional<LogHubDistanceData> existingDistanceData =
                            loghubData.getDistanceFromDbUsingGeocodes(Double.parseDouble(entityNine.getSourceLatitude()), Double.parseDouble(entityNine.getSourceLongitude()),
                                    Double.parseDouble(entityNine.getDestinationLat()), Double.parseDouble(entityNine.getDestinationLong()));

                    if (existingDistanceData.isPresent()){
                        LogHubDistanceData distanceData = existingDistanceData.get();
                        double distance = distanceData.getDist();
                        if(distance == 0D){
                            distance = distanceData.getBeeline();
                            if(entityNine.getAccuracy().equalsIgnoreCase("High") || entityNine.getAccuracy().equalsIgnoreCase("Medium"))
                                accuracy = "Medium";
                            else
                                accuracy = "Low";
                        }
                        entityNine.setNode2Node3Distance(distance);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setAccuracy(accuracy);
                        entityNine.setNode2Node3VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));

                        list.add(entityNine);
                        processedRow.add(map.getKey());
                    }
                    else{
                        JsonObject geocode = new JsonObject();
                        geocode.addProperty("senderLocation", " ");
                        geocode.addProperty("senderLatitude", Double.parseDouble(entityNine.getSourceLatitude()));
                        geocode.addProperty("senderLongitude", Double.parseDouble(entityNine.getSourceLongitude()));
                        geocode.addProperty("recipientLocation", " ");
                        geocode.addProperty("recipientLatitude", Double.parseDouble(entityNine.getDestinationLat()));
                        geocode.addProperty("recipientLongitude", Double.parseDouble(entityNine.getDestinationLong()));
                        distanceGeocode.add(geocode);
                    }
                }
                else {
                    JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                    setFailedCount(failedCountMap, 7, allRules, jsonObject);
                    it.remove();
                }
            }
            if(!distanceGeocode.isEmpty()){
                JsonArray calcualtedDArray = externalApiUtils.getReverseDistance(distanceGeocode);
                if (calcualtedDArray != null){
                    int c = 0;
                    for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()){
                        if (processedRow.contains(map.getKey())) continue;

                        Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
                        if (StringUtils.isBlank(entityNine.getSourceCountry())
                                || StringUtils.isBlank(entityNine.getDestinationCountry())) continue;
                        JsonElement ele = calcualtedDArray.get(c++);
                        JsonObject jsonObject = ele.getAsJsonObject();

                        loghubData.saveReverseDistanceData(jsonObject);

                        double distance = 0d;
                        distance = jsonObject.get("dist").getAsDouble();
                        if(distance == 0D){
                            distance = jsonObject.get("beeline").getAsDouble();
                            if(entityNine.getAccuracy().equalsIgnoreCase("High") || entityNine.getAccuracy().equalsIgnoreCase("Medium"))
                                accuracy = "Medium";
                            else
                                accuracy = "Low";
                        }
                        if (distance <= 0d) {
                            faildCount++;
                            JsonObject jsonObject1 = (JsonObject) map.getValue().get(2);
                            //setFailedCount(failedCountMap, 6, allRules, jsonObject1);
                        }
                        entityNine.setNode2Node3Distance(distance);
                        entityNine.setNode2Node3DistanceUnit("km");
                        entityNine.setAccuracy(accuracy);
                        entityNine.setNode2Node3VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));

                        list.add(entityNine);
                    }
                }
            }
        }
        return list;
    }

    private boolean isGeocodesPresent(Scope3EntityNine entityNine){
        boolean isGeocodesPresent = false;

        if(StringUtils.isNotBlank(entityNine.getSourceLatitude()) && entityNine.getSourceLatitude() != "-" && entityNine.getSourceLatitude() != ".." && entityNine.getSourceLatitude() != "..." && !entityNine.getSourceLatitude().equals("\"\"\"\"")
                && StringUtils.isNotBlank(entityNine.getSourceLongitude()) && entityNine.getSourceLongitude() != "-" && entityNine.getSourceLongitude() != ".." && entityNine.getSourceLongitude() != "..." && !entityNine.getSourceLongitude().equals("\"\"\"\"")
                && StringUtils.isNotBlank(entityNine.getDestinationLat()) && entityNine.getDestinationLat() != "-" && entityNine.getDestinationLat() != ".." && entityNine.getDestinationLat() != "..." && !entityNine.getDestinationLat().equals("\"\"\"\"")
                && StringUtils.isNotBlank(entityNine.getDestinationLong()) && entityNine.getDestinationLong() != "-" && entityNine.getDestinationLong() != ".." && entityNine.getDestinationLong() != "..." && !entityNine.getDestinationLong().equals("\"\"\"\"")){

            double sourceLat = Double.parseDouble(entityNine.getSourceLatitude());
            double sourceLong = Double.parseDouble(entityNine.getSourceLongitude());
            double destinationLat = Double.parseDouble(entityNine.getDestinationLat());
            double destinationLong = Double.parseDouble(entityNine.getDestinationLong());

            // Check latitude range [-90, 90] and longitude range [-180, 180]
            if ((sourceLat < -90 || sourceLat > 90) && (sourceLong < -180 || sourceLong > 180)
                    && (destinationLat < -90 || destinationLat > 90) && (destinationLong < -180 || destinationLong > 180)) {
                return false;
            }
            isGeocodesPresent = true;
        }
        return isGeocodesPresent;
    }

    private Map<Integer, List<Object>> calculateDistanceForL1andL3(Map<Integer, List<Object>> dataList, String mode, Map<Integer, List<JsonObject>> failedCountMap, List<RulesMaster> allRules){

        JsonArray distanceGeocode = new JsonArray();
        Map<Integer, Map<String, Object>> mapToProcess = new HashMap<>();
        int counter1 = 0;
        Map<Integer, List<Object>> list = new HashMap<>();
        for (Map.Entry<Integer, List<Object>> map : dataList.entrySet()){
            Scope3EntityNine entityNine = (Scope3EntityNine) map.getValue().get(0);
            int counter = map.getKey();
            boolean isDistancePresent = true;
            if (entityNine.getSourceNode2Distance() == null || entityNine.getSourceNode2Distance() < 0) {
                Map<String, Object> m = mapToProcess.getOrDefault(counter, new HashMap<>());
                m.put("s", entityNine);
                mapToProcess.put(counter, m);
                isDistancePresent = false;
            }
            if (entityNine.getNode3DestinationDistance() == null || entityNine.getNode3DestinationDistance() < 0) {
                Map<String, Object> md = mapToProcess.getOrDefault(counter, new HashMap<>());
                md.put("d", entityNine);
                mapToProcess.put(counter, md);
                isDistancePresent = false;
            }
            if(isDistancePresent){
                JsonObject jsonObject = (JsonObject) map.getValue().get(2);
                List<Object> objectList = new ArrayList<>(2);
                objectList.add(entityNine);
                objectList.add(null);
                objectList.add(jsonObject);
                list.put(counter1, objectList);
                counter1++;
            }
        }

        List<Map<String, Object>> addresses = new ArrayList<>();
        for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
            Map<String, Object> v = mp.getValue();
            if (v.containsKey("s")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("s");

                double startPortLatitude = 0D, endPortLatitude = 0D, startPortLongitude = 0D, endPortLongitude = 0D;
                if(Constants.MODE_AIR.equalsIgnoreCase(mode)){
                    List<AirportGeocodeData> airportDistance = airportGeocodeDataRepository.getGeocodes(entityNine.getNode2Name(), entityNine.getNode3Name());
                    if(airportDistance.size() == 2){
                        if(airportDistance.get(0).getIataCode().equals(entityNine.getNode2Name())){
                            startPortLatitude = Double.valueOf(airportDistance.get(0).getLatitude());
                            startPortLongitude = Double.valueOf(airportDistance.get(0).getLongitude());
                        }else{
                            endPortLatitude = Double.valueOf(airportDistance.get(1).getLatitude());
                            endPortLongitude = Double.valueOf(airportDistance.get(1).getLongitude());
                        }

                        if(airportDistance.get(1).getIataCode().equals(entityNine.getNode3Name())){
                            endPortLatitude = Double.valueOf(airportDistance.get(1).getLatitude());
                            endPortLongitude = Double.valueOf(airportDistance.get(1).getLongitude());
                        }else{
                            startPortLatitude = Double.valueOf(airportDistance.get(0).getLatitude());
                            startPortLongitude = Double.valueOf(airportDistance.get(0).getLongitude());
                        }
                    }
                }

                if(Constants.MODE_OCEAN.equalsIgnoreCase(mode)){
                    Optional<SeaportDistanceData> seaportDistance = seaportDistanceDataRepository.findByStartPortCodeAndEndPortCode(entityNine.getNode2Name(), entityNine.getNode3Name());
                    if(seaportDistance.isPresent()){
                        startPortLatitude = Double.valueOf(seaportDistance.get().getStartPortLatitude());
                        startPortLongitude = Double.valueOf(seaportDistance.get().getStartPortLongitude());
                        endPortLatitude = Double.valueOf(seaportDistance.get().getEndPortLatitude());
                        endPortLongitude = Double.valueOf(seaportDistance.get().getEndPortLongitude());
                    }
                }

                JsonObject geocode = new JsonObject();
                geocode.addProperty("senderLocation", " ");
                geocode.addProperty("senderLatitude", Double.parseDouble(entityNine.getSourceLatitude()));
                geocode.addProperty("senderLongitude", Double.parseDouble(entityNine.getSourceLongitude()));
                geocode.addProperty("recipientLocation", " ");
                geocode.addProperty("recipientLatitude", startPortLatitude);
                geocode.addProperty("recipientLongitude", startPortLongitude);
                distanceGeocode.add(geocode);
            }
            if (v.containsKey("d")) {
                Scope3EntityNine entityNine = (Scope3EntityNine) v.get("d");

                double startPortLatitude = 0D, endPortLatitude = 0D, startPortLongitude = 0D, endPortLongitude = 0D;
                if(Constants.MODE_AIR.equalsIgnoreCase(mode)){
                    List<AirportGeocodeData> airportDistance = airportGeocodeDataRepository.getGeocodes(entityNine.getNode2Name(), entityNine.getNode3Name());
                    if(airportDistance.size() == 2){
                        if(airportDistance.get(0).getIataCode().equals(entityNine.getNode2Name())){
                            startPortLatitude = Double.valueOf(airportDistance.get(0).getLatitude());
                            startPortLongitude = Double.valueOf(airportDistance.get(0).getLongitude());
                        }else{
                            endPortLatitude = Double.valueOf(airportDistance.get(1).getLatitude());
                            endPortLongitude = Double.valueOf(airportDistance.get(1).getLongitude());
                        }

                        if(airportDistance.get(1).getIataCode().equals(entityNine.getNode3Name())){
                            endPortLatitude = Double.valueOf(airportDistance.get(1).getLatitude());
                            endPortLongitude = Double.valueOf(airportDistance.get(1).getLongitude());
                        }else{
                            startPortLatitude = Double.valueOf(airportDistance.get(0).getLatitude());
                            startPortLongitude = Double.valueOf(airportDistance.get(0).getLongitude());
                        }
                    }
                }

                if(Constants.MODE_OCEAN.equalsIgnoreCase(mode)){
                    Optional<SeaportDistanceData> seaportDistance = seaportDistanceDataRepository.findByStartPortCodeAndEndPortCode(entityNine.getNode2Name(), entityNine.getNode3Name());
                    if(seaportDistance.isPresent()){
                        startPortLatitude = Double.valueOf(seaportDistance.get().getStartPortLatitude());
                        startPortLongitude = Double.valueOf(seaportDistance.get().getStartPortLongitude());
                        endPortLatitude = Double.valueOf(seaportDistance.get().getEndPortLatitude());
                        endPortLongitude = Double.valueOf(seaportDistance.get().getEndPortLongitude());
                    }
                }

                JsonObject geocode = new JsonObject();
                geocode.addProperty("senderLocation", " ");
                geocode.addProperty("senderLatitude", Double.parseDouble(entityNine.getDestinationLat()));
                geocode.addProperty("senderLongitude", Double.parseDouble(entityNine.getDestinationLong()));
                geocode.addProperty("recipientLocation", " ");
                geocode.addProperty("recipientLatitude", endPortLatitude);
                geocode.addProperty("recipientLongitude", endPortLongitude);
                distanceGeocode.add(geocode);
            }
        }
        if (!distanceGeocode.isEmpty()){
            JsonArray calcualtedArray = externalApiUtils.getReverseDistance(distanceGeocode);
            if(calcualtedArray != null){
                Map<Integer, Map<String, Object>> distanceCalculation = new HashMap<>();
                int c = 0;
                for (JsonElement element : calcualtedArray) {
                    JsonObject obj = element.getAsJsonObject();
                    //Scope3EntityNine entityNine = (Scope3EntityNine) dataList.get(c).get(0);

                    Map<String, Object> g = new HashMap<>();
                    g.put("dist", obj.get("dist").getAsDouble());
                    g.put("beeline", obj.get("beeline").getAsDouble());
                    g.put("distanceUnit", obj.get("distanceUnit").getAsString().trim());
                    g.put("durationUnit", obj.get("durationUnit").getAsString().trim());

                    loghubData.saveL1L3Distance(obj);

                    distanceCalculation.put(c, g);
                    c++;
                }
                c = 0;
                int cn = 0;
                for (Map.Entry<Integer, Map<String, Object>> mp : mapToProcess.entrySet()) {
                    Map<String, Object> v = mp.getValue();
                    Scope3EntityNine entityNine = new Scope3EntityNine();
                    if (v.containsKey("s")) {
                        entityNine = (Scope3EntityNine) v.get("s");
                        Map<String, Object> gMap = distanceCalculation.get(cn);
                        double distance = 0.0D;
                        if((Double) gMap.get("dist") > 0){
                            entityNine.setSourceNode2Distance((Double) gMap.get("dist"));
                            distance = (Double) gMap.get("dist");
                        }
                        else{
                            entityNine.setSourceNode2Distance((Double) gMap.get("beeline"));
                            entityNine.setAccuracy("Medium");
                            distance = (Double) gMap.get("beeline");
                        }
                        entityNine.setSourceNode2DistanceUnit((String) gMap.get("distanceUnit"));
                        entityNine.setSourceNode2VehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));
                        cn++;
                    }
                    if (v.containsKey("d")) {
                        entityNine = (Scope3EntityNine) v.get("d");
                        Map<String, Object> gMap = distanceCalculation.get(cn);
                        double distance = 0.0D;
                        if((Double) gMap.get("dist") > 0){
                            entityNine.setNode3DestinationDistance((Double) gMap.get("dist"));
                            distance = (Double) gMap.get("dist");
                        }
                        else{
                            entityNine.setNode3DestinationDistance((Double) gMap.get("beeline"));
                            entityNine.setAccuracy("Medium");
                            distance = (Double) gMap.get("beeline");
                        }
                        entityNine.setNode3DestinationDistanceUnit((String) gMap.get("distanceUnit"));
                        entityNine.setNode3DestinationVehicleDistanceType(
                                getVehicleDistanceType(
                                        entityNine.getSourceCountry(),
                                        entityNine.getDestinationCountry(),
                                        distance));
                        cn++;
                    }
                    //list.add(entityNine);
                    JsonObject jsonObject = (JsonObject) dataList.get(c).get(2);
                    List<Object> objectList = new ArrayList<>(2);
                    objectList.add(entityNine);
                    objectList.add(null);
                    objectList.add(jsonObject);
                    list.put(counter1, objectList);
                    counter1++;
                    c++;
                }
            }
        }
        return list;
    }

    private void checkL1andL3DistanceInDB(Scope3EntityNine entityNine, String mode){
        double startPortLatitude = 0D, endPortLatitude = 0D, startPortLongitude = 0D, endPortLongitude = 0D;
        //JsonObject portGeocodes = new JsonObject();
        if(Constants.MODE_AIR.equalsIgnoreCase(mode)){
            List<AirportGeocodeData> airportDistance = airportGeocodeDataRepository.getGeocodes(entityNine.getNode2Name(), entityNine.getNode3Name());
            if(airportDistance.size() == 2){
                if(airportDistance.get(0).getIataCode().equals(entityNine.getNode2Name())){
                    startPortLatitude = Double.valueOf(airportDistance.get(0).getLatitude());
                    startPortLongitude = Double.valueOf(airportDistance.get(0).getLongitude());
                }else{
                    endPortLatitude = Double.valueOf(airportDistance.get(1).getLatitude());
                    endPortLongitude = Double.valueOf(airportDistance.get(1).getLongitude());
                }

                if(airportDistance.get(1).getIataCode().equals(entityNine.getNode3Name())){
                    endPortLatitude = Double.valueOf(airportDistance.get(1).getLatitude());
                    endPortLongitude = Double.valueOf(airportDistance.get(1).getLongitude());
                }else{
                    startPortLatitude = Double.valueOf(airportDistance.get(0).getLatitude());
                    startPortLongitude = Double.valueOf(airportDistance.get(0).getLongitude());
                }
            }
        }

        if(Constants.MODE_OCEAN.equalsIgnoreCase(mode)){
            Optional<SeaportDistanceData> seaportDistance = seaportDistanceDataRepository.findByStartPortCodeAndEndPortCode(entityNine.getNode2Name(), entityNine.getNode3Name());
            if(seaportDistance.isPresent()){
                startPortLatitude = Double.valueOf(seaportDistance.get().getStartPortLatitude());
                startPortLongitude = Double.valueOf(seaportDistance.get().getStartPortLongitude());
                endPortLatitude = Double.valueOf(seaportDistance.get().getEndPortLatitude());
                endPortLongitude = Double.valueOf(seaportDistance.get().getEndPortLongitude());
            }
        }

        // L1 distance fetch from DB
        if(Double.valueOf(entityNine.getSourceLatitude()) == 0D || Double.valueOf(entityNine.getSourceLongitude()) == 0D){
            entityNine.setSourceNode2Distance(0D);
            entityNine.setSourceNode2DistanceUnit("km");
            entityNine.setAccuracy("Medium");
        }else {
            Optional<L1L3DistanceMaster> existingL1DistanceData = l1L3DistanceMasterRepository.findByCoordinates(Double.valueOf(entityNine.getSourceLatitude()), Double.valueOf(entityNine.getSourceLongitude()), startPortLatitude, startPortLongitude);
            if (existingL1DistanceData.isPresent()){
                L1L3DistanceMaster distanceData = existingL1DistanceData.get();
                double distance = distanceData.getDistance();
                entityNine.setSourceNode2Distance(distance);
                entityNine.setSourceNode2DistanceUnit("km");
                entityNine.setSourceNode2VehicleDistanceType(
                        getVehicleDistanceType(
                                entityNine.getSourceCountry(),
                                entityNine.getDestinationCountry(),
                                distance));
            }
        }

        // L3 distance fetch from DB
        if(Double.valueOf(entityNine.getDestinationLat()) == 0D || Double.valueOf(entityNine.getDestinationLong()) == 0D){
            entityNine.setNode3DestinationDistance(0D);
            entityNine.setNode3DestinationDistanceUnit("km");
            entityNine.setAccuracy("Medium");
        }else {
            Optional<L1L3DistanceMaster> existingL3DistanceData = l1L3DistanceMasterRepository.findByCoordinates(Double.valueOf(entityNine.getDestinationLat()), Double.valueOf(entityNine.getDestinationLong()), endPortLatitude, endPortLongitude);
            if (existingL3DistanceData.isPresent()){
                L1L3DistanceMaster distanceData = existingL3DistanceData.get();
                double distance = distanceData.getDistance();
                entityNine.setNode3DestinationDistance(distance);
                entityNine.setNode3DestinationDistanceUnit("km");
                entityNine.setNode3DestinationVehicleDistanceType(
                        getVehicleDistanceType(
                                entityNine.getSourceCountry(),
                                entityNine.getDestinationCountry(),
                                distance));
            }
        }
    }

    public static boolean isValidDate(String dateStr, String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);
        try {
            sdf.parse(dateStr);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static java.util.Date convertStringToDate(String dateStr, String format) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);
        return sdf.parse(dateStr);
    }

    public static java.sql.Date convertUtilToSqlDate(java.util.Date utilDate) {
        return new java.sql.Date(utilDate.getTime());
    }
}
