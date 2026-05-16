package com.carbonx.controller;

import com.carbonx.constants.AppConstants;
import com.carbonx.dto.BaseResponse;
import com.carbonx.dto.FileStatusResponse;
import com.carbonx.exception.CarbonXException;
import com.carbonx.model.ResponseBody;
import com.carbonx.model.*;
import com.carbonx.service.*;
import com.carbonx.service.impl.DumpLoghubData;
import com.carbonx.utils.CarbonXUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@CrossOrigin
@RestController
@RequestMapping("/")
public class CarbonXController {

    @Value("${authentication.allowed}")
    Boolean authenticationAllowed;

    @Value("${api.base.url}")
    String baseUrl;

    @Autowired
    private CarbonXService carbonxService;

    @Autowired
    private VehicleMasterService vehicleMasterService;

    @Autowired
    private CarbonXStructureSheetService carbonXStructureSheetService;

    @Autowired
    private RawDataRulesStatusService rawDataRulesStatusService;

    @Autowired
    private ColumnOrderService columnOrderService;

    @Autowired
    private CarbonXScope3Service carbonXScope3Service;

    @Autowired
    private DumpLoghubData dumpLoghubData;

    private String getTokenFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        String token = null;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
        return token;
    }

    private String getTentantId(String token) {
        String tenantId = null;
        CarbonXUtils carbonXUtils = new CarbonXUtils();
        JSONObject claim = carbonXUtils.decodeToken(token, baseUrl);
        if (claim.has("tenant_id")) {
            tenantId = claim.getString("tenant_id");
        }
        return tenantId;
    }

    private ResponseEntity<Object> prepareErrorResponse(Exception exception) {
        HttpStatus status = null;
        BaseResponse response = new BaseResponse();
        response.setMessage(exception.getMessage());
        response.setSuccess(false);
        if (exception instanceof CarbonXException) {
            status = HttpStatus.BAD_REQUEST;
        } else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
        }
        return ResponseEntity.status(status).body(response);
    }

    private BaseResponse prepareErrorResponse(String message) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setSuccess(false);
        baseResponse.setMessage(message);
        return baseResponse;
    }

    // This API is not for external use, it just added as a fallback, if the trigger does not work
    @PostMapping("saveData")
    public ResponseEntity<Object> saveData(HttpServletRequest request) throws IOException {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ResponseEntity<ResponseBody> apiResponse = carbonxService.save(tenantId);
            body = apiResponse.getBody();
            status = apiResponse.getStatusCode();
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @GetMapping("getRecordsOld")
    public ResponseEntity<Object> getRecordsOld(HttpServletRequest request,
                                             @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
                                             @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
                                             @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
                                             @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
                                             @RequestParam(value = "createdDate", defaultValue = "0", required = false) long createdDate,
                                             //@RequestParam(value = "clientId", required = false) String clientId,
                                             @RequestParam(value = "scopeId", required = true) Integer scopeId,
                                             @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId,
                                             @RequestParam(value = "ids", required = false) String[] entityIdArr,
                                             @RequestParam(value = "idsAfter", required = false) Integer idsAfter,
                                             @RequestParam(value = "value1", required = false) String value1,
                                             @RequestParam(value = "value2", required = false) String value2,
                                             @RequestParam(value = "value3", required = false) String value3,
                                             @RequestParam(value = "value4", required = false) String value4,
                                             @RequestParam(value = "value5", required = false) String value5) {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }

            Map<String, String> searchParams = new HashMap<>();
            // Populate the searchParams map with provided values
            carbonxService.populateSearchParams(searchParams, value1, value2, value3, value4, value5);

            body = carbonxService.getAllExcelData(pageNumber, pageSize, sortBy, sortDir, createdDate,
                    tenantId, scopeId, entityId, entityIdArr, idsAfter, searchParams);
            status = HttpStatus.OK;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @PostMapping("getRecords")
    public ResponseEntity<Object> getRecords(HttpServletRequest request,
                                             @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
                                             @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
                                             @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
                                             @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
                                             @RequestParam(value = "createdDate", defaultValue = "0", required = false) long createdDate,
                                             //@RequestParam(value = "clientId", required = false) String clientId,
                                             @RequestParam(value = "scopeId", required = true) Integer scopeId,
                                             @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId,
                                             @RequestParam(value = "ids", required = false) String[] entityIdArr,
                                             @RequestParam(value = "idsAfter", required = false) Integer idsAfter,
                                             @RequestBody(required = false) Map<String, Map<String, String>> FilterBody) {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }

            Map<String, String> searchParams = new HashMap<>();
            if(FilterBody != null){
                Map<String, String> filters = FilterBody.get("filters");
                carbonxService.populateSearchParams(searchParams, filters);
            }
            // Populate the searchParams map with provided values


            body = carbonxService.getAllExcelData(pageNumber, pageSize, sortBy, sortDir, createdDate,
                    tenantId, scopeId, entityId, entityIdArr, idsAfter, searchParams);
            status = HttpStatus.OK;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @PostMapping("uploadFile")
    public ResponseEntity<Object> uploadFile(HttpServletRequest request, @RequestBody MultipartFile data,
                                             @RequestParam(value = "clientId", required = false) String clientId,
                                             @RequestParam(value = "scopeId", required = false) Integer scopeId,
                                             @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = true) Integer entityId,
                                             @RequestParam(value = "filePath", required = false) String filePath) throws IOException {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ResponseBody uploadFile = carbonxService.uploadFile(clientId, scopeId, entityId, filePath, data);
            status = HttpStatus.valueOf(uploadFile.getStatusCode());
            body = uploadFile;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @GetMapping("searchVehicleOld")
    public ResponseEntity<Object> searchVehicleOld(
            HttpServletRequest request,
            @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
            @RequestParam(value = "searchValue", required = false) String searchValue
            ) {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ApiResponse result = vehicleMasterService.searchVehicleOld(pageNumber, pageSize, sortBy, sortDir,
                    searchValue);
            status = HttpStatus.valueOf(result.getStatusCode());
            body = result;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @GetMapping("searchVehicleOld2")
    public ResponseEntity<Object> searchVehicle(
            HttpServletRequest request,
            @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
            @RequestParam(value = "value1", required = false) String value1,
            @RequestParam(value = "value2", required = false) String value2,
            @RequestParam(value = "value3", required = false) String value3,
            @RequestParam(value = "value4", required = false) String value4,
            @RequestParam(value = "value5", required = false) String value5) {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            Map<String, String> searchParams = new HashMap<>();
            // Populate the searchParams map with provided values
            vehicleMasterService.populateSearchParams(searchParams, value1, value2, value3, value4, value5);


            ApiResponse result = vehicleMasterService.searchVehicleOld(pageNumber, pageSize, sortBy, sortDir, searchParams);
            status = HttpStatus.valueOf(result.getStatusCode());
            body = result;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @PostMapping("searchVehicle")
    public ResponseEntity<Object> searchVehicle(
            HttpServletRequest request,
            @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
            @RequestBody(required = false) Map<String, Map<String, String>> FilterBody) { // Adjusted to accept a JSON object as input
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            Map<String, String> searchParams = new HashMap<>();
            if(FilterBody != null){
                Map<String, String> filters = FilterBody.get("filters");
                // Populate the searchParams map with provided values
                vehicleMasterService.populateSearchParams(searchParams, filters);
            }

            ApiResponse result = vehicleMasterService.searchVehicle(pageNumber, pageSize, sortBy, sortDir, searchParams);
            status = HttpStatus.valueOf(result.getStatusCode());
            body = result;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }


        @PostMapping("fileSaveWithPath")
    public ResponseEntity<ResponseBody> fileSaveWithPath(@RequestParam(value = "filePath", required = true) String filePath) throws FileNotFoundException {
        log.info("---File Path Name ---" + filePath);
        // No auth required as this is called from trigger
        return carbonxService.fileSaveWithPath(filePath, null, null, null);

    }

    @PostMapping("saveVehicleMaster")
    public ResponseEntity<Object> saveDataVehicleMaster(HttpServletRequest request, @RequestParam("file") MultipartFile file) {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ResponseEntity<ResponseBody> result = vehicleMasterService.saveDataVehicleMaster(file);
            status = result.getStatusCode();
            body = result.getBody();
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    @GetMapping("downloadScopesDataOld")
    public ResponseEntity<Resource> downloadScopesDataOld(
            @RequestParam(value = "pageNumber", required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
            @RequestParam(value = "clientId", required = true) String clientId,
            @RequestParam(value = "scopeId", required = true) Integer scopeId,
            @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId)
            throws IOException, SQLException {
        String tableName = CarbonXUtils.getTableName(clientId, scopeId, entityId);

        ByteArrayInputStream result = carbonxService.downloadScopesData(tableName, pageNumber, pageSize, sortBy, sortDir);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=" + CarbonXUtils.getScopeName(scopeId) + "-" + scopeId
                + "." + entityId + ".xlsx");
        headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
        headers.add("Pragma", "no-cache");
        headers.add("Expires", "0");

        return ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(new InputStreamResource(result));
    }

    @PostMapping("downloadScopesData")
    public ResponseEntity<Resource> downloadScopesData(
            @RequestParam(value = "pageNumber", required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
            @RequestParam(value = "clientId", required = true) String clientId,
            @RequestParam(value = "scopeId", required = true) Integer scopeId,
            @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId,
            @RequestParam(value = "createdDate", defaultValue = "0", required = false) long createdDate,
            @RequestBody(required = false) Map<String, Map<String, String>> FilterBody)
            throws IOException, SQLException {
        String tableName = CarbonXUtils.getTableName(clientId, scopeId, entityId);

        Map<String, String> searchParams = new HashMap<>();
        if(FilterBody != null){
            Map<String, String> filters = FilterBody.get("filters");
            carbonxService.populateSearchParams(searchParams, filters);
        }

        List<Scope3EntityNine> dataList = carbonxService.getAllExcelData(tableName, pageNumber, pageSize, sortBy, sortDir, createdDate, searchParams);

        ByteArrayInputStream result = carbonxService.downloadScope3EntityNineData(dataList);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=" + CarbonXUtils.getScopeName(scopeId) + "-" + scopeId
                + "." + entityId + ".xlsx");
        headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
        headers.add("Pragma", "no-cache");
        headers.add("Expires", "0");

        return ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(new InputStreamResource(result));
    }

    @PostMapping("downloadVehicleData")
    public ResponseEntity<Resource> downloadVehicleMasterData(
            @RequestParam(value = "pageNumber", required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir,
            @RequestBody(required = false) Map<String, Map<String, String>> FilterBody)
            throws IOException, SQLException {

        Map<String, String> searchParams = new HashMap<>();
        if(FilterBody != null){
            Map<String, String> filters = FilterBody.get("filters");
            // Populate the searchParams map with provided values
            vehicleMasterService.populateSearchParams(searchParams, filters);
        }

        List<VehicleMaster> dataList = carbonxService.getAllData(pageNumber, pageSize, sortBy, sortDir, searchParams);

        ByteArrayInputStream result = carbonxService.downloadVehicleMasterData(dataList);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=VehicleMaster.xlsx");
        headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
        headers.add("Pragma", "no-cache");
        headers.add("Expires", "0");

        return ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
                .body(new InputStreamResource(result));
    }

    @PostMapping("structuredSheetDataMappingOld")
    public ResponseEntity<ResponseBody> structuredSheetDataMappingOld(HttpServletRequest request,
                                                                   @RequestParam("file") MultipartFile file,
                                                                   @RequestParam(value = "scopeId", required = false) Integer scopeId,
                                                                   @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId,
                                                                   @RequestParam(value = "mode", required = true) String mode,
                                                                   @RequestParam(value = "monthsName", required = true) String monthSelected,
                                                                   @RequestParam(value = "years", required = true) Integer yearSelected) throws Exception {

        ResponseBody body = null;
        try {
            body = carbonXStructureSheetService.structuredSheetDataMappingOld(request, scopeId, entityId, mode, file, monthSelected, yearSelected);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
        } catch (CarbonXException exception) {
            body = new ResponseBody(AppConstants.FAILURE, exception.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        } catch (Exception exception) {
            body = new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, exception.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        }
    }

    @PostMapping("structuredSheetDataMappingOld2")
    public ResponseEntity<ResponseBody> structuredSheetDataMappingOld2(HttpServletRequest request,
                                                                   @RequestParam("file") MultipartFile file,
                                                                   @RequestParam(value = "scopeId", required = false) Integer scopeId,
                                                                   @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId,
                                                                   @RequestParam(value = "mode", required = true) String mode,
                                                                   @RequestParam(value = "monthsName", required = true) String monthSelected,
                                                                   @RequestParam(value = "years", required = true) Integer yearSelected) throws Exception {

        ResponseBody body = null;
        try {
            body = carbonXStructureSheetService.structuredSheetDataMappingOld2(request, scopeId, entityId, mode, file, monthSelected, yearSelected);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
        } catch (CarbonXException exception) {
            body = new ResponseBody(AppConstants.FAILURE, exception.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        } catch (Exception exception) {
            body = new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, exception.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        }
    }

    @PostMapping("structuredSheetDataMapping")
    public ResponseEntity<ResponseBody> structuredSheetDataMapping(HttpServletRequest request,
                                                                   @RequestParam("file") MultipartFile file,
                                                                   @RequestParam(value = "scopeId", required = false) Integer scopeId,
                                                                   @RequestParam(value = "entityId", defaultValue = AppConstants.ENTITYID, required = false) Integer entityId,
                                                                   @RequestParam(value = "mode", required = true) String mode,
                                                                   @RequestParam(value = "monthsName", required = true) String monthSelected,
                                                                   @RequestParam(value = "years", required = true) Integer yearSelected) throws Exception {

        ResponseBody body = null;
        try {
            body = carbonXStructureSheetService.structuredSheetDataMapping(request, scopeId, entityId, mode, file, monthSelected, yearSelected);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(body);
        } catch (CarbonXException exception) {
            body = new ResponseBody(AppConstants.FAILURE, exception.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        } catch (Exception exception) {
            body = new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, exception.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
        }
    }

    @GetMapping("getStructuredSheetRecords")
    public ResponseEntity<ApiResponse> getStructuredSheetStatus(
            @RequestParam(value = "start_date", required = false) String startDate,
            @RequestParam(value = "end_date", required = false) String endDate,
            @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize) {
        ApiResponse allPost = this.carbonXStructureSheetService.getStructuredSheetRecords(startDate, endDate, pageNumber, pageSize);
        return ResponseEntity.ok(allPost);
    }

    @GetMapping("getStructuredSheetStatus")
    public ResponseEntity<StructuredSheetStatusApiResponse> getStructuredSheetStatus(
            @RequestParam(value = "start_date", required = false) String startDate,
            @RequestParam(value = "end_date", required = false) String endDate) {
        StructuredSheetStatusApiResponse allPost = this.carbonXStructureSheetService
                .getStructuredSheetStatus(startDate, endDate);
        return ResponseEntity.ok(allPost);
    }

    @GetMapping("getStructureScopesRules")
    public ResponseEntity<ApiResponse> getStructureScopesRules(
            @RequestParam(value = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(value = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(value = "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
            @RequestParam(value = "sortDir", defaultValue = AppConstants.SORT_DIR, required = false) String sortDir) {
        ApiResponse allStructureRule = this.carbonXStructureSheetService.getStructureScopesRules(pageNumber, pageSize,
                sortBy, sortDir);
        return ResponseEntity.ok(allStructureRule);
    }

    @GetMapping("getSkippedRowGraphData")
    public ResponseEntity<SkippedRowGraphResponse> getSkippedRowGraphData(
            @RequestParam(value = "start_date", required = false) String startDate,
            @RequestParam(value = "end_date", required = false) String endDate) {
        SkippedRowGraphResponse allPost = rawDataRulesStatusService.getSkippeRowGraphData(startDate, endDate);
        return ResponseEntity.ok(allPost);
    }

    @GetMapping("checkFileStatus")
    public ResponseEntity<FileStatusResponse> checkFileStatus(@RequestParam(value = "referenceId") String referenceId) {
        ResponseEntity<FileStatusResponse> responseEntity = null;
        FileStatusResponse response = new FileStatusResponse();
        try {
            boolean isProcessed = carbonxService.isFileProcessed(referenceId);
            response.setProcessed(isProcessed);
            response.setStatusCode(AppConstants.SUCCESS);
            response.setSuccess(true);
            responseEntity = ResponseEntity.ok(response);
        } catch (CarbonXException exception) {
            response.setStatusCode(AppConstants.FAILURE);
            response.setSuccess(false);
            response.setMessage(exception.getMessage());
            responseEntity = ResponseEntity.badRequest().body(response);
        } catch (Exception exception) {
            response.setStatusCode(AppConstants.INTERNAL_SERVER_ERROR);
            response.setSuccess(false);
            response.setMessage(exception.getMessage());
            responseEntity = ResponseEntity.internalServerError().body(response);
        }
        return responseEntity;
    }

    @PostMapping("/setColumnOrder")
    public ResponseEntity<Object> saveUpdateColumnOrder(HttpServletRequest request, @RequestParam(value = "scopeId", required = false, defaultValue = "3") int scopeId,
                                                        @RequestParam(value = "entityId", defaultValue = "9", required = false) int entityId,
                                                        @RequestBody List<ColumnOrder> columnOrderList) {
        ResponseEntity<Object> returnValue = null;
        try {
            columnOrderService.addUpdateColumnOrder(request, columnOrderList, scopeId, entityId);
            returnValue = ResponseEntity.ok(null);
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return returnValue;
    }

    @GetMapping("/getColumnOrder")
    public ResponseEntity<Object> getColumnOrder(HttpServletRequest request, @RequestParam(value = "scopeId", required = false, defaultValue = "3") int scopeId,
                                                 @RequestParam(value = "entityId", defaultValue = "9", required = false) int entityId) {
        ResponseEntity<Object> returnValue = null;
        ApiResponse apiResponse = new ApiResponse();
        try {
            List<ColumnOrder> result = columnOrderService.getColumnOrder(request, scopeId, entityId);
            ApiResponse.EDMData data = new ApiResponse.EDMData();
            data.setData(result);
            apiResponse.setStatusCode(AppConstants.SUCCESS);
            apiResponse.setSuccess(true);
            apiResponse.setResult(data);
            returnValue = ResponseEntity.ok(apiResponse);
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return returnValue;
    }

    @GetMapping("downloadSkippedRawData")
    public ResponseEntity<Object> downloadSkippedRawData(HttpServletRequest request,
                                                         @RequestParam(value = "referenceId") String referenceId) {
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ByteArrayInputStream result = carbonxService.downloadSkippedRawData(referenceId, tenantId);
            if (result == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch file"));
            }
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=" + referenceId + ".xlsx");
            headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
            headers.add("Pragma", "no-cache");
            headers.add("Expires", "0");
            return ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(new InputStreamResource(result));
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
    }

    @GetMapping("downloadRawData")
    public ResponseEntity<Object> downloadRawData(HttpServletRequest request,
                                                         @RequestParam(value = "referenceId") String referenceId) {
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ByteArrayInputStream result = carbonxService.downloadRawData(referenceId, tenantId);
            if (result == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch file"));
            }
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=" + referenceId + ".xlsx");
            headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
            headers.add("Pragma", "no-cache");
            headers.add("Expires", "0");
            return ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(new InputStreamResource(result));
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
    }

    @GetMapping("downloadArchiveData")
    public ResponseEntity<Object> downloadArchiveData(HttpServletRequest request,
                                                         @RequestParam(value = "referenceId") String referenceId) {
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            ByteArrayInputStream result = carbonxService.downloadArchiveData(referenceId, tenantId);
            if (result == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch file"));
            }
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=" + referenceId + ".xlsx");
            headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
            headers.add("Pragma", "no-cache");
            headers.add("Expires", "0");
            return ResponseEntity.ok().headers(headers).contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                    .body(new InputStreamResource(result));
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
    }

    @PostMapping("editScopeThreeEntityNineData")
    public ResponseEntity<Object> editScopeThreeEntityNineData(HttpServletRequest request, @RequestBody Scope3EntityNine entityNine) {
        HttpStatus status = null;
        Object body = null;
        try {
            String token = getTokenFromRequest(request);
            if (StringUtils.isBlank(token)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(prepareErrorResponse("Token missing"));
            }
            String tenantId = getTentantId(token);
            if (StringUtils.isBlank(tenantId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(prepareErrorResponse("Unable to fetch client"));
            }
            entityNine = carbonXScope3Service.editScope3EntityNine(entityNine);
            //body = entityNine;
            status = HttpStatus.CREATED;
        } catch (Exception exception) {
            return prepareErrorResponse(exception);
        }
        return ResponseEntity.status(status).body(body);
    }

    // These 2 are added just to dump the data from log hub, these are not for external use
    @PostMapping("dumpGeoCode")
    public ResponseEntity<ResponseBody> dumpGeoCode(HttpServletRequest request,
                                                    @RequestParam("file") MultipartFile file,
                                                    @RequestParam(value = "mode") String mode) throws Exception {
        dumpLoghubData.dumpGeoCode(file, mode);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @PostMapping("dumpDistance")
    public ResponseEntity<ResponseBody> dumpDistance(HttpServletRequest request,
                                                     @RequestParam("file") MultipartFile file,
                                                     @RequestParam(value = "mode") String mode) throws Exception {
        dumpLoghubData.dumpDistance(file, mode);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
