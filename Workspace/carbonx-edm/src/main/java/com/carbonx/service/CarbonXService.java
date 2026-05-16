package com.carbonx.service;

import com.carbonx.model.ApiResponse;
import com.carbonx.model.ResponseBody;
import com.carbonx.model.Scope3EntityNine;
import com.carbonx.model.VehicleMaster;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface CarbonXService {

    ResponseEntity<ResponseBody> save(String tenantId) throws FileNotFoundException;

    ApiResponse getAllExcelData(Integer pageNumber, Integer pageSize, String sortBy, String sortDir, long createdDate, String clientId,
                                Integer scopeId, Integer entityId, String[] entityIdArr, Integer idsAfter, Map<String, String> searchParam);

    ResponseBody uploadFile(String clientId, Integer scopeId, Integer entityId, String filePath, MultipartFile data);

    ResponseEntity<ResponseBody> fileSaveWithPath(String filePath, String token, String mode, String transaction_date);

    ByteArrayInputStream downloadScopesData(String tableName, Integer pageNumber, Integer pageSize, String sortBy, String sortDir) throws IOException, SQLException;

    List<Scope3EntityNine> getAllExcelData(String tableName, Integer pageNumber, Integer pageSize, String sortBy, String sortDir,
                long createdDate, Map<String, String> searchParam);

    ByteArrayInputStream downloadScope3EntityNineData(List<Scope3EntityNine> dataList) throws IOException, SQLException;

    ByteArrayInputStream downloadVehicleMasterData(List<VehicleMaster> dataList) throws IOException, SQLException;

    List<VehicleMaster> getAllData(Integer pageIdex, Integer pageSize, String sortBy, String sortDir, Map<String, String> searchParam);

    boolean isFileProcessed(String referenceId);

    ByteArrayInputStream downloadSkippedRawData(String referenceId, String clientId);

    ByteArrayInputStream downloadRawData(String referenceId, String clientId);

    ByteArrayInputStream downloadArchiveData(String referenceId, String clientId);

    void callSP_store_scope3entity9_data(Map<String, Integer> yearMonth, List<String> modes);

    void call_get_milkrun_mapping(Map<String, Integer> yearMonth, List<String> modes);

    void get_milkrun_detail(List<Integer> milkrunSPResponse);

    List<Integer> findMaxMilkrunId(Map<String, Integer> yearMonth, List<String > modes);

    public void populateSearchParams(Map<String, String> searchParam, String... values);

    public void populateSearchParams(Map<String, String> searchParam, Map<String, String> filters);
}
