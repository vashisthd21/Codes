package com.carbonx.service.impl;

import com.carbonx.constants.AppConstants;
import com.carbonx.constants.Constants;
import com.carbonx.model.ApiResponse;
import com.carbonx.model.Scope2Entity;
import com.carbonx.repository.ClientPriorityCofigRepository;
import com.carbonx.repository.Scope2EntityRepository;
import com.carbonx.repository.VehicleMasterRepository;
import com.carbonx.service.CarbonXScope2Service;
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
public class CarbonXScope2ServiceImpl implements CarbonXScope2Service {

    CheckComputationFormulas checkcomputationformulas = new CheckComputationFormulas();

    @Autowired
    private Scope2EntityRepository scope2EntityRepository;

    @Autowired
    private VehicleMasterRepository vehicleMasterRepository;

    @Autowired
    private ClientPriorityCofigRepository clientPriorityCofigRepository;

    public static String duplicateConstrainsErrorClass = "org.springframework.dao.DataIntegrityViolationException";

    @Override
    public List<Row> scope2EntitySetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope2Entity scope2Entity = new Scope2Entity();
            if (!isBlank) {
                int count = 0;
                // skip 0
                count++;
                scope2Entity.setScopeCategory(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setRegion(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setCountry(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity
                        .setBuID(UUID.fromString(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope2Entity.setBuName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope2Entity.setTeamName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setActivity(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setSubActivity(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setRecordID(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setEnergyType(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setEnergyProviderName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setEnergyProviderLocation(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setEnergyConsumedQuantity(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope2Entity.setEnergyConsumedQuantityUnit(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setIsRenewable(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Boolean.class));
                scope2Entity.setCost(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Double.class));
                scope2Entity.setCostUnit(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setDataQualityType(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope2Entity.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope2Entity.setScope2Emissions(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());

                String getFormulas = checkcomputationformulas.checkFormulasOfScope2Entity(scope2Entity);
                scope2Entity.setMethodName(getFormulas);
                scope2Entity.setClientId(tenantId);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope2EntityRepository.save(scope2Entity);
                    } catch (Exception e) {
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

    @Override
    public void scope2EntityResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                     Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope2Entity> scope2Entity = checkcomputationformulas.getPriorityMethodsScope2(p, data, createdDate,
                clientId, scopeId, entityId, scope2EntityRepository, vehicleMasterRepository,
                clientPriorityCofigRepository, entityIdArr);
        List<Scope2Entity> scope2EntityContent = scope2Entity.getContent();

        data.setData(scope2EntityContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope2Entity.getNumber());
        apiResponse.setPageSize(scope2Entity.getSize());
        apiResponse.setTotalElement(scope2Entity.getTotalElements());
        apiResponse.setTotalPages(scope2Entity.getTotalPages());
        apiResponse.setLastPage(scope2Entity.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

}
