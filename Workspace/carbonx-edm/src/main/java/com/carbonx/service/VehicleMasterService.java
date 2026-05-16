package com.carbonx.service;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.carbonx.model.ApiResponse;
import com.carbonx.model.ResponseBody;
import com.carbonx.model.VehicleMaster;

public interface VehicleMasterService {

	ResponseEntity<ResponseBody> saveDataVehicleMaster(MultipartFile file) throws IOException;

	public ResponseBody saveVehicleData(VehicleMaster vehicleMaster);

	public ResponseBody updateVehicleData(VehicleMaster vehicleMaster);

	public Optional<VehicleMaster> findVehicleDataByID(long id);

	public ApiResponse searchVehicleOld(Integer pageNumber, Integer pageSize, String sortBy, String sortDir,
			String searchValue);

	public ApiResponse searchVehicleOld(Integer pageNumber, Integer pageSize, String sortBy, String sortDir,
									 Map<String, String> searchParam);

	public ApiResponse searchVehicle(Integer pageNumber, Integer pageSize, String sortBy, String sortDir,
									 Map<String, String> searchParam);

	public void populateSearchParams(Map<String, String> searchParam, String... values);

	public void populateSearchParams(Map<String, String> searchParam, Map<String, String> filters);
}
