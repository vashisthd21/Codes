package com.carbonx.utils;

import com.carbonx.exception.CarbonXException;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.PostConstruct;
import javax.net.ssl.SSLContext;
import java.io.File;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.carbonx.constants.DMLConstants.*;
import static com.carbonx.constants.DMLConstants.LOGHUB_MILKRUN_API;

@Component
@Slf4j
public class ExternalApiUtils {


    @Value("${carbonx.scai.api.base.url}")
    private String scaiApiBaseUrl;

    @Value("${carbonx.api.base.url}")
    private String apiBaseUrl1;

    @Value("${loghub.apiUrl}")
    private String loghubApiBaseUrl;

    @Value("${loghub.apikey}")
    private String loghubApiKey;

    @Autowired
    private RestTemplate restTemplate;

    private String roadColumns = null;

    private String airOceanColumns = null;

    private String excelToJsonApiUrl = null;

    private String loghubGeoCodeApiUrl = null;

    private String loghubDistanceApiUrl = null;

    private String loghubReverseDistanceApiUrl = null;

    private String loghubMilkrunApiUrl = null;

    private String loghubReverseMilkrunApiUrl = null;

    @PostConstruct
    public void init() {
        excelToJsonApiUrl = apiBaseUrl1 + EXCEL_TO_JSON_API;
        loghubGeoCodeApiUrl = loghubApiBaseUrl + LOGHUB_GEO_CODE_API;
        loghubDistanceApiUrl = loghubApiBaseUrl + LOGHUB_DISTANCE_API;
        loghubReverseDistanceApiUrl = loghubApiBaseUrl + LOGHUB_REVERSE_DISTANCE_API;
        loghubMilkrunApiUrl = loghubApiBaseUrl + LOGHUB_MILKRUN_API;
        loghubReverseMilkrunApiUrl = loghubApiBaseUrl + LOGHUB_REVERSE_MILKRUN_API;

        populateRoadColumnsList();
        populateAirOceanColumnList();
    }

    private void populateRoadColumnsList() {
        List<String> roadColumnsList = new ArrayList<>();
        roadColumnsList.add("Shipment number");
        roadColumnsList.add("Country");
        roadColumnsList.add("BU");
        roadColumnsList.add("Direction");
        roadColumnsList.add("Root equipment type");
        roadColumnsList.add("Origin country");
        roadColumnsList.add("Origin city");
        roadColumnsList.add("Origin name");
        roadColumnsList.add("Origin address street");
        roadColumnsList.add("Origin postal code");
        roadColumnsList.add("Delivery country");
        roadColumnsList.add("Delivery city");
        roadColumnsList.add("Delivery name");
        roadColumnsList.add("Delivery address street");
        roadColumnsList.add("Delivery postal code");
        roadColumnsList.add("Actual departure date");
        roadColumnsList.add("Actual arrival date");
        roadColumnsList.add("Gross Weight");
        roadColumnsList.add("Chargeable weight");
        roadColumnsList.add("Actual cost [USD]");
        roadColumnsList.add("Carrier");
        roadColumns = roadColumnsList.stream().collect(Collectors.joining(","));
        roadColumnsList.clear();
    }

