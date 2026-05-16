package com.carbonx.service.impl;

import com.carbonx.model.L1L3DistanceMaster;
import com.carbonx.model.LogHubDistanceData;
import com.carbonx.model.LogHubGeoCodeData;
import com.carbonx.repository.L1L3DistanceMasterRepository;
import com.carbonx.repository.LogHubDistanceDataRepository;
import com.carbonx.repository.LogHubGeoCodeDataRepository;
import com.carbonx.utils.DMLUtils;
import com.carbonx.utils.ExternalApiUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

import static com.carbonx.constants.DMLConstants.MODE_AIR;
import static com.carbonx.constants.DMLConstants.MODE_OCEAN;

@Service
@Slf4j
public class DumpLoghubData {

    @Autowired
    private LogHubGeoCodeDataRepository geoCodeDataRepository;

    @Autowired
    private LogHubDistanceDataRepository distanceDataRepository;

    @Autowired
    private L1L3DistanceMasterRepository l1L3DistanceMasterRepository;

    @Autowired
    private ExternalApiUtils externalApiUtils;

    public void dumpGeoCode(MultipartFile file, String mode) throws Exception {
        Map<String, Object> sheetInfo = DMLUtils.getRawSheetInfo(file);
        JsonObject fileJson = externalApiUtils.excelToJson(mode, sheetInfo, file);
        JsonObject apiResult = fileJson.get("result").getAsJsonObject();
        JsonArray dataArray = apiResult.getAsJsonArray("data");
        int totalRow = dataArray.size();
        if (dataArray != null) {
            String sourceCountry = null;
            String sourceCity = null;
            String sourcePostalCode = null;
            String destCountry = null;
            String destCity = null;
            String destPostalCode = null;
            List<Map<String, Object>> addressList = new ArrayList<>();
            for (int index = 0; index < totalRow; index++) {
                JsonObject dataObject = dataArray.get(index).getAsJsonObject();
                if (MODE_AIR.equalsIgnoreCase(mode) || MODE_OCEAN.equalsIgnoreCase(mode)) {
                    sourceCountry = dataObject.get("pickup_country").getAsString().trim();
                    sourceCity = dataObject.get("pickup_city").getAsString().trim();
                    sourcePostalCode = dataObject.get("pickup_zip_code").getAsString().trim();
                    destCountry = dataObject.get("delivery_country").getAsString().trim();
                    destCity = dataObject.get("delivery_city").getAsString().trim();
                    destPostalCode = dataObject.get("delivery_zip_code").getAsString().trim();
                } else {
                    sourceCountry = dataObject.get("origin_country").getAsString().trim();
                    sourceCity = dataObject.get("origin_city").getAsString().trim();
                    sourcePostalCode = dataObject.get("origin_postal_code").getAsString().trim();
                    destCountry = dataObject.get("delivery_country").getAsString().trim();
                    destCity = dataObject.get("delivery_city").getAsString().trim();
                    destPostalCode = dataObject.get("delivery_postal_code").getAsString().trim();
                }
                Optional<LogHubGeoCodeData> existing = null;
                try {
                    existing = getGeoCodeDataFromDb(sourceCountry, sourceCity, sourcePostalCode);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
                if (existing.isEmpty() && StringUtils.isNotBlank(sourceCountry)) {
                    Map<String, Object> address1 = new HashMap<>();
                    address1.put("country", sourceCountry);
                    address1.put("postalCode", sourcePostalCode);
                    address1.put("city", sourceCity);

                    addressList.add(address1);
                }
                try {
                    existing = getGeoCodeDataFromDb(destCountry, destCity, destPostalCode);
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
                if (existing.isEmpty() && StringUtils.isNotBlank(destCountry)) {
                    Map<String, Object> address2 = new HashMap<>();
                    address2.put("country", destCountry);
                    address2.put("postalCode", destPostalCode);
                    address2.put("city", destCity);

                    addressList.add(address2);
                }
                int listSize = addressList.size();
                if (listSize >= 10 || (index == totalRow - 1 && listSize > 0)) {
                    JsonObject geoCodingResponse = externalApiUtils.getGeoCodingDetail(addressList);
                    if (geoCodingResponse != null) {
                        JsonArray getGeoCode = geoCodingResponse.get("geocodes").getAsJsonArray();
                        if (getGeoCode.size() > 0) {
                            for (JsonElement element : getGeoCode) {
                                JsonObject obj = element.getAsJsonObject();
                                saveGeoCode(obj);
                            }
                        }
                    }
                    addressList.clear();
                }
            }
        }
    }

    public Optional<LogHubGeoCodeData> getGeoCodeDataFromDb(String country, String city, String postalCode) {
        return geoCodeDataRepository.findGeoCode(country, city, postalCode);
    }

    public Optional<LogHubGeoCodeData> getGeoCodeDataFromDb(String country, String city, String postalCode, String address) {
        return geoCodeDataRepository.findGeoCode(country, city, postalCode, address);
    }

    public Optional<LogHubDistanceData> getDistanceFromDb(String sCountry, String sCity, String sPostalCode, String dCountry, String dCity, String dPostalCode) {
        return distanceDataRepository.findDistance(sCountry, sCity, sPostalCode, dCountry, dCity, dPostalCode);
    }

    public Optional<LogHubDistanceData> getDistanceFromDbUsingGeocodes(double sourceLatitude, double sourceLongitude, double destinationLatitude, double destinationLongitude) {
        return distanceDataRepository.getDistanceUsingGeocodes(sourceLatitude, sourceLongitude, destinationLatitude, destinationLongitude);
    }

    public Optional<L1L3DistanceMaster> getL1L3DistanceFromDb(double sourceLatitude, double sourceLongitude, double destinationLatitude, double destinationLongitude) {
        return l1L3DistanceMasterRepository.findByCoordinates(sourceLatitude, sourceLongitude, destinationLatitude, destinationLongitude);
    }

    public void dumpDistance(MultipartFile file, String mode) throws Exception {
        Map<String, Object> sheetInfo = DMLUtils.getRawSheetInfo(file);
        JsonObject fileJson = externalApiUtils.excelToJson(mode, sheetInfo, file);
        JsonObject apiResult = fileJson.get("result").getAsJsonObject();
        JsonArray dataArray = apiResult.getAsJsonArray("data");
        int totalRow = dataArray.size();
        if (dataArray != null) {
            JsonArray elements = new JsonArray();
            int size = dataArray.size();
            for (int i = 0; i < size; i++) {
                System.out.println(i);
                JsonObject dataObject = dataArray.get(i).getAsJsonObject();

                if (MODE_AIR.equalsIgnoreCase(mode)) {
                    if ("Sea".equalsIgnoreCase(dataObject.get("primary_mode").getAsString().trim())) {
                        continue;
                    }
                    String bu = dataObject.get("bu_mapped").getAsString().trim();
                    if (StringUtils.isBlank(bu)) {
                        continue;
                    }
                }

                String sourceCountry = null;
                String sourceCity = null;
                String postalCode = null;
                String destCountry = null;
                String destCity = null;
                String destPostalCode = null;
                if (MODE_AIR.equalsIgnoreCase(mode) || MODE_OCEAN.equalsIgnoreCase(mode)) {
                    sourceCountry = dataObject.get("pickup_country").getAsString().trim();
                    sourceCity = dataObject.get("pickup_city").getAsString().trim();
                    postalCode = dataObject.get("pickup_zip_code").getAsString().trim();
                    destCountry = dataObject.get("delivery_country").getAsString().trim();
                    destCity = dataObject.get("delivery_city").getAsString().trim();
                    destPostalCode = dataObject.get("delivery_zip_code").getAsString().trim();
                } else {
                    sourceCountry = dataObject.get("origin_country").getAsString().trim();
                    sourceCity = dataObject.get("origin_city").getAsString().trim();
                    postalCode = dataObject.get("origin_postal_code").getAsString().trim();
                    destCountry = dataObject.get("delivery_country").getAsString().trim();
                    destCity = dataObject.get("delivery_city").getAsString().trim();
                    destPostalCode = dataObject.get("delivery_postal_code").getAsString().trim();
                }
                Optional<LogHubGeoCodeData> existing = getGeoCodeDataFromDb(sourceCountry, sourceCity, postalCode);
                if (existing.isPresent()) {
                    LogHubGeoCodeData geoCodeData = existing.get();
                    sourceCountry = geoCodeData.getParsedCountry();
                    postalCode = geoCodeData.getParsedPostalCode();
                    sourceCity = geoCodeData.getParsedCity();
                }
                existing = getGeoCodeDataFromDb(destCountry, destCity, destPostalCode);
                if (existing.isPresent()) {
                    LogHubGeoCodeData geoCodeData = existing.get();
                    destCountry = geoCodeData.getParsedCountry();
                    destPostalCode = geoCodeData.getParsedPostalCode();
                    destCity = geoCodeData.getParsedCity();
                }
                if (StringUtils.isBlank(sourceCountry) || StringUtils.isBlank(destCountry)) {
                    continue;
                }
                JsonObject address = new JsonObject();
                address.addProperty("senderCountry", sourceCountry);
                address.addProperty("senderState", "");
                address.addProperty("senderCity", sourceCity);
                address.addProperty("senderPostalCode", postalCode);
                address.addProperty("senderStreet", "");
                address.addProperty("recipientCountry", destCountry);
                address.addProperty("recipientState", "");
                address.addProperty("recipientCity", destCity);
                address.addProperty("recipientPostalCode", destPostalCode);
                address.addProperty("recipientStreet", "");

                Optional<LogHubDistanceData> existingRecord =
                        distanceDataRepository.findDistance(sourceCountry, sourceCity, postalCode, destCountry, destCity, destPostalCode);
                if (existingRecord.isEmpty()) {
                    elements.add(address);
                }
                if (elements.size() >= 1 || i == size - 1) {
                    JsonArray calcualtedDArray = externalApiUtils.getDistance(elements);
                    if (calcualtedDArray != null) {
                        for (int j = 0; j < elements.size(); j++) {
                            JsonElement ele = calcualtedDArray.get(j);
                            JsonObject obj = ele.getAsJsonObject();
                            saveDistanceData(obj);
                        }
                    }
                    elements = new JsonArray();
                }
            }
        }
    }


    public void saveDistanceData(JsonObject obj) {
        LogHubDistanceData dt = new LogHubDistanceData();
        dt.setDist(obj.get("dist").getAsDouble());
        dt.setDurationUnit(obj.get("durationUnit").getAsString().trim());
        dt.setParsedSenderLatitude(obj.get("parsedSenderLatitude").getAsDouble());
        dt.setRecipientCity(obj.get("recipientCity").getAsString().trim());
        dt.setRecipientState(obj.get("recipientState").getAsString().trim());
        dt.setSenderState(obj.get("senderState").getAsString().trim());
        dt.setSenderCountry(obj.get("senderCountry").getAsString().trim());
        dt.setSenderPostalCode(obj.get("senderPostalCode").getAsString().trim());
        dt.setSenderStreet(obj.get("senderStreet").getAsString().trim());
        dt.setRecipientStreet(obj.get("recipientStreet").getAsString().trim());
        dt.setRecipientCountry(obj.get("recipientCountry").getAsString().trim());
        dt.setDistanceUnit(obj.get("distanceUnit").getAsString().trim());
        dt.setParsedSenderLongitude(obj.get("parsedSenderLongitude").getAsDouble());
        dt.setParsedRecipientLatitude(obj.get("parsedRecipientLatitude").getAsDouble());
        dt.setParsedRecipientLongitude(obj.get("parsedRecipientLongitude").getAsDouble());
        dt.setSenderCity(obj.get("senderCity").getAsString().trim());
        dt.setSenderStatus(obj.get("senderStatus").getAsString().trim());
        dt.setRecipientPostalCode(obj.get("recipientPostalCode").getAsString().trim());
        dt.setBeeline(obj.get("beeline").getAsDouble());
        dt.setTime(obj.get("time").getAsDouble());
        dt.setRecipientStatus(obj.get("recipientStatus").getAsString().trim());
        try {
            distanceDataRepository.save(dt);
        } catch (DataIntegrityViolationException e) {
            // do nothing
        }
    }

    public void saveGeoCode(JsonObject obj) {
        Optional<LogHubGeoCodeData> existing = Optional.empty();
        try {
            existing = getGeoCodeDataFromDb(obj.get("country").getAsString().trim(), obj.get("city").getAsString().trim(), obj.get("postalCode").getAsString().trim(), obj.get("street").getAsString().trim());
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        if (existing.isPresent()) return;
        LogHubGeoCodeData d = new LogHubGeoCodeData();
        d.setParsedPostalCode(obj.get("parsedPostalCode").getAsString().trim());
        d.setParsedStreet(obj.get("parsedStreet").getAsString().trim());
        d.setParsedLatitude(obj.get("parsedLatitude").getAsDouble());
        d.setCity(obj.get("city").getAsString().trim());
        d.setParsedCity(obj.get("parsedCity").getAsString().trim());
        d.setCountry(obj.get("country").getAsString().trim());
        d.setParsedCountry(obj.get("parsedCountry").getAsString().trim());
        d.setParsedState(obj.get("parsedState").getAsString().trim());
        d.setState(obj.get("state").getAsString().trim());
        d.setStreet(obj.get("street").getAsString().trim());
        d.setParsedLongitude(obj.get("parsedLongitude").getAsDouble());
        d.setPostalCode(obj.get("postalCode").getAsString().trim());
        d.setValidationQuality(obj.get("validationQuality").getAsDouble());
        try {
            geoCodeDataRepository.save(d);
        } catch (DataIntegrityViolationException e) {
            // do nothing
        }
    }

    public void saveGeoCodeSenderRecipient(JsonObject obj) {
        Optional<LogHubGeoCodeData> existing = Optional.empty();
        try {
            existing = getGeoCodeDataFromDb(obj.get("parsedCountry").getAsString().trim(), obj.get("parsedCity").getAsString().trim(), obj.get("parsedPostalCode").getAsString().trim());
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        if (existing.isPresent()) return;
        LogHubGeoCodeData d = new LogHubGeoCodeData();
        d.setParsedPostalCode(obj.get("parsedPostalCode").getAsString().trim());
        d.setParsedStreet(obj.get("parsedStreet").getAsString().trim());
        d.setParsedLatitude(obj.get("parsedLatitude").getAsDouble());
        d.setCity(obj.get("parsedCity").getAsString().trim());
        d.setParsedCity(obj.get("parsedCity").getAsString().trim());
        d.setCountry(obj.get("parsedCountry").getAsString().trim());
        d.setParsedCountry(obj.get("parsedCountry").getAsString().trim());
        d.setParsedState(obj.get("parsedState").getAsString().trim());
        d.setState(obj.get("parsedState").getAsString().trim());
        d.setStreet(obj.get("parsedStreet").getAsString().trim());
        d.setParsedLongitude(obj.get("parsedLongitude").getAsDouble());
        d.setPostalCode(obj.get("parsedPostalCode").getAsString().trim());
        //d.setValidationQuality(obj.get("validationQuality").getAsDouble());
        try {
            geoCodeDataRepository.save(d);
        } catch (DataIntegrityViolationException e) {
            log.error("Error while storing geoCodes",e);
        }
    }

    public void saveReverseDistanceData(JsonObject obj) {
        Optional<LogHubDistanceData> existing = Optional.empty();
        try {
            existing = getDistanceFromDbUsingGeocodes(obj.get("senderLatitude").getAsDouble(), obj.get("senderLongitude").getAsDouble(),
                    obj.get("recipientLatitude").getAsDouble(), obj.get("recipientLongitude").getAsDouble());
        }catch (Exception exception){
            exception.printStackTrace();
        }
        if (existing.isPresent()) return;
        LogHubDistanceData dt = new LogHubDistanceData();
        dt.setDist(obj.get("dist").getAsDouble());
        dt.setDurationUnit(obj.get("durationUnit").getAsString().trim());
        dt.setParsedSenderLatitude(obj.get("senderLatitude").getAsDouble());
        dt.setRecipientCity(null);
        dt.setRecipientState(null);
        dt.setSenderState(null);
        dt.setSenderCountry(null);
        dt.setSenderPostalCode(null);
        dt.setSenderStreet(null);
        dt.setRecipientStreet(null);
        dt.setRecipientCountry(null);
        dt.setDistanceUnit(obj.get("distanceUnit").getAsString().trim());
        dt.setParsedSenderLongitude(obj.get("senderLongitude").getAsDouble());
        dt.setParsedRecipientLatitude(obj.get("recipientLatitude").getAsDouble());
        dt.setParsedRecipientLongitude(obj.get("recipientLongitude").getAsDouble());
        dt.setSenderCity(null);
        dt.setSenderStatus(null);
        dt.setRecipientPostalCode(null);
        dt.setBeeline(obj.get("beeline").getAsDouble());
        dt.setTime(obj.get("time").getAsDouble());
        dt.setRecipientStatus(null);
        try {
            distanceDataRepository.save(dt);
        } catch (DataIntegrityViolationException e) {
            log.error("Error while storing Reverse Distance",e);
        }
    }

    public void saveL1L3Distance(JsonObject obj){
        Optional<L1L3DistanceMaster> existing = Optional.empty();
        try {
            existing = l1L3DistanceMasterRepository.findByCoordinates(obj.get("senderLatitude").getAsDouble(), obj.get("senderLongitude").getAsDouble(),
                    obj.get("recipientLatitude").getAsDouble(), obj.get("recipientLongitude").getAsDouble());
        }catch (Exception exception){
            exception.printStackTrace();
        }
        if(existing.isPresent()) return;
        L1L3DistanceMaster dt = new L1L3DistanceMaster();
        dt.setOrigin_latitude(obj.get("senderLatitude").getAsDouble());
        dt.setOrigin_longitude(obj.get("senderLongitude").getAsDouble());
        dt.setPortLatitude(obj.get("recipientLatitude").getAsDouble());
        dt.setPortLongitude(obj.get("recipientLongitude").getAsDouble());
        if(obj.get("dist").getAsDouble() > 0){
            dt.setDistance(obj.get("dist").getAsDouble());
        }else{
            dt.setDistance(obj.get("beeline").getAsDouble());
        }
        try{
            l1L3DistanceMasterRepository.save(dt);
        }catch (Exception exception){
            log.error("Error while storing L1 and L3 Distance",exception);
        }
    }
}
