package com.carbonx.utils;

import com.carbonx.exception.CarbonXException;
import com.carbonx.model.Scope3EntityNine;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContexts;
import org.json.JSONObject;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import javax.net.ssl.SSLContext;
import java.net.URI;
import java.security.cert.X509Certificate;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class CarbonXUtils {

    public static Map<Integer, String> scope1 = new HashMap<Integer, String>();
    public static Map<Integer, String> scope2 = new HashMap<Integer, String>();
    public static Map<Integer, String> scope3 = new HashMap<Integer, String>();

    static {
        scope1.put(0, "scope1");
        scope1.put(1, "scope1");
        scope1.put(2, "scope1");
        scope1.put(3, "scope1");
        scope2.put(0, "scope2");

        scope3.put(1, "scope3/s3-1");
        scope3.put(2, "scope3/s3-2");
        scope3.put(3, "scope3/s3-3");
        scope3.put(4, "scope3/s3-4");
        scope3.put(5, "scope3/s3-5");
        scope3.put(6, "scope3/s3-6");
        scope3.put(7, "scope3/s3-7");
        scope3.put(8, "scope3/s3-8");
        scope3.put(9, "scope3/s3-9");
        scope3.put(10, "scope3/s3-10");
        scope3.put(11, "scope3/s3-11");
        scope3.put(12, "scope3/s3-12");
        scope3.put(13, "scope3/s3-13");
        scope3.put(14, "scope3/s3-14");
        scope3.put(15, "scope3/s3-15");
    }

    public static HashMap<Integer, Map<Integer, String>> scopes = new HashMap<Integer, Map<Integer, String>>();

    static {
        scopes.put(1, scope1);
        scopes.put(2, scope2);
        scopes.put(3, scope3);
    }

    // get Scope name with Entity Name For Upload File
    public static String getEntityName(int scopeId, int entityId) {
        String getname = scopes.get(scopeId).get(entityId);
        return StringUtils.defaultIfBlank(getname, StringUtils.EMPTY);
    }

    public static String convertToString(Object obj) {
        String stringValue = null;

        if (obj instanceof Long) {
            stringValue = obj.toString();
        } else if (obj instanceof Date) {
            stringValue = obj.toString();
        } else if (obj instanceof Double) {
            stringValue = obj.toString();
        } else if (obj instanceof String) {
            stringValue = obj.toString();
        } else if (obj instanceof Integer) {
            stringValue = obj.toString();
        } else if (obj == null) {
            return null;
        }

        return stringValue;
    }

    public static <T> T convert(String str, Class<T> clazz) {
        if (str == null || str.isEmpty()) {
            return null;
        } else if (clazz == Double.class) {
            return clazz.cast(Double.parseDouble(str));
        } else if (clazz == Integer.class) {
            return clazz.cast(Integer.parseInt(str));
        } else if (clazz == Boolean.class) {
            return clazz.cast(str.equals("1") ? true : false);
        } else if (clazz == UUID.class) {
            return clazz.cast(UUID.fromString(str));
        } else if (clazz == Date.class) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            try {
                //System.out.println(dateFormat.parse(str).getTime());
                return clazz.cast(new Date(dateFormat.parse(str).getTime()));
            } catch (ParseException e) {
                return null;
            }
        } else {
            throw new IllegalArgumentException("Invalid class type.");
        }
    }

    public static Map<Integer, String> scope1Entity = new HashMap<Integer, String>();
    public static Map<Integer, String> scope2Entity = new HashMap<Integer, String>();
    public static Map<Integer, String> scope3Entity = new HashMap<Integer, String>();

    static {
        scope1Entity.put(1, "scope1_entity");
        scope2Entity.put(2, "scope2_entity");

        scope3Entity.put(1, "scope3_entity1");
        scope3Entity.put(2, "scope3_entity2");
        scope3Entity.put(3, "scope3_entity3");
        scope3Entity.put(4, "scope3_entity4");
        scope3Entity.put(5, "scope3_entity5");
        scope3Entity.put(6, "scope3_entity6");
        scope3Entity.put(7, "scope3_entity7");
        scope3Entity.put(8, "scope3_entity8");
        scope3Entity.put(9, "scope3_entity9");
        scope3Entity.put(10, "scope3_entity10");
        scope3Entity.put(11, "scope3_entity11");
        scope3Entity.put(12, "scope3_entity12");
        scope3Entity.put(13, "scope3_entity13");
        scope3Entity.put(14, "scope3_entity14");
        scope3Entity.put(15, "scope3_entity15");
    }

    public static HashMap<Integer, Map<Integer, String>> scopesEntity = new HashMap<Integer, Map<Integer, String>>();

    static {
        scopesEntity.put(1, scope1Entity);
        scopesEntity.put(2, scope2Entity);
        scopesEntity.put(3, scope3Entity);
    }

    // get Scope name with Entity Name For Upload File
    public static String getEntityNameForDownload(int scopeId, int entityId) {
        String getname = scopesEntity.get(scopeId).get(entityId);
        return StringUtils.defaultIfBlank(getname, StringUtils.EMPTY);
    }

    // get Scope name without Entity Name For Upload File
    public static String getEntityNameForDownloadByScope(int scopeId) {
        String getname = scopesEntity.get(scopeId).get(scopeId);
        return StringUtils.defaultIfBlank(getname, StringUtils.EMPTY);
    }

    public static String getTableName(String clientId, Integer scopeId, Integer entityId) {
        String tableName = "";
        if ((clientId != null) || (scopeId != null) && (scopeId > 0 && scopeId <= 3)) {
            if (entityId == null || entityId <= 0) {
                tableName = CarbonXUtils.getEntityNameForDownloadByScope(scopeId);
            } else if (entityId > 0 && entityId <= 15) {
                tableName = CarbonXUtils.getEntityNameForDownload(scopeId, entityId);
            }
        }
        return tableName;
    }

    public static String getScopeName(Integer scopeId) {
        String scopeName = "";
        if (scopeId == 1) {
            scopeName = "Scope1";
        } else if (scopeId == 2) {
            scopeName = "Scope2";
        } else if (scopeId == 3) {
            scopeName = "Scope3";
        }
        return scopeName;
    }

    // Token Decode API Call
    public JSONObject decodeToken(String token, String baseUrl) {
        JSONObject claim = null;
        try {

            // Code to disable SSL cert verification
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
            SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

            RestTemplate restTemplate = new RestTemplate(requestFactory);

            String apiUrl = baseUrl + "/api/v1/users/token-decode/";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(Map.of("token", token), headers);
            ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, request, String.class);

            JSONObject responseBody = new JSONObject(response.getBody());

            if (responseBody.has("claim")) {
                claim = responseBody.getJSONObject("claim");
            }

            String email = claim.getString("email");
            //email = URLEncoder.encode(email,"UTF-8");

            apiUrl = baseUrl + "/api/v1/users/user-claim/" + email;

            HttpHeaders header = new HttpHeaders();
            header.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
            header.setBearerAuth(token);
            HttpEntity<?> httpEntity = new HttpEntity<>(header);

            ResponseEntity<String> responseOfIAM = restTemplate.exchange(apiUrl, HttpMethod.GET, httpEntity, String.class);

//            ResponseEntity<String> responseOfIAM = restTemplate.exchange(
//                    apiUrl, HttpMethod.GET, httpEntity,
//                    String.class);

            responseBody = new JSONObject(responseOfIAM.getBody());

            claim.clear();
            claim.put("tenant_id", responseBody.getString("tenant_id"));
            claim.put("user_id", responseBody.getString("user_id"));

        } catch (Exception exception) {
            throw new CarbonXException("Error while trying to fetch client using token");
        }
        return claim;
    }

    // Login User From Carbonx
    public String getUserToken(String carbonxUserEmail, String userPassword, String baseUrl) {
        String token = null;
        try {
            String apiUrl = baseUrl + "/api/v1/users/login/";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            Map<String, String> requestBody = new HashMap<>();
            requestBody.put("email", carbonxUserEmail);
            requestBody.put("password", userPassword);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(requestBody, headers);
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, request, String.class);
            JSONObject responseBody = new JSONObject(response.getBody());
            JSONObject data = null;
            if (responseBody.has("data")) {
                data = responseBody.getJSONObject("data");
            }
            if (data.has("access")) {
                token = data.getString("access");
            }
        } catch (Exception e) {
            throw new CarbonXException("Error in fetching user token");
        }
        return token;
    }

    // Business Unit List API Call
    public JsonArray getBusinessUnitList(String token, String tenantId, String baseUrl) {
        JsonArray jsonArray = null;
        try {
            // Code to disable SSL cert verification
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
            SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

            RestTemplate restTemplate = new RestTemplate(requestFactory);

            String apiUrl = baseUrl + "/api/v1/org";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(token);
            UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(apiUrl).pathSegment("{org_id}", "business-unit")
                    .build();
            URI uri = uriComponents.expand(tenantId).toUri();
            ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, new HttpEntity<>(headers), String.class);
            Gson gson = new Gson();
            jsonArray = gson.fromJson(response.getBody(), JsonArray.class);
        } catch (Exception e) {
            throw new CarbonXException("Error in fetching business unit list");
        }
        return jsonArray;
    }


    // Region Data API Call
    public JsonArray getRegionData(String token, String tenantId, String baseUrl) {
        JsonArray jsonArray = null;
        try {
            // Code to disable SSL cert verification
            TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;
            SSLContext sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
            CloseableHttpClient httpClient = HttpClients.custom().setSSLSocketFactory(csf).build();
            HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClient);

            RestTemplate restTemplate = new RestTemplate(requestFactory);

            String apiUrl = baseUrl + "/api/v1/org";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(token);
            UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(apiUrl).pathSegment("{org_id}", "business-unit", "regions")
                    .build();
            URI uri = uriComponents.expand(tenantId).toUri();
            ResponseEntity<String> response = restTemplate.exchange(uri, HttpMethod.GET, new HttpEntity<>(headers), String.class);
            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(response.getBody(), JsonObject.class);
            jsonArray = jsonObject.getAsJsonArray("results");
        } catch (Exception e) {
            throw new CarbonXException("Error in fetching region data");
        }
        return jsonArray;
    }

    // Location API Call
    public JsonObject getShipperDetail(String token, String buId, String tenantId, String baseUrl1) {
        String apiUrl = baseUrl1 + "/entities/location/v1";
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("tenant_id", "e7373db9-80bf-4f8d-864f-6f871105f6c3")
                .queryParam("bu_id", "0ba06f15-a525-4588-93f2-40c0df757438").build();
        String uri = uriComponents.toUriString();
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = null;
        JsonObject jsonObject = null;
        try {
            response = restTemplate.exchange(uri, HttpMethod.GET, new HttpEntity<>(headers), String.class);
            Gson gson = new Gson();
            jsonObject = gson.fromJson(response.getBody(), JsonObject.class);
        } catch (Exception e) {
            System.out.println(e);
        }
        return jsonObject;
    }

    // Log Hub API Call
    public JsonObject getGeoCodingDetail(String sourceCountry, String sourceCity, String postalCode) {
        String logHubGeoCoding = "https://production.supply-chain-apps.log-hub.com/api/applications/v1/geocoding";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("authorization", "apikey 242709ff9a110d65f5df4abd3c2c9661e6a44a48");

        // Create the request body
        Map<String, Object> address = new HashMap<>();
        address.put("country", sourceCountry);
        address.put("postalCode", postalCode);
        address.put("city", sourceCity);

        Map<String, Object> requestMap = new HashMap<>();
        requestMap.put("addresses", Arrays.asList(address));

        // Serialize the map to JSON
        ObjectMapper objectMapper = new ObjectMapper();
        String json = null;
        try {
            json = objectMapper.writeValueAsString(requestMap);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        HttpEntity<String> requestpart = new HttpEntity<>(json, headers);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.postForEntity(logHubGeoCoding, requestpart, String.class);

        Gson gson = new Gson();
        JsonObject jsonObject = gson.fromJson(response.getBody(), JsonObject.class);
        return jsonObject;
    }

    public Double calculateDistance(Scope3EntityNine entityNine, String mode, String baseUrl2) {
        Double distance = null;
        if (StringUtils.isNotBlank(entityNine.getSourceCountry())
                && StringUtils.isNotBlank(entityNine.getDestinationCountry())) {

// create request body

            String distanceUnit = "";
            String primaryMode = "";

            if (StringUtils.isNotBlank(entityNine.getNode2Node3Mode())) {
                primaryMode = entityNine.getNode2Node3Mode();
            } else {
                primaryMode = "";
            }

            if (!primaryMode.equalsIgnoreCase("sea")) {
                JsonObject requestJson = new JsonObject();
                JsonArray addressesArray = new JsonArray();
                JsonObject address = new JsonObject();

                address.addProperty("senderCountry", entityNine.getSourceCountry());
                address.addProperty("senderState", "");
                address.addProperty("senderCity", entityNine.getSourceCity());
                address.addProperty("senderPostalCode", entityNine.getSourceZipcode());
                address.addProperty("senderStreet", "");
                address.addProperty("recipientCountry", entityNine.getDestinationCountry());
                address.addProperty("recipientState", "");
                address.addProperty("recipientCity", entityNine.getDestinationCity());
                address.addProperty("recipientPostalCode", entityNine.getDestinationZipcode());
                address.addProperty("recipientStreet", "");
                addressesArray.add(address);
                requestJson.add("addresses", addressesArray);

                JsonObject parameters = new JsonObject();

                parameters.addProperty("distanceUnit", "km");
                parameters.addProperty("durationUnit", "min");
                parameters.addProperty("vehicleType", "car");
                requestJson.add("parameters", parameters);
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.set("authorization", "apikey 242709ff9a110d65f5df4abd3c2c9661e6a44a48");

                HttpEntity<String> entity = new HttpEntity<>(requestJson.toString(), headers);

                UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(
                        "https://production.supply-chain-apps.log-hub.com/api/applications/v1/distancecalculation");

                RestTemplate restTemplate = new RestTemplate();
                ResponseEntity<String> response = null;
                try {
                    response = restTemplate.exchange(builder.toUriString(), HttpMethod.POST, entity, String.class);
                    System.out.println(response);
                } catch (HttpServerErrorException ex) {
                    return 0D;
                }
                String responseString = response.getBody();
                JsonArray responseJson = new Gson().fromJson(responseString, JsonArray.class);

                for (JsonElement element : responseJson) {
                    JsonObject jsonObject = element.getAsJsonObject();
                    if (mode.equalsIgnoreCase("Air-Ocean") || mode.equalsIgnoreCase("Air")) {
                        distance = jsonObject.get("beeline").getAsDouble();
                    } else if (mode.equalsIgnoreCase("Road")) {
                        distance = jsonObject.get("dist").getAsDouble();
                    }
                    distanceUnit = jsonObject.get("distanceUnit").getAsString().trim();
                    break;
                }
                System.out.println("Distance: " + distance);
                System.out.println("Distance: " + distanceUnit);
            } else if (primaryMode.equalsIgnoreCase("sea")) {
                String apiUrl = baseUrl2 + "/api/sea-distance/";
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);

                UriComponents uriComponents = UriComponentsBuilder.fromHttpUrl(apiUrl).queryParam("type", "code")
                        .queryParam("start_port_code", entityNine.getNode2Name())
                        .queryParam("end_port_code", entityNine.getNode3Name()).build();
                String uri = uriComponents.toUriString();
                RestTemplate restTemplate = new RestTemplate();
                ResponseEntity<String> response = null;
                JsonObject jsonObject = null;
                try {
                    response = restTemplate.exchange(uri, HttpMethod.GET, new HttpEntity<>(headers), String.class);
                    Gson gson = new Gson();
                    jsonObject = gson.fromJson(response.getBody(), JsonObject.class);
                    JsonObject jsonResult = jsonObject.get("result").getAsJsonObject();
                    if (jsonResult.get("data") != null) {
                        JsonArray responseData = jsonResult.get("data").getAsJsonArray();
                        for (JsonElement element : responseData) {
                            JsonObject distanceObject = element.getAsJsonObject();
                            Double distance1 = distanceObject.get("distance_via_1").getAsDouble();
                            distance = nauticalMilesToKm(distance1);
                            distanceUnit = "km";
                        }
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }


        }
        return distance;
    }

    public static double nauticalMilesToKm(double nauticalMiles) {
        double kmPerNauticalMile = 1.852;
        return nauticalMiles * kmPerNauticalMile;
    }

    public static long convertDateToTimestamp(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(dateString, formatter);
        Instant instant = localDate.atStartOfDay(ZoneId.systemDefault()).toInstant();
        return instant.toEpochMilli() / 1000;
    }

    public static long convertDateToEndOfDayTimestamp(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(dateString, formatter);
        LocalDateTime localDatetime = localDate.atTime(23, 59, 59);
        return localDatetime.toEpochSecond(ZoneId.systemDefault().getRules().getOffset(localDatetime));
    }

}