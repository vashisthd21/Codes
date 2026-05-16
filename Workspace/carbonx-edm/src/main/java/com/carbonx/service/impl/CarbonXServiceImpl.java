package com.carbonx.service.impl;

import com.azure.storage.blob.BlobClient;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobContainerClientBuilder;
import com.azure.storage.blob.models.BlobItem;
import com.carbonx.constants.AppConstants;
import com.carbonx.constants.Constants;
import com.carbonx.exception.CarbonXException;
import com.carbonx.model.*;
import com.carbonx.repository.Scope3EntityNineRepository;
import com.carbonx.repository.Scope3EntityNineRepository_Temp;
import com.carbonx.repository.StructureSheetStatusRepository;
import com.carbonx.repository.VehicleMasterRepository;
import com.carbonx.service.CarbonXScope1Service;
import com.carbonx.service.CarbonXScope2Service;
import com.carbonx.service.CarbonXScope3Service;
import com.carbonx.service.CarbonXService;
import com.carbonx.utils.CarbonXUtils;
import com.carbonx.utils.ExternalApiUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.swagger.v3.core.util.Json;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.io.*;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.Date;
import java.util.concurrent.CompletableFuture;

@Service
@Slf4j
public class CarbonXServiceImpl implements CarbonXService {

    @Autowired
    private CarbonXScope1Service carbnonxScope1Service;

    @Autowired
    private CarbonXScope2Service carbnonxScope2Service;

    @Autowired
    private CarbonXScope3Service carbnonxScope3Service;

    @Autowired
    private Scope3EntityNineRepository scope3EntityNineRepository;

    @Autowired
    private Scope3EntityNineRepository_Temp scope3EntityNineRepository_temp;

    @Autowired
    private VehicleMasterRepository vehicleMasterRepository;

    @Autowired
    private StructureSheetStatusRepository structureSheetStatusRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Value("${spring.datasource.url}")
    String jdbcUrl;

    @Value("${spring.datasource.username}")
    String username;

    @Value("${spring.datasource.password}")
    String password;

    @Value("${azure.storage.account.name}")
    String accountName;

    @Value("${azure.storage.account.key}")
    String accountKey;

    @Value("${azure.blob.folder.name}")
    private String blobFolderName;

    @Value("${carbonx.api.base.url}")
    private String db_baseUrl;

    public static String TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    public String defaultString = "DefaultEndpointsProtocol=https;AccountName=";
    public String suffix = "EndpointSuffix=core.windows.net";

    @Autowired
    private ExternalApiUtils externalApiUtils;

    @Override
    public List<Integer> findMaxMilkrunId(Map<String, Integer> yearMonth, List<String > modes){
        return scope3EntityNineRepository_temp.findMaxMilkrunId(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes);
    }
    @Override
    public void callSP_store_scope3entity9_data(Map<String, Integer> yearMonth, List<String> modes){
        scope3EntityNineRepository.callSP_store_scope3entity9_data(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes);
    }

    @Override
    public void call_get_milkrun_mapping(Map<String, Integer> yearMonth, List<String> modes){

        scope3EntityNineRepository.call_get_milkrun_mapping(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes);
    }

    void createMilkrunRequestBody(ArrayList<Object> depots, ArrayList<Object> vehicles, ArrayList<Object> jobs, ArrayList<Object> timeWindowProfiles, Map<String,Object> parameters, List<Scope3EntityNine_Temp> scope3EntityNineTempList){

        //depots
        Map<String, Object> depot_map = new HashMap<>();
        depot_map.put("id",1);
        depot_map.put("depotId", "Depot_" + scope3EntityNineTempList.get(0).getSourceCity().toString());
        depot_map.put("country", scope3EntityNineTempList.get(0).getSourceCountry().toString());
        depot_map.put("state","");
        depot_map.put("postalCode", scope3EntityNineTempList.get(0).getSourceZipcode().toString());
        depot_map.put("city", scope3EntityNineTempList.get(0).getSourceCity().toString());
        depot_map.put("street", "");
        depots.add(depot_map);

        //vehicles
        Map<String , Object> vehicle_map = new HashMap<>();
        vehicle_map.put("id",1);
        vehicle_map.put("vehicleTypeId", "Standard");
        vehicle_map.put("availableVehicles", 1);
        vehicle_map.put("startDepot", depot_map.get("depotId").toString());
        vehicle_map.put("endDepot", depot_map.get("depotId").toString());
        vehicle_map.put("maxWeight", 35000);
        vehicle_map.put("maxVolume", 100);
        vehicle_map.put("maxPallets", 100);
        vehicle_map.put("speedFactor", 1);
        vehicle_map.put("fixed", 200);
        vehicle_map.put("perHour", 30);
        vehicles.add(vehicle_map);

        //timeWindowProfiles
        Map<String , Object> time_map = new HashMap<>();
        Date startDate = scope3EntityNineTempList.get(0).getConsignmentStartDate();
        Date endDate = scope3EntityNineTempList.get(0).getConsignmentReachDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        time_map.put("id", 1);
        time_map.put("timeWindowProfileId", "TW01");
        time_map.put("timeWindowProfileStart", dateFormat.format(startDate).toString());

        if (startDate.equals(endDate)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(endDate);
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            time_map.put("timeWindowProfileEnd", dateFormat.format(calendar.getTime()).toString());
        } else {
            time_map.put("timeWindowProfileEnd", dateFormat.format(endDate).toString());
        }
        timeWindowProfiles.add(time_map);

        //jobs
        for(int node = 0; node < scope3EntityNineTempList.size(); node++) {
            Map<String, Object> job_map = new HashMap<>();
            job_map.put("id", node + 1);
            job_map.put("orderId", "Store_" + String.valueOf(node) + "_TW01");
            job_map.put("country", scope3EntityNineTempList.get(node).getDestinationCountry().toString());
            job_map.put("state","");

            String postalCode = scope3EntityNineTempList.get(node).getDestinationZipcode().toString();

            if(postalCode.equalsIgnoreCase("(blank)") || postalCode.equals("-"))
                postalCode = "";
            job_map.put("postalCode", postalCode);

            job_map.put("city", scope3EntityNineTempList.get(node).getDestinationCity());
            job_map.put("street", scope3EntityNineTempList.get(node).getDestinationAddress());
            job_map.put("weight", scope3EntityNineTempList.get(node).getGoodsQuantity());
            job_map.put("pickupDelivery", "Delivery");
            job_map.put("depotId", depot_map.get("depotId").toString());
            job_map.put("vehicleTypeId", vehicle_map.get("vehicleTypeId").toString());
            job_map.put("timeWindowProfile", time_map.get("timeWindowProfileId").toString());

            jobs.add(job_map);
        }

        parameters.put("durationUnit","h");
    }

    void createReverseMilkrunRequestBody(ArrayList<Object> depots, ArrayList<Object> vehicles, ArrayList<Object> jobs, ArrayList<Object> timeWindowProfiles, Map<String,Object> parameters, List<Scope3EntityNine_Temp> scope3EntityNineTempList){

        //depots
        Map<String, Object> depot_map = new HashMap<>();
        depot_map.put("id",1);
        depot_map.put("depotId", "Depot_" + scope3EntityNineTempList.get(0).getSourceCity().toString());
        depot_map.put("latitude", Double.parseDouble(scope3EntityNineTempList.get(0).getSourceLatitude().toString()));
        depot_map.put("longitude", Double.parseDouble(scope3EntityNineTempList.get(0).getSourceLongitude().toString()));
        depots.add(depot_map);

        //vehicles
        Map<String , Object> vehicle_map = new HashMap<>();
        vehicle_map.put("id",1);
        vehicle_map.put("vehicleTypeId", "Standard");
        vehicle_map.put("availableVehicles", 1);
        vehicle_map.put("startDepot", depot_map.get("depotId").toString());
        vehicle_map.put("endDepot", depot_map.get("depotId").toString());
        vehicle_map.put("maxWeight", 35000);
//        vehicle_map.put("maxVolume", 100);
//        vehicle_map.put("maxPallets", 100);
        vehicle_map.put("speedFactor", 1);
        vehicle_map.put("fixed", 200);
        vehicle_map.put("perHour", 30);
        vehicles.add(vehicle_map);

        //timeWindowProfiles
        Map<String , Object> time_map = new HashMap<>();
        Date startDate = scope3EntityNineTempList.get(0).getConsignmentStartDate();
        Date endDate = scope3EntityNineTempList.get(0).getConsignmentReachDate();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        time_map.put("id", 1);
        time_map.put("timeWindowProfileId", "TW01");
        time_map.put("timeWindowProfileStart", dateFormat.format(startDate).toString());

        if (startDate.equals(endDate)) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(endDate);
            calendar.add(Calendar.DAY_OF_MONTH, 1);
            time_map.put("timeWindowProfileEnd", dateFormat.format(calendar.getTime()).toString());
        } else {
            time_map.put("timeWindowProfileEnd", dateFormat.format(endDate).toString());
        }
        timeWindowProfiles.add(time_map);

