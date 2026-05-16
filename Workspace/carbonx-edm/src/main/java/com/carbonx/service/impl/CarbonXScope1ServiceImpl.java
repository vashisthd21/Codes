package com.carbonx.service.impl;

import com.carbonx.constants.AppConstants;
import com.carbonx.constants.Constants;
import com.carbonx.model.ApiResponse;
import com.carbonx.model.Scope1Entity;
import com.carbonx.repository.ClientPriorityCofigRepository;
import com.carbonx.repository.Scope1EntityRepository;
import com.carbonx.repository.VehicleMasterRepository;
import com.carbonx.service.CarbonXScope1Service;
import com.carbonx.utils.CarbonXUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@Service
public class CarbonXScope1ServiceImpl implements CarbonXScope1Service {

    @Autowired
    private Scope1EntityRepository scope1EntityRepository;

    @Autowired
    private VehicleMasterRepository vehicleMasterRepository;

    @Autowired
    private ClientPriorityCofigRepository clientPriorityCofigRepository;

    CheckComputationFormulas checkcomputationformulas = new CheckComputationFormulas();

    public static String duplicateConstrainsErrorClass = "org.springframework.dao.DataIntegrityViolationException";

    @Override
    public List<Row> scope1EntitySetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
                                        String tenantId) {
        rowList = new ArrayList<Row>();
        while (rows.hasNext()) {
            Row currentRow = rows.next();
            boolean isBlank = true;
            for (Cell cell : currentRow)
                if (cell.getCellType() != CellType.BLANK) {
                    isBlank = false;
                    break;
                }
            Scope1Entity scope1Entity = new Scope1Entity();
            if (!isBlank) {
                int count = 0;
                // Skip 0
                count++;
                int EntityId = (int) currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .getNumericCellValue();
                scope1Entity.setEntity(EntityId);
                scope1Entity.setRegion(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setCountry(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope1Entity.setBuName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope1Entity.setTeamName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setActivity(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setSubActivity(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity
                        .setName(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setDescription(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setQuantity(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope1Entity.setTotalWeight(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope1Entity.setWeightUnit(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setSupplierSpecificEF(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setTotalGoodServiceCost(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                int VehicleID = (int) currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .getNumericCellValue();
                scope1Entity.setVehicleID(VehicleID);
                scope1Entity.setFuelType(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setFuelName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setFuelQuantity(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope1Entity.setFuelQuantityUnit(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setFuelCost(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope1Entity.setFuelCostUnit(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setTransactionDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope1Entity.setDistance(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope1Entity.setDistanceUnit(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setLocationID(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setSourceID(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setProcessID(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity
                        .setPoId(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setEnergyType(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setEnergyProviderName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setEnergyProviderLocation(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setEnergyConsumedQuantity(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setEnergyEmissionFactor(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setQuantityOfRefrigerantLeakage(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope1Entity.setRefrigerantGasLeakageName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setRefrigerantGasLeakageType(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setRefrigerantGasEmissionIncludes(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope1Entity.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope1Entity.setTotalScope1Emission(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                String getFormulas = checkcomputationformulas.checkFormulasOfScope1Entity(scope1Entity);
                scope1Entity.setMethodName(getFormulas);
                scope1Entity.setClientId(tenantId);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope1EntityRepository.save(scope1Entity);
                    } catch (Exception e) {
                        System.out.println(e.getClass().getName().toString());
                        String className = e.getClass().getName().toString();
                        if (!duplicateConstrainsErrorClass.equals(className)) {
                            rowList.add(currentRow);
                        }
                    }
                }
            }
        }
        return rowList;
    }

    public void scope1EntityResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                     Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope1Entity> scope1Entity = checkcomputationformulas.getPriorityMethodsScope1(p, data, createdDate,
                clientId, scopeId, entityId, scope1EntityRepository, vehicleMasterRepository,
                clientPriorityCofigRepository, entityIdArr);
        List<Scope1Entity> Scope1EntityContent = scope1Entity.getContent();

        data.setData(Scope1EntityContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope1Entity.getNumber());
        apiResponse.setPageSize(scope1Entity.getSize());
        apiResponse.setTotalElement(scope1Entity.getTotalElements());
        apiResponse.setTotalPages(scope1Entity.getTotalPages());
        apiResponse.setLastPage(scope1Entity.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

}