    private void populateAirOceanColumnList() {
        List<String> airOceanColumnsList = new ArrayList<>();
        airOceanColumnsList.add("Global_ID");
        airOceanColumnsList.add("BU_MAPPED");
        airOceanColumnsList.add("Gross_Weight");
        airOceanColumnsList.add("Volume(cbm)");
        airOceanColumnsList.add("Shipper_Name");
        airOceanColumnsList.add("Shipper_Address");
        airOceanColumnsList.add("Pickup_City");
        airOceanColumnsList.add("Pickup_Country");
        airOceanColumnsList.add("Pickup_Zip_Code");
        airOceanColumnsList.add("Origin_Airport");
        airOceanColumnsList.add("Origin_Port");
        airOceanColumnsList.add("Primary_Mode");
        airOceanColumnsList.add("Destination_Airport");
        airOceanColumnsList.add("Destination_Port");
        airOceanColumnsList.add("Consignee_Name");
        airOceanColumnsList.add("Consignee_Address");
        airOceanColumnsList.add("Delivery_City");
        airOceanColumnsList.add("Delivery_Country");
        airOceanColumnsList.add("Delivery_Zip_Code");
        airOceanColumnsList.add("Total_Amount");
        airOceanColumnsList.add("Currency_Code");
        airOceanColumnsList.add("Actual_Pickup_Date");
        airOceanColumnsList.add("Actual_Departure_Date");
        airOceanColumnsList.add("Total_Amount");
        airOceanColumns = airOceanColumnsList.stream().collect(Collectors.joining(","));
        airOceanColumnsList.clear();
    }

    public JsonObject excelToJson(String mode, Map<String, Object> sheetInfo, MultipartFile file) {
        log.debug("Enter excelToJson method :: mode [{}]", mode);
        JsonObject returnValue = null;
        try {
            String columns = null;
            //XSSFWorkbook rawDataWorkbook = new XSSFWorkbook(file.getInputStream());
            //XSSFSheet sheet = rawDataWorkbook.getSheetAt(0);
            //String sheetName = sheet.getSheetName();
            String sheetName = sheetInfo.get(SHEET_NAME).toString();
            /*if (MODE_ROAD.equalsIgnoreCase(mode)) {
                columns = roadColumns;
            } else if (MODE_AIR.equalsIgnoreCase(mode) || MODE_OCEAN.equalsIgnoreCase(mode)) {
                columns = airOceanColumns;
            }*/
            List<String> headerList = (List<String>) sheetInfo.get(SHEET_HEADERS);
            columns = headerList.stream().collect(Collectors.joining(","));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            File tempFile = File.createTempFile("temp-", ".xlsx");
            file.transferTo(tempFile);

            MultiValueMap<String, Object> requestBody = new LinkedMultiValueMap<>();
            FileSystemResource fileResource = new FileSystemResource(tempFile);
            requestBody.add("file", fileResource);
            requestBody.add("columns", columns);
            requestBody.add("sheet_name", sheetName);

            //Code to disable SSL cert verification
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
            requestFactory.setHttpClient(httpClient);
            RestTemplate r1 = new RestTemplate(requestFactory);

            HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response =
                    r1.postForEntity(excelToJsonApiUrl, request, String.class);
            Gson gson = new Gson();
            returnValue = gson.fromJson(response.getBody(), JsonObject.class);
            tempFile.delete();
        } catch (Exception exception) {
            log.error("Error while calling excel-to-json api", exception);
            throw new CarbonXException("Error while calling excel-to-json api");
        }
        log.debug("Exit excelToJson method :: mode [{}]", mode);
        return returnValue;
    }