        //jobs
        for(int node = 0; node < scope3EntityNineTempList.size(); node++) {
            Map<String, Object> job_map = new HashMap<>();
            job_map.put("id", node + 1);
            job_map.put("orderId", "Store_" + String.valueOf(node) + "_TW01");
            job_map.put("latitude", Double.parseDouble(scope3EntityNineTempList.get(node).getDestinationLat().toString()));
            job_map.put("longitude", Double.parseDouble(scope3EntityNineTempList.get(node).getDestinationLong().toString()));
            job_map.put("weight", scope3EntityNineTempList.get(node).getGoodsQuantity());
            job_map.put("pickupDelivery", "Delivery");
            job_map.put("depotId", depot_map.get("depotId").toString());
            job_map.put("vehicleTypeId", vehicle_map.get("vehicleTypeId").toString());
            job_map.put("timeWindowProfile", time_map.get("timeWindowProfileId").toString());

            jobs.add(job_map);
        }

        parameters.put("durationUnit","h");
    }

    @Override
    public void get_milkrun_detail(List<Integer> milkrunSPResponse){

        for(Integer id : milkrunSPResponse) {
            try {
                List<Scope3EntityNine_Temp> scope3EntityNineTempList = scope3EntityNineRepository_temp.findByMilkrunId(id);

                Map<String, Object> requestBody = new HashMap<>();
                ArrayList<Object> depots = new ArrayList<Object>();
                ArrayList<Object> vehicles = new ArrayList<Object>();
                ArrayList<Object> jobs = new ArrayList<Object>();
                ArrayList<Object> timeWindowProfiles = new ArrayList<Object>();
                Map<String, Object> parameters = new HashMap<>();
                List<Integer> visitedStopIds = new ArrayList<>();

//                //payload for normal milkrun
//                createMilkrunRequestBody(depots, vehicles, jobs, timeWindowProfiles, parameters, scope3EntityNineTempList);

                //payload for reverse milkrun
                createReverseMilkrunRequestBody(depots, vehicles, jobs, timeWindowProfiles, parameters, scope3EntityNineTempList);

                JsonObject apiResponse = new JsonObject();

//                //code for calling normal milkrun
//                try {
//                        apiResponse = externalApiUtils.getMilkrunDetail(depots, vehicles, jobs, timeWindowProfiles, parameters);
//                }
//                catch (Exception ex1){
//                    log.error("Error calling milkrun api : Initiating first retry", ex1.getMessage());
//                    try{
//                        apiResponse = externalApiUtils.getMilkrunDetail(depots, vehicles, jobs, timeWindowProfiles, parameters);
//                    }
//                    catch (Exception ex2){
//                        log.error("Error calling first milkrun retry : Initiating second retry", ex2.getMessage());
//
//                        for(var obj : jobs){
//                            if(obj instanceof Map) {
//                                Map<String, Object> job = (Map<String , Object>) obj;
//                                job.put("street", "");
//                            }
//                        }
//
//                        apiResponse = externalApiUtils.getMilkrunDetail(depots, vehicles, jobs, timeWindowProfiles, parameters);
//
//                    }
//                }

                //code for calling reverse milkrun
                try {
                    apiResponse = externalApiUtils.getReverseMilkrunDetail(depots, vehicles, jobs, timeWindowProfiles, parameters);
                }
                catch (Exception ex1){
                    log.error("Error calling reverse milkrun api : Initiating first retry", ex1.getMessage());
                    try{
                        apiResponse = externalApiUtils.getReverseMilkrunDetail(depots, vehicles, jobs, timeWindowProfiles, parameters);
                    }
                    catch (Exception ex2){
                        log.error("Error calling reverse milkrun api : ", ex2.getMessage());
                        int count = 1;
                        for (int i = 0; i < scope3EntityNineTempList.size(); i++) {
                            Scope3EntityNine_Temp scope3EntityNineTemp = scope3EntityNineTempList.get(i);
                            scope3EntityNineTemp.setMilkrunsequence(count++); // or appropriate value if sequence is required
                            scope3EntityNineTemp.setMilkrunDistance(scope3EntityNineTemp.getNode2Node3Distance()); // or appropriate value
                            scope3EntityNineTemp.setMilkrunWeight(scope3EntityNineTemp.getGoodsQuantity()); // or appropriate value
                            scope3EntityNineTemp.setMilkrunStatus("failed");
                            scope3EntityNineTemp.setMilkrunStatusMsg("Route not exist within 4 km");
                            scope3EntityNineRepository_temp.save(scope3EntityNineTemp);
                        }
                    }
                }

                //process response;
                log.info("Milkrun id: " + String.valueOf(id));

                JsonArray routeDetails = apiResponse.get("routeDetails").getAsJsonArray();
                double pickupWeight = 0, current_weight = 0;
                List<Double> weights = new ArrayList<Double>(Collections.nCopies(scope3EntityNineTempList.size(), 0.0));
                double distance = 0;
                boolean isPrevStopNameBlank = false;
                int countPrevStopNameBlank = 0;
                int currentSequence = 0;

                for (JsonElement element : routeDetails) {
                    JsonObject obj = element.getAsJsonObject();

                    int sequence = obj.get("sequence").getAsInt();
                    if (sequence == 1) {
                        pickupWeight = obj.get("pickupWeight").getAsDouble();
                        continue;
                    }

                    String stopName = obj.get("stopName").getAsString();
                    if (stopName != null && !stopName.trim().isEmpty()) {
                        int stop_id = 0;
                        try{
                            stop_id = Integer.valueOf(stopName.trim().split("_")[1]);
                            visitedStopIds.add(stop_id);
                        }catch (Exception ex){
                            continue;
                        }

                        Scope3EntityNine_Temp scope3EntityNineTemp = scope3EntityNineTempList.get(stop_id);

                        if (!isPrevStopNameBlank)
                            distance = obj.get("distance").getAsDouble();

                        if (sequence == 2)
                            current_weight = pickupWeight;
                        else {
                            double previous_weights_sum = 0;
                            for (double w : weights)
                                previous_weights_sum += w;

                            current_weight = pickupWeight - previous_weights_sum;
                        }

                        weights.set(stop_id, obj.get("deliveryWeight").getAsDouble());

                        scope3EntityNineTemp.setMilkrunsequence(sequence - 1 - countPrevStopNameBlank);
                        scope3EntityNineTemp.setMilkrunDistance(distance);
                        scope3EntityNineTemp.setMilkrunWeight(current_weight);
                        scope3EntityNineTemp.setMilkrunStatus("success");

                        scope3EntityNineRepository_temp.save(scope3EntityNineTemp);

                        isPrevStopNameBlank = false;
                        currentSequence = sequence;

                    } else if (stopName.isEmpty()) {
                        //api response has one extra stop before the last stop, and we need to take distance from this extra stop for the last stop.
                        if (isPrevStopNameBlank)
                            distance += obj.get("distance").getAsDouble();
                        else
                            distance = obj.get("distance").getAsDouble();

                        isPrevStopNameBlank = true;
                        countPrevStopNameBlank++;
                    }
                }
                // Handle remaining records not in visitedStopIds
                for (int i = 0; i < scope3EntityNineTempList.size(); i++) {
                    if (!visitedStopIds.contains(i)) {
                        Scope3EntityNine_Temp scope3EntityNineTemp = scope3EntityNineTempList.get(i);
                        scope3EntityNineTemp.setMilkrunsequence(currentSequence++);
                        scope3EntityNineTemp.setMilkrunDistance(scope3EntityNineTemp.getNode2Node3Distance());
                        scope3EntityNineTemp.setMilkrunWeight(scope3EntityNineTemp.getGoodsQuantity());
                        scope3EntityNineTemp.setMilkrunStatus("skipped");
                        scope3EntityNineTemp.setMilkrunStatusMsg("vehicle capacity or time window is less");
                        scope3EntityNineRepository_temp.save(scope3EntityNineTemp);
                    }
                }
            }
            catch (Exception ex){
                log.error("Error in get_milkrun_detail method", ex);
                continue;
            }

        }
    }

    @Override
    public ResponseEntity<ResponseBody> save(String tenantId) throws FileNotFoundException {

        String message = null;
        ResponseEntity<ResponseBody> respose = null;
        CompletableFuture<ResponseEntity<ResponseBody>> futureResponse = null;
        CheckScopeNameFilter checkScopeNameFilter = new CheckScopeNameFilter();
        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;

        BlobContainerClient blobContainerClient = new BlobContainerClientBuilder().connectionString(constr)
                .containerName(accountName).buildClient();
        for (BlobItem iterable : blobContainerClient.listBlobs()) {
            List<String> scopeList = Arrays.asList(iterable.getName().split("/"));
            if (scopeList.contains(blobFolderName + "-" + Constants.Live) && scopeList.contains(tenantId)) {
                if (FilenameUtils.isExtension(iterable.getName(), "xlsx")) {
                    BlobClient blob = blobContainerClient.getBlobClient(iterable.getName());
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    blob.download(outputStream);
                    final byte[] bytes = outputStream.toByteArray();
                    InputStream targetStream = new ByteArrayInputStream(bytes);
                    String actualFileName = null;
                    if (scopeList.size() > 4) {
                        actualFileName = scopeList.get(4);
                    } else {
                        actualFileName = scopeList.get(3);
                    }
                    String referenceId = actualFileName.split("-")[0];
                    futureResponse = saveExcelsInDB(tenantId, message, checkScopeNameFilter, blobContainerClient, blob,
                            targetStream, tenantId, referenceId, null, null, null);
                }
            }
        }
        if (futureResponse != null) {
            // Wait for the future to complete and get the result
            respose = futureResponse.join(); // Or use futureResponse.get()
        } else {
            message = "Error! File not exist on live storage !!";
            respose = new ResponseEntity<>(new ResponseBody(AppConstants.FAILURE, message), HttpStatus.BAD_REQUEST);
        }

        return respose;
    }

    public CompletableFuture<ResponseEntity<ResponseBody>> saveExcelsInDB(String clientId, String messageStr,
                                                                          CheckScopeNameFilter checkScopeNameFilter, BlobContainerClient blobContainerClient, BlobClient blob,
                                                                          InputStream targetStream, String tenantId, String referenceId, String token, String mode, String transaction_date) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println(blob.getBlobName());
            String checkScopeName[] = blob.getBlobName().split("/");
            String scopename = checkScopeNameFilter.checkScopeName(checkScopeName);
            String deleteFile = blob.getBlobName();
            String sheetName;
            List<Row> rowList = null;
            Iterator<Row> iterator = null;
            try {
                XSSFWorkbook workbook = new XSSFWorkbook(targetStream);
                XSSFSheet sheet = workbook.getSheetAt(0);
                sheetName = sheet.getSheetName();

                Iterator<Row> rows = sheet.iterator();
                Row header = null;
                if (rows.hasNext()) {
                    header = rows.next();
                }

                String pathName = blob.getBlobName();
                String[] stringArray = pathName.split("/");
                String filename = stringArray[stringArray.length - 1];

                BlobClient blobArchive = blobContainerClient.getBlobClient(blob.getBlobName());
                ByteArrayOutputStream outputStreamArchive = new ByteArrayOutputStream();
                blobArchive.download(outputStreamArchive);
                final byte[] bytesArchive = outputStreamArchive.toByteArray();
                InputStream targetStreamArchive = new ByteArrayInputStream(bytesArchive);
                String[] splitFilename = filename.replace(".", ",").split(",");
                BlobClient blobClientArchive = blobContainerClient
                        .getBlobClient(blobFolderName + "-" + Constants.Archive + "/" + clientId + "/" + scopename + "/"
                                + splitFilename[0] + "." + splitFilename[1]);

                long uniqueRecords = 0;
                Map<String,Integer> totalRows = new HashMap<String,Integer>();
                totalRows.put("duplicateCount",0);

                switch (scopename) {

                    case "scope1":
                        rowList = carbnonxScope1Service.scope1EntitySetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope1Service.scope1EntitySetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();

                        break;
                    case "scope2":
                        rowList = carbnonxScope2Service.scope2EntitySetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again save for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope2Service.scope2EntitySetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-1":
                        rowList = carbnonxScope3Service.scope3EntityOneSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityOneSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-2":
                        rowList = carbnonxScope3Service.scope3EntityTwoSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityTwoSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-3":
                        rowList = carbnonxScope3Service.scope3EntityThreeSetter(messageStr, rowList, sheet, rows, tenantId);

                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityThreeSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-4":
                        rowList = carbnonxScope3Service.scope3EntityFourSetter(messageStr, rowList, sheet, rows, tenantId);

                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityFourSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-5":
                        rowList = carbnonxScope3Service.scope3EntityFiveSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityFiveSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-6":
                        rowList = carbnonxScope3Service.scope3EntitySixSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntitySixSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-7":
                        rowList = carbnonxScope3Service.scope3EntitySevenSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntitySevenSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-8":
                        rowList = carbnonxScope3Service.scope3EntityEightSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityEightSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }
                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();

                        break;

                    case "scope3/s3-9":
                        //get month and year from sheet
                        Map<String, Integer> yearMonth = new HashMap<String, Integer>();
                        List<String> modes = new ArrayList<>();
                        carbnonxScope3Service.getParamsFromSheet(sheet, yearMonth, modes);

                        carbnonxScope3Service.deleteTable_Scope3Entity9_temp(yearMonth, modes);
                        rowList = carbnonxScope3Service.scope3EntityNineSetter(messageStr, rowList, sheet, rows, tenantId, totalRows);
                        iterator = rowList.iterator();
                        rows = iterator;

                        //uniqueRecords = totalRows.get("totalCount");

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 0; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityNineSetter(messageStr, rowList, sheet, rows, tenantId, totalRows);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        //uniqueRecords-= totalRows.get("duplicateCount");

                        Optional<StructureSheetStatus> structureSheetStatus = structureSheetStatusRepository.findByReferenceId(referenceId);
                        if (structureSheetStatus.isPresent()) {
                            StructureSheetStatus existing = structureSheetStatus.get();
                            existing.setProcessed(true);
                            //existing.setUniqueRow(uniqueRecords);
                            existing.setUpdatedAt(System.currentTimeMillis() / 1000);
                            structureSheetStatusRepository.save(existing);
                        }

//                        try {
//                            call_get_milkrun_mapping(yearMonth, modes);
//
//                            List<Integer> milkrunSPResponse = findMaxMilkrunId(yearMonth, modes);
//                            get_milkrun_detail(milkrunSPResponse);
//
//                            callSP_store_scope3entity9_data(yearMonth, modes);
//
////                        //uniqueRecords = scope3EntityNineRepository.count();
////                        if(structureSheetStatus.isPresent()) {
////                            StructureSheetStatus existing = structureSheetStatus.get();
////                            //existing.setUniqueRow(uniqueRecords);
////                            structureSheetStatusRepository.save(existing);
////                        }
//                        }
//                        catch (Exception ex){
//                            log.error("Error calling SP", ex);
//                        }
//
//                        // File move to archive folder
//                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
//                        blobContainerClient.getBlobClient(deleteFile).delete();

                        try {
                            call_get_milkrun_mappingAsync(yearMonth, modes)
                                    .thenComposeAsync(milkrunSPResponse -> findMaxMilkrunIdAsync(yearMonth, modes))
                                    .thenComposeAsync(milkrunSPResponse -> get_milkrun_detailAsync(milkrunSPResponse))
                                    .thenComposeAsync(nil -> callSP_store_scope3entity9_dataAsync(yearMonth, modes))
                                    .thenApplyAsync(response -> {
                                        // File move to archive folder
                                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                                        //blobContainerClient.getBlobClient(deleteFile).delete();
                                        callingDataProcessingAPI(token, mode, transaction_date);
                                        String message = "Data has been saved successfully!!";
                                        return new ResponseEntity<>(new ResponseBody(AppConstants.SUCCESS, message), HttpStatus.OK);
                                    }).join(); // Wait for CompletableFuture chain to complete
                        } catch (Exception ex) {
                            log.error("Error calling SP", ex);
                        }
                        break;

                    case "scope3/s3-10":
                        rowList = carbnonxScope3Service.scope3EntityTenSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityNineSetter(messageStr, rowList, sheet, rows, tenantId, totalRows);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-11":
                        rowList = carbnonxScope3Service.scope3EntityElevenSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityElevenSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-12":
                        rowList = carbnonxScope3Service.scope3EntityTwelveSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityTwelveSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-13":
                        rowList = carbnonxScope3Service.scope3EntityThirteenSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityThirteenSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-14":
                        rowList = carbnonxScope3Service.scope3EntityFourteenSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityFourteenSetter(messageStr, rowList, sheet, rows, tenantId);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;
                    case "scope3/s3-15":
                        rowList = carbnonxScope3Service.scope3EntityFifteenSetter(messageStr, rowList, sheet, rows, tenantId);
                        iterator = rowList.iterator();
                        rows = iterator;

                        // Try to again for failed record
                        if (!rowList.isEmpty()) {
                            for (int i = 1; i <= 2; i++) {
                                carbnonxScope3Service.scope3EntityNineSetter(messageStr, rowList, sheet, rows, tenantId, totalRows);
                            }
                            rowListFaildRecordWorkbookCreationAndUpload(clientId, blobContainerClient, sheetName, rowList,
                                    header, scopename, filename);
                        }

                        // File move to archive folder
                        blobClientArchive.upload(targetStreamArchive, bytesArchive.length, true);
                        blobContainerClient.getBlobClient(deleteFile).delete();
                        break;

                    default:
                        break;
                }

                workbook.close();
            } catch (IOException e) {
                System.out.println(e);
                String message = "Error! data not saved !!";
                return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message),
                        HttpStatus.BAD_REQUEST);
            }
            catch (Exception ex){
                String message = "Error! data not saved !!";
                return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message),
                        HttpStatus.BAD_REQUEST);
            }
            String message = "Data has been saved successfully!!";
            return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.SUCCESS, message), HttpStatus.OK);
        });
    }

    public void rowListFaildRecordWorkbookCreationAndUpload(String clientId, BlobContainerClient blobContainerClient,
                                                            String sheetName, List<Row> rowList, Row header, String scopename, String filename)
            throws FileNotFoundException, IOException {
        if (!rowList.isEmpty()) {

            // create a workbook for failed record
            XSSFWorkbook workbookFailed = new XSSFWorkbook();
            XSSFSheet sheetFailed = workbookFailed.createSheet(sheetName);

            // Populate the sheet with data from the DTO list
            int rowNum = 1;
            Row sheetRowFailed = null;
            sheetRowFailed = sheetFailed.createRow(0);

            for (int i = 1; i < header.getLastCellNum(); i++) {
                sheetRowFailed.createCell(i).setCellValue(String.valueOf(header.getCell(i)));
            }

            for (Row row : rowList) {
                sheetRowFailed = sheetFailed.createRow(rowNum++);

                for (int i = 1; i < row.getLastCellNum(); i++) {
                    sheetRowFailed.createCell(i).setCellValue(String.valueOf(row.getCell(i)));
                }
            }

            String tmpdir = System.getProperty("java.io.tmpdir");
            File f = new File(tmpdir + "workbook1.xlsx");
            f.delete();

            FileOutputStream outputStream11 = new FileOutputStream(tmpdir + "workbook1.xlsx");
            workbookFailed.write(outputStream11);
            workbookFailed.close();

            // Write the workbook to a file
            String[] splitFilename = filename.replace(".", ",").split(",");
            BlobClient blobClientFailed = blobContainerClient
                    .getBlobClient(blobFolderName + "-" + Constants.Failed + "/" + clientId + "/" + scopename + "/"
                            + splitFilename[0] + "-" + (System.currentTimeMillis() / 1000) + "." + splitFilename[1]);
            // Specify the Path of the Excel file
            String path = tmpdir + "workbook1.xlsx";
            File excelFile = new File(path);

            // Create an input stream from the file
            InputStream inputStreamFailed = new FileInputStream(excelFile);
            blobClientFailed.upload(inputStreamFailed, excelFile.length(), true);
        }
    }

    public static int getNumberOfNonEmptyCells(XSSFSheet sheet, int columnIndex) {
        int numOfNonEmptyCells = 0;
        for (int i = 0; i <= sheet.getLastRowNum(); i++) {
            XSSFRow row = sheet.getRow(i);
            if (row != null) {
                XSSFCell cell = row.getCell(columnIndex);
                if (cell != null && cell.getCellType() != CellType.BLANK) {
                    numOfNonEmptyCells++;
                }
            }
        }
        return numOfNonEmptyCells;
    }

    public static long getInputStreamSize(InputStream inputStream) throws IOException {
        byte[] buffer = new byte[4096];
        long size = 0;
        int bytesRead;
        while ((bytesRead = inputStream.read(buffer)) != -1) {
            size += bytesRead;
        }
        return size;
    }

    @Override
    public ApiResponse getAllExcelData(Integer pageIdex, Integer pageSize, String sortBy, String sortDir, long createdDate, String clientId,
                                       Integer scopeId, Integer entityId, String[] entityIdArr, Integer idsAfter, Map<String, String> searchParam) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable p = PageRequest.of(pageIdex, pageSize, sort);

        ApiResponse apiResponse = new ApiResponse();

        int size = 0;
        if (entityIdArr != null) {
            size = entityIdArr.length;
        } else {
            size = 0;
        }

        if (size > 100) {

            apiResponse.setResult(null);
            apiResponse.setSuccess(false);
            apiResponse.setStatusCode(AppConstants.FAILURE);
            apiResponse.setMessage("Limit more then 100");

            return apiResponse;
        }

        String entityName = "";
        if (entityId != null && entityId > 0 && entityId <= 15) {
            entityName = CarbonXUtils.getEntityName(scopeId, entityId);
        } else if (scopeId != null && scopeId > 0 && scopeId <= 2) {
            entityName = CarbonXUtils.getEntityName(scopeId, 0);
        }

        if (entityName.equalsIgnoreCase(Constants.SHEET_S1)) {
            carbnonxScope1Service.scope1EntityResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S2)) {
            carbnonxScope2Service.scope2EntityResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_1)) {
            carbnonxScope3Service.scope3EntityOneResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_2)) {
            carbnonxScope3Service.scope3EntityTwoResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_3)) {
            carbnonxScope3Service.scope3EntityThreeResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_4)) {
            carbnonxScope3Service.scope3EntityFourResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_5)) {
            carbnonxScope3Service.scope3EntityFiveResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_6)) {
            carbnonxScope3Service.scope3EntitySixResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_7)) {
            carbnonxScope3Service.scope3EntitySevenResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_8)) {
            carbnonxScope3Service.scope3EntityEightResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_9)) {
            carbnonxScope3Service.scope3EntityNineResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr, idsAfter, searchParam);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_10)) {
            carbnonxScope3Service.scope3EntityTenResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_11)) {
            carbnonxScope3Service.scope3EntityElevenResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_12)) {
            carbnonxScope3Service.scope3EntityTwelveResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_13)) {
            carbnonxScope3Service.scope3EntityThirteenResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_14)) {
            carbnonxScope3Service.scope3EntityFourteenResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        } else if (entityName.equalsIgnoreCase(Constants.SHEET_S3_15)) {
            carbnonxScope3Service.scope3EntityFifteenResponse(p, apiResponse, createdDate, clientId, scopeId, entityId,
                    entityIdArr);
        }

        return apiResponse;
    }

    @Override
    public ResponseBody uploadFile(String clientId, Integer scopeId, Integer entityId, String filePath,
                                   MultipartFile data) {
        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;
        BlobContainerClient blobContainerClient = new BlobContainerClientBuilder().connectionString(constr)
                .containerName(accountName).buildClient();
        String message, finalPath, scopePath = "";
        try {
            if (FilenameUtils.isExtension(data.getOriginalFilename(), "xlsx")) {
                if (StringUtils.isBlank(filePath)) {
                    if ((clientId != null && scopeId != null) && (scopeId > 0 && scopeId <= 3)) {
                        scopePath = CarbonXUtils.getEntityName(scopeId, entityId);
                        if (StringUtils.isBlank(scopePath)) {
                            message = "Entity must have a valid value !!";
                            return new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message);
                        }
                        finalPath = blobFolderName + "-" + Constants.Live + "/" + clientId + "/" + scopePath;
                        /*
                         * if (entityId == null || entityId <= 0) { scopePath =
                         * CarbonXUtils.getEntityNameByScope(scopeId); finalPath = Constants.Carbonx +
                         * "-" + Constants.Live + "/" + clientId + "/" + scopePath; } else if (entityId
                         * > 0 && entityId <= 15) { scopePath = CarbonXUtils.getEntityName(scopeId,
                         * entityId); finalPath = Constants.Carbonx + "-" + Constants.Live + "/" +
                         * clientId + "/" + scopePath; } else { message = "Entity Missing !!"; return
                         * new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message); }
                         */
                    } else {
                        message = "Client Id Or Scope Id Missing !!";
                        return new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message);
                    }
                } else
                    finalPath = filePath;
            } else {
                message = "Error!! Only xlsx's file Supported";
                return new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message);
            }

            if (!StringUtils.isBlank(finalPath)) {
                BlobClient cl = blobContainerClient.getBlobClient(finalPath + "/" + data.getOriginalFilename());
                cl.upload(data.getInputStream(), data.getSize(), true);
            } else {
                message = "Parameter Missing Please Check !!";
                return new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message);
            }
        } catch (Exception e) {
            message = "Something went wrong, please try again later !!";
            return new ResponseBody(AppConstants.FAILURE, message);
        }
        message = "Uploaded the file successfully !!!";
        return new ResponseBody(AppConstants.SUCCESS, message);
    }

    @Override
    public ResponseEntity<ResponseBody> fileSaveWithPath(String filePath, String token, String mode, String transaction_date) {
        String message = null;
        String blobPath = null;
        ResponseEntity<ResponseBody> respose = null;
        CompletableFuture<ResponseEntity<ResponseBody>> futureResponse = null;
        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;
        if (StringUtils.isNotBlank(filePath)) {
            if (FilenameUtils.isExtension(filePath, "xlsx")) {
                BlobContainerClient blobContainerClient = new BlobContainerClientBuilder().connectionString(constr)
                        .containerName(accountName).buildClient();
                String[] parts = filePath.split("/", 2);
                if (parts.length > 1) {
                    blobPath = parts[1];
                } else {
                    blobPath = "/";
                }
                Boolean isblobExist = blobContainerClient.getBlobClient(blobPath).exists();
                if (isblobExist) {
                    BlobClient blob = blobContainerClient.getBlobClient(blobPath);
                    //System.out.println(blob.getBlobName());
                    String clientId = blobPath.split("/")[1];
                    CheckScopeNameFilter checkScopeNameFilter = new CheckScopeNameFilter();
                    List<String> scopeList = Arrays.asList(filePath.split("/"));
                    if (scopeList.contains(blobFolderName + "-" + Constants.Live) && scopeList.contains(clientId)) {
                        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                        blob.download(outputStream);
                        final byte[] bytes = outputStream.toByteArray();
                        InputStream targetStream = new ByteArrayInputStream(bytes);
                        //System.out.println(targetStream);
                        String actualFileName = null;
                        if (scopeList.size() > 5) {
                            actualFileName = scopeList.get(5);
                        } else {
                            actualFileName = scopeList.get(4);
                        }
                        String referenceId = actualFileName.split("-")[5].split("\\.")[0];
                        futureResponse = saveExcelsInDB(clientId, message, checkScopeNameFilter, blobContainerClient, blob,
                                targetStream, clientId, referenceId, token, mode, transaction_date);
                        if (futureResponse != null) {
                            // Wait for the future to complete and get the result
                            respose = futureResponse.join(); // Or use futureResponse.get()
                        }
                    } else {
                        message = "Error! File is Not Correct !!";
                        log.info(message);
                        return new ResponseEntity<ResponseBody>(
                                new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message), HttpStatus.BAD_REQUEST);
                    }
                } else {
                    message = "Error! File is not Exist in Live Storage !!";
                    log.info(message);
                    return new ResponseEntity<ResponseBody>(
                            new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message), HttpStatus.BAD_REQUEST);
                }
            } else {
                message = "Error! File is not Excel Formate !!";
                log.info(message);
                return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message),
                        HttpStatus.BAD_REQUEST);
            }
        } else {
            message = "Error! File path is Empty !!";
            log.info(message);
            return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message),
                    HttpStatus.BAD_REQUEST);
        }
        log.info("File uploaded to database successfully");
        return respose;
    }

    @Override
    public ByteArrayInputStream downloadScopesData(String tableName, Integer pageIdex, Integer pageSize, String sortBy,
                                                   String sortDir) throws IOException, SQLException {
        PreparedStatement pstmt = null;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet(tableName);
        Connection conn = connectDatabase();

        if (pageIdex != null && pageSize != null) {
            Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
            Pageable pageable = PageRequest.of(pageIdex, pageSize, sort);
            long offset = pageable.getOffset();
            int intOffset = (int) offset;
            int intPageSize = pageable.getPageSize();
            pstmt = conn.prepareStatement(
                    "SELECT * FROM " + tableName + " ORDER BY " + sortBy + " " + sortDir + " LIMIT ? OFFSET ?");
            pstmt.setInt(1, intPageSize);
            pstmt.setInt(2, intOffset);
        } else {
            pstmt = conn.prepareStatement("SELECT * FROM " + tableName);
        }

        pstmt.setFetchSize(10000);
        ResultSet rs = pstmt.executeQuery();

        ResultSetMetaData metadata = rs.getMetaData();
        int columnCount = metadata.getColumnCount();

        Row headerRow = sheet.createRow(0); // Start with row 0

        for (int i = 1; i <= columnCount; i++) {
            String columnName = metadata.getColumnName(i);
            Cell cell = headerRow.createCell(i - 1);
            cell.setCellValue(columnName);
            ((SXSSFSheet) sheet).trackColumnForAutoSizing(i - 1);
        }

        int rowNum = 1;
        while (rs.next()) {
            Row row = sheet.createRow(rowNum++);
            for (int i = 1; i <= columnCount; i++) {
                Object value = rs.getObject(i);
                Cell cell = row.createCell(i - 1);
                if (value != null) {
                    cell.setCellValue(value.toString());
                }
            }

            // Flush rows to the output stream every 1000 rows
            if (rowNum % 1000 == 0) {
                ((SXSSFSheet) sheet).flushRows(1000);
            }
        }

        // Auto-size all columns
        for (int i = 0; i < columnCount; i++) {
            sheet.autoSizeColumn(i);
        }

        // Dispose of resources and close the connection
        rs.close();
        pstmt.close();
        conn.close();

        workbook.write(out);
        workbook.dispose();
        out.close();
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }

    @Override
    public ByteArrayInputStream downloadVehicleMasterData(List<VehicleMaster> dataList)
            throws IOException, SQLException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet("VehicleMaster");

        int batchSize = 1000;
        int rowIndex = 0;
        int batchIndex = 0;
        int startRowIndex = rowIndex;
        int count = 0;
        Row headerRow = sheet.createRow(rowIndex++);
        headerRow.createCell(count++).setCellValue("Id");
        headerRow.createCell(count++).setCellValue("Transporter Name");
        headerRow.createCell(count++).setCellValue("Transporter ID");
        headerRow.createCell(count++).setCellValue("Vehicle Number");
        headerRow.createCell(count++).setCellValue("Fleet Ownership");
        headerRow.createCell(count++).setCellValue("Fuel Type");
        headerRow.createCell(count++).setCellValue("Fuel Name");
        headerRow.createCell(count++).setCellValue("Fuel Economy");
        headerRow.createCell(count++).setCellValue("Defra Vehicle Type");
        headerRow.createCell(count++).setCellValue("Defra Vehicle Category");
        headerRow.createCell(count++).setCellValue("Defra Vehicle Sub-Category");
        headerRow.createCell(count++).setCellValue("Defra Vehicle Fuel");
        headerRow.createCell(count++).setCellValue("Defra Vehicle Load");
        headerRow.createCell(count++).setCellValue("EPA Vehicle Type");
        headerRow.createCell(count++).setCellValue("EPA Vehicle Fuel");
        headerRow.createCell(count++).setCellValue("Vehicle Year");
        headerRow.createCell(count++).setCellValue("Battery Powered");
        headerRow.createCell(count++).setCellValue("Route Name");
        headerRow.createCell(count++).setCellValue("Route ID");
        headerRow.createCell(count++).setCellValue("Cases");
        headerRow.createCell(count++).setCellValue("Cartoons");
        headerRow.createCell(count++).setCellValue("Pallets");
        headerRow.createCell(count++).setCellValue("Boxes");
        headerRow.createCell(count++).setCellValue("Misc");
        headerRow.createCell(count++).setCellValue("Volumetric Details");
        headerRow.createCell(count++).setCellValue("Tonnage Capacity");
        headerRow.createCell(count++).setCellValue("Network ID");
        headerRow.createCell(count++).setCellValue("Bu ID");
        headerRow.createCell(count++).setCellValue("Team ID");
        headerRow.createCell(count++).setCellValue("Cost of Utilisation");
        headerRow.createCell(count++).setCellValue("Make & Model");
        headerRow.createCell(count++).setCellValue("Engine Capacity");
        headerRow.createCell(count++).setCellValue("Max Distance per Day");
        headerRow.createCell(count++).setCellValue("Max Trips Per Day");
        headerRow.createCell(count++).setCellValue("Mode of Transport");
        // Use a batch insert to write the data to the Excel file
        for (VehicleMaster data : dataList) {
            if (batchIndex == 0) {
                // Create a new batch
                startRowIndex = rowIndex;
                batchIndex++;
            }

            // Create a new row for the data
            int temp = 0;
            Row row = sheet.createRow(rowIndex++);

            row.createCell(temp++).setCellValue(data.getId());
            row.createCell(temp++).setCellValue(data.getTransporterName());
            row.createCell(temp++).setCellValue(data.getTransporterId());
            row.createCell(temp++).setCellValue(data.getVehicleNumber());
            row.createCell(temp++).setCellValue(data.getFleetOwnership());
            row.createCell(temp++).setCellValue(data.getFuelType());
            row.createCell(temp++).setCellValue(data.getFuelName());
            row.createCell(temp++).setCellValue(data.getFuelEconomy());
            row.createCell(temp++).setCellValue(data.getDefraVehicleType());
            row.createCell(temp++).setCellValue(data.getDefraVehicleCategory());
            row.createCell(temp++).setCellValue(data.getDefraVehicleSubCategory());
            row.createCell(temp++).setCellValue(data.getDefraVehicleFuel());
            row.createCell(temp++).setCellValue(data.getDefraVehicleLoad());
            row.createCell(temp++).setCellValue(data.getEpaVehicleType());
            row.createCell(temp++).setCellValue(data.getEpaVehicleFuel());
            row.createCell(temp++).setCellValue(data.getVehicleYear());
            row.createCell(temp++).setCellValue(data.getBatteryPowered());
            row.createCell(temp++).setCellValue(data.getRouteName());
            row.createCell(temp++).setCellValue(data.getRouteId());
            row.createCell(temp++).setCellValue(data.getCases());
            row.createCell(temp++).setCellValue(data.getCartoons());
            row.createCell(temp++).setCellValue(data.getPallets());
            row.createCell(temp++).setCellValue(data.getBoxes());
            row.createCell(temp++).setCellValue(data.getMisc());
            row.createCell(temp++).setCellValue(data.getVolumetricDetails());
            row.createCell(temp++).setCellValue(data.getTonnageCapacity());
            row.createCell(temp++).setCellValue(data.getNetworkId());
            row.createCell(temp++).setCellValue(data.getBuId());
            row.createCell(temp++).setCellValue(data.getTeamId());
            row.createCell(temp++).setCellValue(data.getCostOfUtilisation());
            row.createCell(temp++).setCellValue(data.getMakeAndModel());
            row.createCell(temp++).setCellValue(data.getEngineCapacity());
            row.createCell(temp++).setCellValue(data.getMaxDistancePerDay());
            row.createCell(temp++).setCellValue(data.getMaxTripsPerDay());
            row.createCell(temp++).setCellValue(data.getModeOfTransport());
            if (batchIndex == batchSize) {
                // Flush the batch to the Excel file
                ((SXSSFSheet) sheet).flushRows(batchSize);
                // Delete the rows in the batch to clear them from memory
                sheet.shiftRows(startRowIndex + batchSize, rowIndex - 1, -batchSize);
                // Reset the batch index
                batchIndex = 0;
            }
        }
        // Flush the remaining batch to the Excel file
        ((SXSSFSheet) sheet).flushRows(batchSize);

        workbook.write(out);
        workbook.dispose();
        out.close();
        workbook.close();
        return new ByteArrayInputStream(out.toByteArray());
    }

    public ByteArrayInputStream downloadScope3EntityNineData(List<Scope3EntityNine> dataList) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        SXSSFWorkbook workbook = new SXSSFWorkbook();
        Sheet sheet = workbook.createSheet("Scope3EntityNine");

        int rowIndex = 0;

        // Create the header row
        Row headerRow = sheet.createRow(rowIndex++);
        String[] headers = {
                "ID", "Region", "Region Name", "Country", "BU ID", "BU Name", "Team ID",
                "Team Name", "Activity", "Sub-Activity", "Reference ID",
                "Transportation & Distribution Type", "Consignment Start Date",
                "Consignment Reach Date", "Transaction Date", "Network ID", "Lane ID",
                "Goods Quantity", "Goods Quantity Unit", "Goods Volume", "Goods Volume Unit",
                "Source Location ID", "Source Name", "Source Address", "Source City",
                "Source Country", "Source Region", "Source Zipcode", "Source Latitude",
                "Source Longitude", "Source Node2 Mode", "Source Node2 Vehicle Category",
                "Source Node2 Vehicle Load", "Source Node2 Vehicle Distance Type",
                "Source Node2 Vehicle ID", "Source Node2 Fuel Name", "Source Node2 Fuel Type",
                "Source Node2 Fuel Quantity", "Source Node2 Fuel Quantity Unit",
                "Source Node2 Fuel Consumption", "Source Node2 Fuel Economy",
                "Source Node2 Distance", "Source Node2 Distance Unit", "Source Node2 Cost",
                "Source Node2 Cost Unit", "Node2 Location ID", "Node2 Name", "Node2 Address",
                "Node2 City", "Node2 Country", "Node2 Region", "Node2 Zipcode",
                "Node2 Latitude", "Node2 Longitude", "Node2 Node3 Mode",
                "Node2 Node3 Vehicle Category", "Node2 Node3 Vehicle Load",
                "Node2 Node3 Vehicle Distance Type", "Node2 Node3 Vehicle ID",
                "Node2 Node3 Fuel Name", "Node2 Node3 Fuel Type", "Node2 Node3 Fuel Quantity",
                "Node2 Node3 Fuel Quantity Unit", "Node2 Node3 Fuel Consumption",
                "Node2 Node3 Fuel Economy", "Node2 Node3 Distance",
                "Node2 Node3 Distance Unit", "Node2 Node3 Cost", "Node2 Node3 Cost Unit",
                "Node3 Location ID", "Node3 Name", "Node3 Address", "Node3 City",
                "Node3 Country", "Node3 Region", "Node3 Zipcode", "Node3 Latitude",
                "Node3 Longitude", "Node3 Destination Mode", "Node3 Destination Vehicle Category",
                "Node3 Destination Vehicle Load", "Node3 Destination Vehicle Distance Type",
                "Node3 Destination Vehicle ID", "Node3 Destination Fuel Name",
                "Node3 Destination Fuel Type", "Node3 Destination Fuel Quantity",
                "Node3 Destination Fuel Quantity Unit", "Node3 Destination Fuel Consumption",
                "Node3 Destination Fuel Economy", "Node3 Destination Distance",
                "Node3 Destination Distance Unit", "Node3 Destination Cost",
                "Node3 Destination Cost Unit", "Destination Location ID", "Destination Name",
                "Destination Address", "Destination City", "Destination Country",
                "Destination Region", "Destination Zipcode", "Destination Latitude",
                "Destination Longitude", "Source Activity", "Destination Activity",
                "Movement Type", "Total Cost", "Total Cost Unit", "Emissions Source Node2",
                "Emissions Node2 Node3", "Emissions Node4 Destination", "Total Emission",
                "Data Date", "Client ID", "Method Name", "Create Date", "Accuracy",
                "Carrier", "Source Continent", "Destination Continent", "Destination Country Name",
                "Month Selected", "Year Selected", "Milkrun ID", "Milkrun Sequence",
                "Milkrun Distance", "Milkrun Weight", "Aggregation Count"
        };

        for (int i = 0; i < headers.length; i++) {
            headerRow.createCell(i).setCellValue(headers[i]);
        }

        // Now fill the data rows
        for (Scope3EntityNine data : dataList) {
            Row row = sheet.createRow(rowIndex++);

            int colIndex = 0;
            row.createCell(colIndex++).setCellValue(safeString(data.getId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getRegion()));
            row.createCell(colIndex++).setCellValue(safeString(data.getRegionName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getCountry()));
            row.createCell(colIndex++).setCellValue(data.getBuID() != null ? data.getBuID().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getBuName()));
            row.createCell(colIndex++).setCellValue(data.getTeamID() != null ? data.getTeamID().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getTeamName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getActivity()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSubActivity()));
            row.createCell(colIndex++).setCellValue(safeString(data.getReferenceId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getTransportationAndDistributionType()));
            row.createCell(colIndex++).setCellValue(data.getConsignmentStartDate() != null ? data.getConsignmentStartDate().toString() : "");
            row.createCell(colIndex++).setCellValue(data.getConsignmentReachDate() != null ? data.getConsignmentReachDate().toString() : "");
            row.createCell(colIndex++).setCellValue(data.getTransactionDate() != null ? data.getTransactionDate().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNetworkId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getLaneId()));
            row.createCell(colIndex++).setCellValue(data.getGoodsQuantity() != null ? data.getGoodsQuantity().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getGoodsQuantityUnit()));
            row.createCell(colIndex++).setCellValue(data.getGoodsVolume() != null ? data.getGoodsVolume().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getGoodsVolumeUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceLocationId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceAddress()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceCity()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceCountry()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceRegion()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceZipcode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceLatitude()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceLongitude()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2Mode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2VehicleCategory()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2VehicleLoad()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2VehicleDistanceType()));
            row.createCell(colIndex++).setCellValue(data.getSourceNode2VehicleId() != null ? data.getSourceNode2VehicleId().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2FuelName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2FuelType()));
            row.createCell(colIndex++).setCellValue(data.getSourceNode2FuelQuantity() != null ? data.getSourceNode2FuelQuantity().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2FuelQuantityUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2FuelConsumption()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2FuelEconomy()));
            row.createCell(colIndex++).setCellValue(data.getSourceNode2Distance() != null ? data.getSourceNode2Distance().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2DistanceUnit()));
            row.createCell(colIndex++).setCellValue(data.getSourceNode2Cost() != null ? data.getSourceNode2Cost().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceNode2CostUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2LocationId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Name()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Address()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2City()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Country()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Region()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Zipcode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Latitude()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Longitude()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3Mode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3VehicleCategory()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3VehicleLoad()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3VehicleDistanceType()));
            row.createCell(colIndex++).setCellValue(data.getNode2Node3VehicleId() != null ? data.getNode2Node3VehicleId().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3FuelName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3FuelType()));
            row.createCell(colIndex++).setCellValue(data.getNode2Node3FuelQuantity() != null ? data.getNode2Node3FuelQuantity().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3FuelQuantityUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3FuelConsumption()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3FuelEconomy()));
            row.createCell(colIndex++).setCellValue(data.getNode2Node3Distance() != null ? data.getNode2Node3Distance().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3DistanceUnit()));
            row.createCell(colIndex++).setCellValue(data.getNode2Node3Cost() != null ? data.getNode2Node3Cost().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode2Node3CostUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3LocationId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Name()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Address()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3City()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Country()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Region()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Zipcode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Latitude()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3Longitude()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationMode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationVehicleCategory()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationVehicleLoad()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationVehicleDistanceType()));
            row.createCell(colIndex++).setCellValue(data.getNode3DestinationVehicleId() != null ? data.getNode3DestinationVehicleId().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationFuelName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationFuelType()));
            row.createCell(colIndex++).setCellValue(data.getNode3DestinationFuelQuantity() != null ? data.getNode3DestinationFuelQuantity().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationFuelQuantityUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationFuelConsumption()));
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationFuelEconomy()));
            row.createCell(colIndex++).setCellValue(data.getNode3DestinationDistance() != null ? data.getNode3DestinationDistance().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationDistanceUnit()));
            row.createCell(colIndex++).setCellValue(data.getNode3DestinationCost() != null ? data.getNode3DestinationCost().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getNode3DestinationCostUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationLocationId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationAddress()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationCity()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationCountry()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationRegion()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationZipcode()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationLat()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationLong()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceActivity()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationActivity()));
            row.createCell(colIndex++).setCellValue(safeString(data.getMovementType()));
            row.createCell(colIndex++).setCellValue(safeString(data.getTotalCost()));
            row.createCell(colIndex++).setCellValue(safeString(data.getTotalCostUnit()));
            row.createCell(colIndex++).setCellValue(safeString(data.getEmissionsSourceNode2()));
            row.createCell(colIndex++).setCellValue(safeString(data.getEmissionsNode2Node3()));
            row.createCell(colIndex++).setCellValue(safeString(data.getEmissionsNode4Destination()));
            row.createCell(colIndex++).setCellValue(safeString(data.getTotalEmission()));
            row.createCell(colIndex++).setCellValue(data.getDataDate() != null ? data.getDataDate().toString() : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getClientId()));
            row.createCell(colIndex++).setCellValue(safeString(data.getMethodName()));
            row.createCell(colIndex++).setCellValue(data.getCreateDate() > 0 ? Long.toString(data.getCreateDate()) : "");
            row.createCell(colIndex++).setCellValue(safeString(data.getAccuracy()));
            row.createCell(colIndex++).setCellValue(safeString(data.getCarrier()));
            row.createCell(colIndex++).setCellValue(safeString(data.getSourceContinent()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationContinent()));
            row.createCell(colIndex++).setCellValue(safeString(data.getDestinationCountryName()));
            row.createCell(colIndex++).setCellValue(safeString(data.getMonthSelected()));
            row.createCell(colIndex++).setCellValue(safeString(data.getYearSelected()));
            row.createCell(colIndex++).setCellValue(data.getMilkrunId() != null ? data.getMilkrunId().toString() : "");
            row.createCell(colIndex++).setCellValue(data.getMilkrunSequence() != null ? data.getMilkrunSequence().toString() : "");
            row.createCell(colIndex++).setCellValue(data.getMilkrunDistance() != null ? data.getMilkrunDistance().toString() : "");
            row.createCell(colIndex++).setCellValue(data.getMilkrunWeight() != null ? data.getMilkrunWeight().toString() : "");
            row.createCell(colIndex++).setCellValue(data.getAggregationCount() != null ? data.getAggregationCount().toString() : "");
        }
        workbook.write(out);
        workbook.dispose();
        out.close();
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }
    public Connection connectDatabase() throws SQLException {
        Connection conn = DriverManager.getConnection(jdbcUrl, username, password);
        return conn;
    }

    @Override
    public List<VehicleMaster> getAllData(Integer pageIdex, Integer pageSize, String sortBy, String sortDir, Map<String, String> searchParams) {
//        if (pageIdex != null && pageSize != null) {
//            Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
//            Pageable p = PageRequest.of(pageIdex, pageSize, sort);
//            Page<VehicleMaster> ulist = vehicleMasterRepository.findAll(p);
//            return ulist.getContent();
//        } else {
//            return vehicleMasterRepository.findAll();
//        }
        List<VehicleMaster> vehicleMaster = findAllVehicleMastersUsingFilter(searchParams);

        return vehicleMaster;
    }

    public List<Scope3EntityNine> getAllExcelData(String tableName, Integer pageNumber, Integer pageSize, String sortBy, String sortDir,
                                                  long createdDate, Map<String, String> searchParam){
        List<Scope3EntityNine> scope3EntityNine = findScope3EntityNineUsingFilters(entityManager, searchParam, createdDate);
        return scope3EntityNine;
    }

    @Override
    public boolean isFileProcessed(String referenceId) {
        boolean fileStatus = false;
        try {
            Optional<StructureSheetStatus> structureSheetStatus = structureSheetStatusRepository.findByReferenceId(referenceId);
            if (structureSheetStatus.isPresent()) {
                fileStatus = structureSheetStatus.get().isProcessed();
            } else {
                throw new CarbonXException("File not found for given reference Id");
            }
        } catch (CarbonXException exception) {
            throw exception;
        } catch (Exception exception) {
            throw new CarbonXException("Unknown error while check file status for reference id=" + referenceId);
        }
        return fileStatus;
    }

    public ByteArrayInputStream downloadSkippedRawData(String referenceId, String clientId) {
        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;
        BlobContainerClient blobContainerClient = new BlobContainerClientBuilder().connectionString(constr)
                .containerName(accountName).buildClient();
        Optional<StructureSheetStatus> structureSheetStatus = structureSheetStatusRepository.findByReferenceId(referenceId);
        if (structureSheetStatus.isPresent()) {
            String skippedDataFilePath = structureSheetStatus.get().getSkippedDataFilePath();
            if (StringUtils.isNotBlank(skippedDataFilePath)) {
                //String blobPath = new StringBuilder(blobFolderName).append("/").append(skippedDataFilePath).toString();
                BlobClient blob = blobContainerClient.getBlobClient(skippedDataFilePath);
                if (blob.exists()) {
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    blob.download(outputStream);
                    final byte[] bytes = outputStream.toByteArray();
                    return new ByteArrayInputStream(bytes);
                }
            }
        }
        return null;
    }

    public ByteArrayInputStream downloadRawData(String referenceId, String clientId) {
        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;
        BlobContainerClient blobContainerClient = new BlobContainerClientBuilder().connectionString(constr)
                .containerName(accountName).buildClient();
        Optional<StructureSheetStatus> structureSheetStatus = structureSheetStatusRepository.findByReferenceId(referenceId);
        if (structureSheetStatus.isPresent()) {
            String rawDataFilePath = structureSheetStatus.get().getRawDataFilePath();
            if (StringUtils.isNotBlank(rawDataFilePath)) {
                //String blobPath = new StringBuilder(blobFolderName).append("/").append(skippedDataFilePath).toString();
                BlobClient blob = blobContainerClient.getBlobClient(rawDataFilePath);
                if (blob.exists()) {
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    blob.download(outputStream);
                    final byte[] bytes = outputStream.toByteArray();
                    return new ByteArrayInputStream(bytes);
                }
            }
        }
        return null;
    }

    public ByteArrayInputStream downloadArchiveData(String referenceId, String clientId) {
        String constr = defaultString + accountName + ";AccountKey=" + accountKey + suffix;
        BlobContainerClient blobContainerClient = new BlobContainerClientBuilder().connectionString(constr)
                .containerName(accountName).buildClient();
        Optional<StructureSheetStatus> structureSheetStatus = structureSheetStatusRepository.findByReferenceId(referenceId);
        if (structureSheetStatus.isPresent()) {
            String archiveDataFilePath = structureSheetStatus.get().getArchiveDataFilePath();
            if (StringUtils.isNotBlank(archiveDataFilePath)) {
                //String blobPath = new StringBuilder(blobFolderName).append("/").append(skippedDataFilePath).toString();
                BlobClient blob = blobContainerClient.getBlobClient(archiveDataFilePath);
                if (blob.exists()) {
                    ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                    blob.download(outputStream);
                    final byte[] bytes = outputStream.toByteArray();
                    return new ByteArrayInputStream(bytes);
                }
            }
        }
        return null;
    }

    public void populateSearchParams(Map<String, String> searchParams, String... values) {
        for (int i = 0; i < values.length; i++) {
            if (StringUtils.isNotBlank(values[i])) {
                searchParams.put("column" + (i + 1), values[i].split(",")[0]);
                searchParams.put("value" + (i + 1), values[i].split(",")[1]);
            } else {
                searchParams.put("column" + (i + 1), "");
                searchParams.put("value" + (i + 1), "");
            }
        }
    }

    public void populateSearchParams(Map<String, String> searchParams, Map<String, String> filters) {
        for (Map.Entry<String, String> entry : filters.entrySet()) {
            if (StringUtils.isNotBlank(entry.getValue())) {
                searchParams.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public List<VehicleMaster> findAllVehicleMastersUsingFilter(Map<String, String> searchParams) {
        // Start building the JPQL query
        String jpql = "SELECT vm FROM VehicleMaster vm WHERE 1=1";

        for (Map.Entry<String, String> entry : searchParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty()) {
                if (value.equalsIgnoreCase("NA")) {
                    jpql += " AND (lower(vm." + key + ") = '' or vm." + key + " IS NULL)";
                } else {
                    jpql += " AND lower(vm." + key + ") = lower(:value_" + key + ")";
                }
            }
        }

        // Create the query
        TypedQuery<VehicleMaster> query = entityManager.createQuery(jpql, VehicleMaster.class);

        // Set query parameters
        for (Map.Entry<String, String> entry : searchParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty() && !value.equalsIgnoreCase("NA")) {
                query.setParameter("value_" + key, value);
            }
        }

        // Execute the query and return the full list of results
        return query.getResultList();
    }

    public List<Scope3EntityNine> findScope3EntityNineUsingFilters(EntityManager entityManager, Map<String, String> searchParam, long createdDate) {
        // Start building the JPQL query with a default condition
        String jpql = "SELECT s3e9 FROM Scope3EntityNine s3e9 WHERE 1=1";

        // Add conditions for each provided key-value pair
        for (Map.Entry<String, String> entry : searchParam.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty()) {
                if (key.equals("consignmentStartDate") || key.equals("consignmentReachDate") ||
                        key.equals("transactionDate") || key.equals("dataDate")) {
                    if (value.equalsIgnoreCase("NA")) {
                        jpql += " AND (s3e9." + key + " IS NULL)";
                    } else {
                        jpql += " AND s3e9." + key + " = :value_" + key;
                    }
                } else {
                    if (value.equalsIgnoreCase("NA") || value.equalsIgnoreCase("N A")) {
                        jpql += " AND (lower(s3e9." + key + ") IN ('', 'NA', 'N A', 'na', 'n a') OR lower(s3e9." + key + ") IS NULL)";
                    } else {
                        jpql += " AND lower(s3e9." + key + ") = lower(:value_" + key + ")";
                    }
                }
            }
        }

        // Additional condition for createdDate
        if (createdDate > 0) {
            jpql += " AND s3e9.createDate > :createdDate";
        }

        // Create the TypedQuery and set parameters based on the constructed JPQL
        TypedQuery<Scope3EntityNine> query = entityManager.createQuery(jpql, Scope3EntityNine.class);

        for (Map.Entry<String, String> entry : searchParam.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty() && !value.equalsIgnoreCase("NA")) {
                if (key.equals("consignmentStartDate") || key.equals("consignmentReachDate") ||
                        key.equals("transactionDate") || key.equals("dataDate")) {
                    query.setParameter("value_" + key, java.sql.Date.valueOf(LocalDate.parse(value)));  // Parse to correct date type
                } else {
                    query.setParameter("value_" + key, value);  // Safe for non-date columns
                }
            }
        }

        if (createdDate > 0) {
            query.setParameter("createdDate", createdDate);
        }

        return query.getResultList();
    }

    // Utility function to convert nullable objects to a string
    private String safeString(Object obj) {
        return (obj == null) ? "" : obj.toString();
    }

    public CompletableFuture<Void> call_get_milkrun_mappingAsync(Map<String, Integer> yearMonth, List<String> modes){
        return CompletableFuture.runAsync(() -> scope3EntityNineRepository.call_get_milkrun_mapping(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes));
    }

    public CompletableFuture<List<Integer>> findMaxMilkrunIdAsync(Map<String, Integer> yearMonth, List<String > modes){
        return CompletableFuture.supplyAsync(() -> scope3EntityNineRepository_temp.findMaxMilkrunId(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes));
    }

    public CompletableFuture<Void> get_milkrun_detailAsync(List<Integer> milkrunSPResponse){
        return CompletableFuture.runAsync(() -> get_milkrun_detail(milkrunSPResponse));
    }

    public CompletableFuture<Void> callSP_store_scope3entity9_dataAsync(Map<String, Integer> yearMonth, List<String> modes){
        return CompletableFuture.runAsync(() -> scope3EntityNineRepository.callSP_store_scope3entity9_data(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes));
    }

