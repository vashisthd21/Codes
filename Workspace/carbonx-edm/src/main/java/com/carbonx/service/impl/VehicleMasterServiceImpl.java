package com.carbonx.service.impl;

import com.carbonx.constants.AppConstants;
import com.carbonx.model.ApiResponse;
import com.carbonx.model.ResponseBody;
import com.carbonx.model.VehicleMaster;
import com.carbonx.repository.VehicleMasterRepository;
import com.carbonx.service.VehicleMasterService;
import com.nimbusds.oauth2.sdk.util.StringUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.io.IOException;
import java.util.*;

@Service
public class VehicleMasterServiceImpl implements VehicleMasterService {

    @Autowired
    private VehicleMasterRepository vehicleMasterRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ResponseEntity<ResponseBody> saveDataVehicleMaster(MultipartFile file) throws IOException {

        String message = null;
        try {
            if (FilenameUtils.isExtension(file.getOriginalFilename(), "xlsx")) {

                XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
                XSSFSheet sheet = workbook.getSheetAt(0);

                Iterator<Row> rows = sheet.iterator();
                if (rows.hasNext()) {
                    rows.next();
                }

                List<VehicleMaster> listVehicleMaster = new ArrayList<VehicleMaster>();

                while (rows.hasNext()) {
                    Row currentRow = rows.next();
                    boolean isBlank = true;
                    for (Cell cell : currentRow)
                        if (cell.getCellType() != CellType.BLANK) {
                            isBlank = false;
                            break;
                        }
                    if (!isBlank) {
                        int count = 0;
                        VehicleMaster vehicleMaster = new VehicleMaster();
                        vehicleMaster.setTransporterName(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setTransporterId(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setModeOfTransport(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setVehicleNumber(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setFleetOwnership(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setFuelType(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setFuelName(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setFuelEconomy(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setDefraVehicleType(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setDefraVehicleCategory(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setDefraVehicleSubCategory(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setDefraVehicleFuel(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setDefraVehicleLoad(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setEpaVehicleType(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setEpaVehicleFuel(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        Cell vehicleYear = currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK);
                        String vehicleYearValue = vehicleYear.toString().trim();
                        if (vehicleYearValue != null && !vehicleYearValue.isEmpty() && !vehicleYearValue.isBlank()) {
                            vehicleYearValue = vehicleYearValue.replace(".0", "");
                            vehicleMaster.setVehicleYear(vehicleYearValue);
                        }
                        vehicleMaster.setBatteryPowered(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setRouteName(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setRouteId(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setCases(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setCartoons(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setPallets(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setBoxes(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setMisc(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setVolumetricDetails(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setTonnageCapacity(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setNetworkId(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setBuId(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setTeamId(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setCostOfUtilisation(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setMakeAndModel(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setEngineCapacity(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setMaxDistancePerDay(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());
                        vehicleMaster.setMaxTripsPerDay(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString());


                        listVehicleMaster.add(vehicleMaster);
                    }
                    vehicleMasterRepository.saveAll(listVehicleMaster);
                }
            }
        } catch (IOException e) {
            System.out.println(e);
            message = "Error! data not saved !!";
            return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.INTERNAL_SERVER_ERROR, message),
                    HttpStatus.BAD_REQUEST);
        }
        message = "Data has been saved successfully!!";
        return new ResponseEntity<ResponseBody>(new ResponseBody(AppConstants.SUCCESS, message, true), HttpStatus.OK);
    }

    @Override
    public ResponseBody saveVehicleData(VehicleMaster vehicleMaster) {
        String message = "";
        try {
            vehicleMasterRepository.save(vehicleMaster);
        } catch (Exception e) {
            message = "Something went wrong, please try again later !!";
            return new ResponseBody(AppConstants.FAILURE, message);
        }
        message = " Save Data successfully !!!";
        return new ResponseBody(AppConstants.SUCCESS, message);
    }

    @Override
    public ResponseBody updateVehicleData(VehicleMaster vehicleMaster) {
        String message = "";
        try {
            long id = vehicleMaster.getId();
            if (vehicleMasterRepository.existsById(id)) {
                vehicleMasterRepository.save(vehicleMaster);
            } else {
                message = "This id is Not Exist !!";
                return new ResponseBody(AppConstants.FAILURE, message);
            }
        } catch (Exception e) {
            message = "Something went wrong, please try again later !!";
            return new ResponseBody(AppConstants.FAILURE, message);
        }
        message = " Update Data successfully !!!";
        return new ResponseBody(AppConstants.SUCCESS, message);
    }

    @Override
    public Optional<VehicleMaster> findVehicleDataByID(long id) {
        Optional<VehicleMaster> vehicleMaster = null;
        if (vehicleMasterRepository.existsById(id)) {
            vehicleMaster = vehicleMasterRepository.findById(id);
        } else {
//				return new	ApiResponse(false,AppConstants.FAILURE , "This id is Not Exist !!");
        }
        return vehicleMaster;
    }

    @Override
    public ApiResponse searchVehicleOld(Integer pageNumber, Integer pageSize, String sortBy, String sortDir,
                                     String searchValue) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable p = PageRequest.of(pageNumber, pageSize, sort);

        ApiResponse apiResponse = new ApiResponse();

        Page<VehicleMaster> vehicleMaster = vehicleMasterRepository.findVehicleMaster(searchValue, p);

        List<VehicleMaster> Scope1EntityContent = vehicleMaster.getContent();

        ApiResponse.EDMData data = new ApiResponse.EDMData();
        data.setData(Scope1EntityContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(vehicleMaster.getNumber());
        apiResponse.setPageSize(vehicleMaster.getSize());
        apiResponse.setTotalElement(vehicleMaster.getTotalElements());
        apiResponse.setTotalPages(vehicleMaster.getTotalPages());
        apiResponse.setLastPage(vehicleMaster.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);

        apiResponse.setMessage("Data fetched successfully");
        return apiResponse;
    }

    @Override
    public ApiResponse searchVehicleOld(Integer pageNumber, Integer pageSize, String sortBy, String sortDir, Map<String, String> searchParam) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        ApiResponse apiResponse = new ApiResponse();

        // Extract column name and value from the searchParam map
        String column1 = searchParam.get("column1");
        String value1 = searchParam.get("value1");
        String column2 = searchParam.get("column2");
        String value2 = searchParam.get("value2");
        String column3 = searchParam.get("column3");
        String value3 = searchParam.get("value3");
        String column4 = searchParam.get("column4");
        String value4 = searchParam.get("value4");
        String column5 = searchParam.get("column5");
        String value5 = searchParam.get("value5");

        // Call the repository method with dynamic column name
        //Page<VehicleMaster> vehicleMaster = vehicleMasterRepository.findVehicleMasterUsingFilter(column1, value1, pageable);
        Page<VehicleMaster> vehicleMaster = findVehicleMasterUsingFilter(column1, column2, column3, column4, column5, value1, value2, value3, value4, value5, pageable);

        List<VehicleMaster> Scope1EntityContent = vehicleMaster.getContent();

        ApiResponse.EDMData data = new ApiResponse.EDMData();
        data.setData(Scope1EntityContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(vehicleMaster.getNumber());
        apiResponse.setPageSize(vehicleMaster.getSize());
        apiResponse.setTotalElement(vehicleMaster.getTotalElements());
        apiResponse.setTotalPages(vehicleMaster.getTotalPages());
        apiResponse.setLastPage(vehicleMaster.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);

        apiResponse.setMessage("Data fetched successfully");
        return apiResponse;
    }

    public Page<VehicleMaster> findVehicleMasterUsingFilter(String column1, String column2, String column3, String column4, String column5,
                                                            String value1, String value2, String value3, String value4, String value5, Pageable pageable) {
        String jpql = "SELECT vm FROM VehicleMaster vm WHERE 1=1";
        TypedQuery<VehicleMaster> query;

        // Add conditions for each provided column and value pair
        if (StringUtils.isNotBlank(value1)) {
            jpql += " AND (:value1 is null or :value1 = '' OR lower(vm." + column1 + ") = lower(:value1))";
        }
        if (StringUtils.isNotBlank(value2)) {
            jpql += " AND (:value2 is null or :value2 = '' OR lower(vm." + column2 + ") = lower(:value2))";
        }
        if (StringUtils.isNotBlank(value3)) {
            jpql += " AND (:value3 is null or :value3 = '' OR lower(vm." + column3 + ") = lower(:value3))";
        }
        if (StringUtils.isNotBlank(value4)) {
            jpql += " AND (:value4 is null or :value4 = '' OR lower(vm." + column4 + ") = lower(:value4))";
        }
        if (StringUtils.isNotBlank(value5)) {
            jpql += " AND (:value5 is null or :value5 = '' OR lower(vm." + column5 + ") = lower(:value5))";
        }

        // Create the query with the constructed JPQL
        query = entityManager.createQuery(jpql, VehicleMaster.class);

        // Set parameter values for each column
        if (StringUtils.isNotBlank(value1)) {
            query.setParameter("value1", value1);
        }
        if (StringUtils.isNotBlank(value2)) {
            query.setParameter("value2", value2);
        }
        if (StringUtils.isNotBlank(value3)) {
            query.setParameter("value3", value3);
        }
        if (StringUtils.isNotBlank(value4)) {
            query.setParameter("value4", value4);
        }
        if (StringUtils.isNotBlank(value5)) {
            query.setParameter("value5", value5);
        }

        // Paginate the results
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        // Execute the query and return the result
        List<VehicleMaster> resultList = query.getResultList();

        long total = (StringUtils.isBlank(value1) && StringUtils.isBlank(value2) && StringUtils.isBlank(value3)
                && StringUtils.isBlank(value4) && StringUtils.isBlank(value5))
                ? countTotalResults()
                : countTotalResults(column1, column2, column3, column4, column5, value1, value2, value3, value4, value5);

        return new PageImpl<>(resultList, pageable, total);
    }

    // Helper method to count total results for pagination without filtering
    private long countTotalResults() {
        String countJpql = "SELECT COUNT(vm) FROM VehicleMaster vm";
        return entityManager.createQuery(countJpql, Long.class).getSingleResult();
    }

    private long countTotalResults(String column1, String column2, String column3, String column4, String column5,
                                   String value1, String value2, String value3, String value4, String value5) {
        String jpql = "SELECT COUNT(vm) FROM VehicleMaster vm WHERE 1=1"; // Start the query with a dummy condition to ensure correct concatenation

        // Add conditions for each provided column and value pair
        if (StringUtils.isNotBlank(value1)) {
            jpql += " AND (:value1 is null or :value1 = '' OR lower(vm." + column1 + ") = lower(:value1))";
        }
        if (StringUtils.isNotBlank(value2)) {
            jpql += " AND (:value2 is null or :value2 = '' OR lower(vm." + column2 + ") = lower(:value2))";
        }
        if (StringUtils.isNotBlank(value3)) {
            jpql += " AND (:value3 is null or :value3 = '' OR lower(vm." + column3 + ") = lower(:value3))";
        }
        if (StringUtils.isNotBlank(value4)) {
            jpql += " AND (:value4 is null or :value4 = '' OR lower(vm." + column4 + ") = lower(:value4))";
        }
        if (StringUtils.isNotBlank(value5)) {
            jpql += " AND (:value5 is null or :value5 = '' OR lower(vm." + column5 + ") = lower(:value5))";
        }

        // Create the query with the constructed JPQL
        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);

        // Set parameter values for each column
        if (StringUtils.isNotBlank(value1)) {
            query.setParameter("value1", value1);
        }
        if (StringUtils.isNotBlank(value2)) {
            query.setParameter("value2", value2);
        }
        if (StringUtils.isNotBlank(value3)) {
            query.setParameter("value3", value3);
        }
        if (StringUtils.isNotBlank(value4)) {
            query.setParameter("value4", value4);
        }
        if (StringUtils.isNotBlank(value5)) {
            query.setParameter("value5", value5);
        }

        // Execute the query and return the result
        return query.getSingleResult();
    }

    // Helper method to populate the searchParams map with provided values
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

    public ApiResponse searchVehicle(
            Integer pageNumber,
            Integer pageSize,
            String sortBy,
            String sortDir,
            Map<String, String> searchParams) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        ApiResponse apiResponse = new ApiResponse();

        // Use the repository to get the filtered data
        Page<VehicleMaster> vehicleMaster = findVehicleMasterUsingFilter(searchParams, pageable);

        List<VehicleMaster> Scope1EntityContent = vehicleMaster.getContent();

        ApiResponse.EDMData data = new ApiResponse.EDMData();
        data.setData(Scope1EntityContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(vehicleMaster.getNumber());
        apiResponse.setPageSize(vehicleMaster.getSize());
        apiResponse.setTotalElement(vehicleMaster.getTotalElements());
        apiResponse.setTotalPages(vehicleMaster.getTotalPages());
        apiResponse.setLastPage(vehicleMaster.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);

        apiResponse.setMessage("Data fetched successfully");
        return apiResponse;
    }

    // Constructs and executes the JPQL query for filtering
    public Page<VehicleMaster> findVehicleMasterUsingFilter(Map<String, String> searchParams, Pageable pageable) {
        String jpql = "SELECT vm FROM VehicleMaster vm WHERE 1=1";

        for (Map.Entry<String, String> entry : searchParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty()) {
                if(value.equalsIgnoreCase("NA"))
                    jpql += " AND (lower(vm." + key + ") = '' or lower(vm." + key + ") IS NULL)";
                else
                    jpql += " AND lower(vm." + key + ") = lower(:value_" + key + ")";
            }
        }

        TypedQuery<VehicleMaster> query = entityManager.createQuery(jpql, VehicleMaster.class);

        // Set query parameters
        for (Map.Entry<String, String> entry : searchParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty() && !value.equalsIgnoreCase("NA")) {
                query.setParameter("value_" + key, value);
            }
        }

        // Apply pagination
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        return new PageImpl<>(query.getResultList(), pageable, countTotalResults(searchParams));
    }

    // Helper method to count total results based on search parameters
    private long countTotalResults(Map<String, String> searchParams) {
        String jpql = "SELECT COUNT(vm) FROM VehicleMaster vm WHERE 1=1";

        for (Map.Entry<String, String> entry : searchParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty()) {
                if(value.equalsIgnoreCase("NA"))
                    jpql += " AND (lower(vm." + key + ") = '' or lower(vm." + key + ") IS NULL)";
                else
                    jpql += " AND lower(vm." + key + ") = lower(:value_" + key + ")";
            }
        }

        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);

        for (Map.Entry<String, String> entry : searchParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            if (value != null && !value.isEmpty() && !value.equalsIgnoreCase("NA")) {
                query.setParameter("value_" + key, value);
            }
        }

        return query.getSingleResult();
    }

}