    public JsonObject excelToJson(String mode, Map<String, Object> sheetInfo, MultipartFile file, String token) {
        log.debug("Enter excelToJson method :: mode [{}]", mode);
        JsonObject returnValue = null;
        try {
            String columns = null;
            //XSSFWorkbook rawDataWorkbook = new XSSFWorkbook(file.getInputStream());
            //XSSFSheet sheet = rawDataWorkbook.getSheetAt(0);
            //String sheetName = sheet.getSheetName();
            String sheetName = sheetInfo.get(SHEET_NAME).toString();
            /*if (MODE_ROAD.equalsIgnoreCase(mode)) {
                columns = roadColumns;
            } else if (MODE_AIR.equalsIgnoreCase(mode) || MODE_OCEAN.equalsIgnoreCase(mode)) {
                columns = airOceanColumns;
            }*/
            List<String> headerList = (List<String>) sheetInfo.get(SHEET_HEADERS);
            columns = headerList.stream().collect(Collectors.joining(","));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            headers.setBearerAuth(token);

            File tempFile = File.createTempFile("temp-", ".xlsx");
            file.transferTo(tempFile);

            MultiValueMap<String, Object> requestBody = new LinkedMultiValueMap<>();
            FileSystemResource fileResource = new FileSystemResource(tempFile);
            requestBody.add("file", fileResource);
            requestBody.add("columns", columns);
            requestBody.add("sheet_name", sheetName);

            //Code to disable SSL cert verification
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
            requestFactory.setHttpClient(httpClient);
            RestTemplate r1 = new RestTemplate(requestFactory);

            HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response =
                    r1.postForEntity(excelToJsonApiUrl, request, String.class);
            Gson gson = new Gson();
            returnValue = gson.fromJson(response.getBody(), JsonObject.class);
            tempFile.delete();
        } catch (Exception exception) {
            log.error("Error while calling excel-to-json api", exception);
            throw new CarbonXException("Error while calling excel-to-json api");
        }
        log.debug("Exit excelToJson method :: mode [{}]", mode);
        return returnValue;
    }

    public JsonObject getGeoCodingDetail(List<Map<String, Object>> address) {
        log.info("Enter getGeoCodingDetail method");
        JsonObject returnValue = null;
        try {
            Thread.sleep(15000);
            Gson gson = new Gson();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set(HttpHeaders.AUTHORIZATION, "apiKey " + loghubApiKey);

            Map<String, Object> requestMap = new HashMap<>();
            requestMap.put("addresses", address);
            String json = gson.toJson(requestMap, Map.class);
            HttpEntity<String> requestBody = new HttpEntity<>(json, headers);

//            //Code to disable SSL cert verification
//            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
//            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
//            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
//            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
//            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
//            requestFactory.setHttpClient(httpClient);
//            RestTemplate r1 = new RestTemplate(requestFactory);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(loghubGeoCodeApiUrl, requestBody, String.class);
            returnValue = gson.fromJson(response.getBody(), JsonObject.class);
        } catch (Exception e) {
            // TODO throw custom error
            log.error("Error while fetching geo code data",e);
            throw new CarbonXException("Error while fetching geo code data");
        }
        log.info("Exit getGeoCodingDetail method");
        return returnValue;
    }

    public JsonArray getDistance(JsonArray addresses) {
        log.info("Enter getDistance method");
        JsonArray returnValue = null;
        try {
            Thread.sleep(20000);

            JsonObject requestJson = new JsonObject();
            JsonObject parameters = new JsonObject();
            requestJson.add("addresses", addresses);
            parameters.addProperty("distanceUnit", DISTANCE_UNIT);
            parameters.addProperty("durationUnit", DURATION_UNIT);
            parameters.addProperty("vehicleType", "car");
            requestJson.add("parameters", parameters);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set(HttpHeaders.AUTHORIZATION, "apiKey " + loghubApiKey);

            HttpEntity<String> entity = new HttpEntity<>(requestJson.toString(), headers);

//            //Code to disable SSL cert verification
//            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
//            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
//            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
//            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
//            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
//            requestFactory.setHttpClient(httpClient);
//            RestTemplate r1 = new RestTemplate(requestFactory);
            //log.info(entity.toString());
            ResponseEntity<String> response =
                    restTemplate.postForEntity(loghubDistanceApiUrl, entity, String.class);
            returnValue = new Gson().fromJson(response.getBody(), JsonArray.class);
        } catch (Exception exception) {
            log.error("Error while calling getDistance", exception);
            throw new CarbonXException("Error while calling getDistance");
        }
        log.info("Exit getDistance method");
        return returnValue;
    }