//    public void callingDataProcessingAPI(String token) {
//        try {
//            String apiUrl = db_baseUrl + "/api/data-processing/";
//            HttpHeaders headers = new HttpHeaders();
//            headers.setContentType(MediaType.APPLICATION_JSON);
//            headers.setBearerAuth(token);
//
//            // Code to disable SSL cert verification
//            SSLContext sslContext = SSLContext.getInstance("TLS"); // Use "TLS" instead of "SSL"
//            sslContext.init(null, new TrustManager[]{new NoopTrustManager()}, new SecureRandom()); // Use NoopTrustManager
//
//            SSLConnectionSocketFactory socketFactory = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
//
//            CloseableHttpClient httpClient = HttpClients.custom()
//                    .setSSLSocketFactory(socketFactory)
//                    .build();
//
//            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);
//            RestTemplate restTemplate = new RestTemplate(requestFactory);
//
//            HttpEntity<String> requestEntity = new HttpEntity<>(headers);
//
//            ResponseEntity<String> responseEntity = restTemplate.exchange(apiUrl, HttpMethod.POST, requestEntity, String.class);
//
//            HttpStatus statusCode = responseEntity.getStatusCode();
//            JSONObject responseBody = new JSONObject(responseEntity.getBody());
//        } catch (Exception exception) {
//            log.error("Error while calling data processing API", exception.getMessage());
//        }
//    }

    public void callingDataProcessingAPI(String token, String mode, String transaction_date) {
        try {
            attemptApiCall(token, mode, transaction_date);
        } catch (Exception exception) {
            log.error("First attempt failed, retrying after 10 seconds", exception.getMessage());
            try {
                Thread.sleep(10000);
                attemptApiCall(token, mode, transaction_date);
            } catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                log.error("Sleep interrupted", interruptedException);
            } catch (Exception retryException) {
                log.error("Second attempt failed", retryException.getMessage());
            }
        }
    }

    private void attemptApiCall(String token, String mode, String transaction_date) throws Exception {
        String apiUrl = db_baseUrl + "/api/data-processing/";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);
        HttpEntity<Map<String, String>> request = new HttpEntity<>(Map.of("mode", mode, "transaction_date", transaction_date), headers);

        // Code to disable SSL cert verification
        SSLContext sslContext = SSLContext.getInstance("TLS"); // Use "TLS" instead of "SSL"
        sslContext.init(null, new TrustManager[]{new NoopTrustManager()}, new SecureRandom()); // Use NoopTrustManager

        SSLConnectionSocketFactory socketFactory = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);

        CloseableHttpClient httpClient = HttpClients.custom()
                .setSSLSocketFactory(socketFactory)
                .build();

        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);
        RestTemplate restTemplate = new RestTemplate(requestFactory);

        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<String> responseEntity = restTemplate.exchange(apiUrl, HttpMethod.POST, request, String.class);

        HttpStatus statusCode = responseEntity.getStatusCode();
        JSONObject responseBody = new JSONObject(responseEntity.getBody());
    }


    // Custom TrustManager to trust all certificates
    class NoopTrustManager implements javax.net.ssl.TrustManager, javax.net.ssl.X509TrustManager {
        public java.security.cert.X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        public void checkClientTrusted(X509Certificate[] certs, String authType) {
        }

        public void checkServerTrusted(X509Certificate[] certs, String authType) {
        }
    }
}