    public JsonObject getMilkrunDetail(ArrayList<Object> depots, ArrayList<Object> vehicles, ArrayList<Object> jobs, ArrayList<Object> timeWindowProfiles, Map<String,Object> parameters){
        log.info("Enter getMilkrunDetail api method");
        JsonObject returnValue = null;
        try {
            Thread.sleep(20000);
            Gson gson = new Gson();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set(HttpHeaders.AUTHORIZATION, "apiKey " + loghubApiKey);

            Map<String, Object> requestMap = new HashMap<>();
            requestMap.put("depots", depots);
            requestMap.put("vehicles", vehicles);
            requestMap.put("jobs", jobs);
            requestMap.put("timeWindowProfiles", timeWindowProfiles);
            requestMap.put("parameters", parameters);
            String json = gson.toJson(requestMap, Map.class);
            HttpEntity<String> requestBody = new HttpEntity<>(json, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(loghubMilkrunApiUrl, requestBody, String.class);
            returnValue = gson.fromJson(response.getBody(), JsonObject.class);

        } catch (Exception e) {
            // TODO throw custom error
            log.error("Error while fetching milkrun data",e);
            throw new CarbonXException("Error while fetching milkrun data");
        }
        log.info("Exit getMilkrunDetail api method");
        return returnValue;
    }

    public JsonObject getReverseMilkrunDetail(ArrayList<Object> depots, ArrayList<Object> vehicles, ArrayList<Object> jobs, ArrayList<Object> timeWindowProfiles, Map<String,Object> parameters){
        log.info("Enter getReverseMilkrunDetail api method");
        JsonObject returnValue = null;
        try {
            Thread.sleep(20000);
            Gson gson = new Gson();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set(HttpHeaders.AUTHORIZATION, "apiKey " + loghubApiKey);

            Map<String, Object> requestMap = new HashMap<>();
            requestMap.put("depots", depots);
            requestMap.put("vehicles", vehicles);
            requestMap.put("jobs", jobs);
            requestMap.put("timeWindowProfiles", timeWindowProfiles);
            requestMap.put("parameters", parameters);
            String json = gson.toJson(requestMap, Map.class);
            HttpEntity<String> requestBody = new HttpEntity<>(json, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(loghubReverseMilkrunApiUrl, requestBody, String.class);
            returnValue = gson.fromJson(response.getBody(), JsonObject.class);

        } catch (Exception e) {
            // TODO throw custom error
            log.error("Error while fetching milkrun data",e);
            throw new CarbonXException("Error while fetching milkrun data");
        }
        log.info("Exit getReverseMilkrunDetail api method");
        return returnValue;
    }


    public JsonArray getReverseDistance(JsonArray geocodes) {
        log.info("Enter getReverseDistance method");
        JsonArray returnValue = null;
        try {
            Thread.sleep(20000);

            JsonObject requestJson = new JsonObject();
            JsonObject parameters = new JsonObject();
            requestJson.add("geocodes", geocodes);
            parameters.addProperty("distanceUnit", DISTANCE_UNIT);
            parameters.addProperty("durationUnit", DURATION_UNIT);
            parameters.addProperty("vehicleType", "car");
            requestJson.add("parameters", parameters);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set(HttpHeaders.AUTHORIZATION, "apiKey " + loghubApiKey);

            HttpEntity<String> entity = new HttpEntity<>(requestJson.toString(), headers);

//            //Code to disable SSL cert verification
//            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
//            SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
//            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);
//            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
//            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
//            requestFactory.setHttpClient(httpClient);
//            RestTemplate r1 = new RestTemplate(requestFactory);
            //log.info(entity.toString());
            ResponseEntity<String> response =
                    restTemplate.postForEntity(loghubReverseDistanceApiUrl, entity, String.class);
            returnValue = new Gson().fromJson(response.getBody(), JsonArray.class);
        } catch (Exception exception) {
            log.error("Error while calling getReverseDistance", exception);
            throw new CarbonXException("Error while calling getReverseDistance");
        }
        log.info("Exit getReverseDistance method");
        return returnValue;
    }

}
