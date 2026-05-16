package com.carbonx.service.impl;

import com.carbonx.constants.AppConstants;
import com.carbonx.constants.Constants;
import com.carbonx.exception.CarbonXException;
import com.carbonx.model.*;
import com.carbonx.repository.*;
import com.carbonx.service.CarbonXScope3Service;
import com.carbonx.utils.CarbonXUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.sql.Date;
import java.util.*;

@Service
public class CarbonXScope3ServiceImpl implements CarbonXScope3Service {

    CheckComputationFormulas checkcomputationformulas = new CheckComputationFormulas();

    @Autowired
    private Scope3EntityOneRepository scope3EntityOneRepository;

    @Autowired
    private Scope3EntityTwoRepository scope3EntityTwoRepository;

    @Autowired
    private Scope3EntityThreeRepository scope3EntityThreeRepository;

    @Autowired
    private Scope3EntityFourRepository scope3EntityFourRepository;

    @Autowired
    private Scope3EntityFiveRepository scope3EntityFiveRepository;

    @Autowired
    private Scope3EntitySixRepository scope3EntitySixRepository;

    @Autowired
    private Scope3EntitySevenRepository scope3EntitySevenRepository;

    @Autowired
    private Scope3EntityEightRepository scope3EntityEightRepository;

    @Autowired
    private Scope3EntityNineRepository scope3EntityNineRepository;



//    @Override
//    @Transactional
//    public void callSP_store_scope3entity9_data(){
//        scope3EntityNineRepository.callSP_store_scope3entity9_data();
//    }



    @Autowired
    private Scope3EntityNineRepository_Temp scope3EntityNineRepository_temp;

    @Autowired
    private Scope3EntityTenRepository scope3EntityTenRepository;

    @Autowired
    private Scope3EntityElevenRepository scope3EntityElevenRepository;

    @Autowired
    private Scope3EntityTwelveRepository scope3EntityTwelveRepository;

    @Autowired
    private Scope3EntityThirteenRepository scope3EntityThirteenRepository;

    @Autowired
    private Scope3EntityFourteenRepository scope3EntityFourteenRepository;

    @Autowired
    private Scope3EntityFifteenRepository scope3EntityFifteenRepository;

    @Autowired
    private ClientPriorityCofigRepository clientPriorityCofigReposotory;

    @Autowired
    private VehicleMasterRepository vehicleMasterRepository;

    @PersistenceContext
    private EntityManager entityManager;


    public static String duplicateConstrainsErrorClass = "org.springframework.dao.DataIntegrityViolationException";

    @Override
    public void saveScope3Entity9_temp_Data(Scope3EntityNine_Temp scope3EntityNineTemp){
        scope3EntityNineRepository_temp.save(scope3EntityNineTemp);
    }

    @Override
    public void deleteTable_Scope3Entity9_temp(Map<String, Integer> yearMonth, List<String> modes) {

        scope3EntityNineRepository_temp.deleteTable_Scope3entity9_temp(yearMonth.get("month_selected"), yearMonth.get("year_selected"), modes);

    }

    // scope3 Entity One Entity Service method

    @Override
    public List<Row> scope3EntityOneSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityOne scope3OneEntity = new Scope3EntityOne();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;
                scope3OneEntity
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3OneEntity
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3OneEntity.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setPurchaseID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setDateOfPurchase(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3OneEntity.setPurchaseType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setSupplierID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setSupplierName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setQuantity(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3OneEntity.setWeightPerUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setTotalWeight(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3OneEntity.setSupplierSpecificEF(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setTotalGoodsServicesCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3OneEntity.setPurchaseReason(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setMaterialName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setMaterialType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setMaterialUseMethod(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setScope1And2EmissionBySupplier(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setMaterialInputsEmissionByTier1Supplier(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setQuantityOfMaterialInputsUsedByTier1Supplier(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3OneEntity.setEfMaterialInput(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setEissionsTransportOfMaterialInputsToTier1Supplier(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setDistanceTransportOfMaterialInputsToTier1Supplier(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3OneEntity.setEf_VehicleType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setWasteEmissionFromTier1Supplier(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setMassOfWasteFromTier1Supplier(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setEfWasteActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setOtherEmissionsInProvisionOfGoodOrService(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3OneEntity.setDataDate(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Date.class));
                scope3OneEntity.setTotalEmission(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3OneEntity.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityOne(scope3OneEntity);
                scope3OneEntity.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityOneRepository.save(scope3OneEntity);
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
    public void scope3EntityOneResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                        Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityOne> scope3EntityOne = checkcomputationformulas.getPriorityMethodsScope3EntityOne(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntityOneRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityOne> scope3EntityOneContent = scope3EntityOne.getContent();
        data.setData(scope3EntityOneContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityOne.getNumber());
        apiResponse.setPageSize(scope3EntityOne.getSize());
        apiResponse.setTotalElement(scope3EntityOne.getTotalElements());
        apiResponse.setTotalPages(scope3EntityOne.getTotalPages());
        apiResponse.setLastPage(scope3EntityOne.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Two Entity Service method

    @Override
    public List<Row> scope3EntityTwoSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityTwo scope3TwoEntity = new Scope3EntityTwo();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;
                scope3TwoEntity
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3TwoEntity
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3TwoEntity.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setPurchaseID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setDateOfPurchase(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3TwoEntity.setPeriodOfTransaction(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setServicetype(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setServiceID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setSupplierID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setSupplierName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setAmountofCapitalGoods(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setQtyofCapitalGoods(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setUnitAmountOfGoods(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setSupplierSpecificEF(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setPurchaseReason(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setFuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setAmountOfEnergyUsed(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setScope12SpecificEmissionfactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setE1Scope1andScope2EmissionsBySupplier(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setRawMaterialType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setAmountOfRawMaterialCapital(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setEmissionFactorForRawMaterial(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setE2MaterialInputEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setOriginPointOfRawMaterial(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setOriginLatLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setDestinationPointOfRawMaterial(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setDestinationLatLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                int VehicleID = (int) currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .getNumericCellValue();
                scope3TwoEntity.setVehicleID(VehicleID);
                scope3TwoEntity.setDistanceCoveredFromRawMaterialOriginToSupplier(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setE3TransportEmissions(String
                        .valueOf(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK))));
                scope3TwoEntity.setWasteMaterial(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setWasteType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setAmountOfWasteGenerated(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setEmissionFactorSpecificToWaste(String
                        .valueOf(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK))));
                scope3TwoEntity.setE4WasteOutputEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setOrgFunctional(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setUpstreamCapitalGoodsEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3TwoEntity.setTotalCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setTotalWeight(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3TwoEntity.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3TwoEntity.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityTwo(scope3TwoEntity);
                scope3TwoEntity.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityTwoRepository.save(scope3TwoEntity);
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
    public void scope3EntityTwoResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                        Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityTwo> scope3EntityTwo = checkcomputationformulas.getPriorityMethodsScope3EntityTwo(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntityTwoRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityTwo> scope3EntityTwoContent = scope3EntityTwo.getContent();

        data.setData(scope3EntityTwoContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityTwo.getNumber());
        apiResponse.setPageSize(scope3EntityTwo.getSize());
        apiResponse.setTotalElement(scope3EntityTwo.getTotalElements());
        apiResponse.setTotalPages(scope3EntityTwo.getTotalPages());
        apiResponse.setLastPage(scope3EntityTwo.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Three Entity Service method

    @Override
    public List<Row> scope3EntityThreeSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
                                             String tenantId) {

//		int rowNumber = 0;
        rowList = new ArrayList<Row>();
        while (rows.hasNext()) {
            Row currentRow = rows.next();
            boolean isBlank = true;
            for (Cell cell : currentRow)
                if (cell.getCellType() != CellType.BLANK) {
                    isBlank = false;
                    break;
                }
            Scope3EntityThree scope3EntityThree = new Scope3EntityThree();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;
                scope3EntityThree
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityThree
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityThree.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree
                        .setName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setDescription(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setEmissionActivityType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setPurchaseID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setDateOfPurchase(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityThree.setLocationID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setEmissionScope(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setScopeCategory(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setOrgFunctional(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setEnergyType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setPurchaseReason(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setGoodsID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setTotalQtyOfFuel(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntityThree.setUnitAmountOfFuel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setSupplierID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setSupplierName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setSupplierSpecificEF(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setMonthOfTransaction(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setTAndDLossPercent(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThree.setAmount(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntityThree.setEmissionsFromFuelAndEnergyRelatedActivities(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));

                scope3EntityThree.setUpstreamEmissionsOfPurchasedFuels(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setUpstreamEmissionsOfPurchasedElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setEmissionsFromTransmissionAndDistributionLosses(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setEmissionsRelatedToTheGenerationOfPurchasedElectricityThatIsSoldToEndUsers(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThree.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityThree.setTotalEmission(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThree.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityThree(scope3EntityThree);
                scope3EntityThree.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityThreeRepository.save(scope3EntityThree);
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
    public void scope3EntityThreeResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                          Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityThree> scope3EntityThree = checkcomputationformulas.getPriorityMethodsScope3EntityThree(p,
                data, createdDate, clientId, scopeId, entityId, scope3EntityThreeRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityThree> scope3EntityThreeContent = scope3EntityThree.getContent();
        data.setData(scope3EntityThreeContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityThree.getNumber());
        apiResponse.setPageSize(scope3EntityThree.getSize());
        apiResponse.setTotalElement(scope3EntityThree.getTotalElements());
        apiResponse.setTotalPages(scope3EntityThree.getTotalPages());
        apiResponse.setLastPage(scope3EntityThree.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Four Entity Service method

    @Override
    public List<Row> scope3EntityFourSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityFour scope3EntityFour = new Scope3EntityFour();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;
                scope3EntityFour
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFour
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFour.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour
                        .setName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setDescription(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setSourceLocationName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setSourceLatLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setDestLocationName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setDestLatLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setFuelName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setFuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                int VehicleID = (int) currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .getNumericCellValue();
                scope3EntityFour.setVehicleID(VehicleID);
                scope3EntityFour.setTransportationCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFour.setTransportationCostUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setFuelQuantity(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFour.setFuelQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setTotalWeight(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFour.setWeightUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setLoadType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setDistance(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFour.setDistanceUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setDataQualityType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setFuelConsumption(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setFuelEconomy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setTransportationAndDistributionType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setConsignmentStartDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFour.setConsignmentReachDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFour.setTransactionDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFour.setLaneName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setNetworkID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setEnergyType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setEnergyProviderName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setEnergyProviderLocation(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setEnergyConsumedQuantity(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntityFour.setEnergyEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setQuantityOfRefrigerantLeakage(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntityFour.setRefrigerantGasLeakageName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setRefrigerantGasLeakageType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setRefrigerantLeakageEmissionIncludes(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFour.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFour.setTotalEmission(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntityFour.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityFour(scope3EntityFour);
                scope3EntityFour.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityFourRepository.save(scope3EntityFour);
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
    public void scope3EntityFourResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                         Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityFour> scope3EntityFour = checkcomputationformulas.getPriorityMethodsScope3EntityFour(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntityFourRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityFour> scope3EntityFourContent = scope3EntityFour.getContent();
        data.setData(scope3EntityFourContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityFour.getNumber());
        apiResponse.setPageSize(scope3EntityFour.getSize());
        apiResponse.setTotalElement(scope3EntityFour.getTotalElements());
        apiResponse.setTotalPages(scope3EntityFour.getTotalPages());
        apiResponse.setLastPage(scope3EntityFour.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Five Entity Service method

    @Override
    public List<Row> scope3EntityFiveSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityFive scope3EntityFive = new Scope3EntityFive();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityFive.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityFive.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFive
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFive.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setWasteType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setWasteName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setWasteTreatmentCompany(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setTreatmentMethod(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setMassOfWaste(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setMassOfWasteUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setPercentOfMassTreatment(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFive.setScope1and2EmissionByWasteTreatmentCompany(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFive.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFive.setTotalEmissions(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFive.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityFive(scope3EntityFive);
                scope3EntityFive.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityFiveRepository.save(scope3EntityFive);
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
    public void scope3EntityFiveResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                         Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityFive> scope3EntityFive = checkcomputationformulas.getPriorityMethodsScope3EntityFive(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntityFiveRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityFive> scope3EntityFiveContent = scope3EntityFive.getContent();

        data.setData(scope3EntityFiveContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityFive.getNumber());
        apiResponse.setPageSize(scope3EntityFive.getSize());
        apiResponse.setTotalElement(scope3EntityFive.getTotalElements());
        apiResponse.setTotalPages(scope3EntityFive.getTotalPages());
        apiResponse.setLastPage(scope3EntityFive.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Six Entity Service method

    @Override
    public List<Row> scope3EntitySixSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntitySix scope3EntitySix = new Scope3EntitySix();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntitySix.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntitySix.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntitySix
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntitySix.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setBusinessTravelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setBusinessTravelClass(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                int VehicleID = (int) currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .getNumericCellValue();
                scope3EntitySix.setVehicleID(VehicleID);
                scope3EntitySix.setVehicleType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setVehicleSegment(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setOriginCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setOriginLatLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setDestinationCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setDestLatLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setDistance(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntitySix.setDistanceUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setFuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setFuelName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setFuelQuantity(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntitySix.setFuelQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setFuelEfficiency(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setTravelCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntitySix.setTravelCostUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString()));
                scope3EntitySix.setAccommodationType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setNightStay(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setNightStayUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setPeopleTravelled(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setStayOrRoom(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setIndustrialProcessType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setCheckIn(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setCheckOut(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setInvoiceDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntitySix.setEnergyType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setEnergyProviderName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setEnergyProviderLocation(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setEnergyConsumedQuantity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setEnergyEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setQuantityOfRefrigerantLeakage(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setRefrigerantGasLeakageName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setRefrigerantGasLeakageType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setRefrigerantLeakageEmissionIncludes(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySix.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntitySix.setTotalEmissions(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntitySix.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntitySix(scope3EntitySix);
                scope3EntitySix.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntitySixRepository.save(scope3EntitySix);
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
    public void scope3EntitySixResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                        Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntitySix> scope3EntitySix = checkcomputationformulas.getPriorityMethodsScope3EntitySix(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntitySixRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntitySix> scope3EntitySixContent = scope3EntitySix.getContent();

        data.setData(scope3EntitySixContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntitySix.getNumber());
        apiResponse.setPageSize(scope3EntitySix.getSize());
        apiResponse.setTotalElement(scope3EntitySix.getTotalElements());
        apiResponse.setTotalPages(scope3EntitySix.getTotalPages());
        apiResponse.setLastPage(scope3EntitySix.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Seven Entity Service method

    @Override
    public List<Row> scope3EntitySevenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntitySeven scope3EntitySeven = new Scope3EntitySeven();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntitySeven.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntitySeven.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntitySeven
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntitySeven.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setDistance(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntitySeven.setDistanceUint(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setFuelName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setFuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setFuelQuantity(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntitySeven.setFuelQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setEmpName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven
                        .setEmpID(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setCommutingDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntitySeven.setCommutingReason(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                int VehicleID = (int) currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)
                        .getNumericCellValue();
                scope3EntitySeven.setVehicleID(VehicleID);
                scope3EntitySeven.setWfhEnergyName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setWfhEnergyType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setWfhEnergyAmount(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntitySeven.setCountOfEmployees(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntitySeven.setWorkingDaysPerYear(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntitySeven.setEnergyType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setEnergyProviderName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setEnergyProviderLocation(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setEnergyConsumedQuantity(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntitySeven.setEnergyEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setQuantityOfRefrigerantLeakage(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setRefrigerantGasLeakageName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setRefrigerantGasLeakageType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setRefrigerantLeakageEmissionIncludes(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setWfhEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntitySeven.setTotalEmissions(CarbonXUtils.convert(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)),
                        Double.class));
                scope3EntitySeven.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntitySeven(scope3EntitySeven);
                scope3EntitySeven.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntitySevenRepository.save(scope3EntitySeven);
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
    public void scope3EntitySevenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                          Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntitySeven> scope3EntitySeven = checkcomputationformulas.getPriorityMethodsScope3EntitySeven(p,
                data, createdDate, clientId, scopeId, entityId, scope3EntitySevenRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntitySeven> scope3EntitySevenContent = scope3EntitySeven.getContent();

        data.setData(scope3EntitySevenContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntitySeven.getNumber());
        apiResponse.setPageSize(scope3EntitySeven.getSize());
        apiResponse.setTotalElement(scope3EntitySeven.getTotalElements());
        apiResponse.setTotalPages(scope3EntitySeven.getTotalPages());
        apiResponse.setLastPage(scope3EntitySeven.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Eight Entity Service method

    @Override
    public List<Row> scope3EntityEightSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityEight scope3EntityEight = new Scope3EntityEight();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityEight.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityEight.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityEight.setBuName(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim());
                scope3EntityEight.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityEight.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight
                        .setLessor(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight
                        .setLessee(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setTotalAreaOfLessor(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setAreaOfLessorUsedByLessi(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight
                        .setAsset(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setAssetType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setQty(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setFuelSpend(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setAvgFuel(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setQtyOfFuel(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setEFOfFuel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionsAtFuelLevel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setPowerSpendings(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setAvgPower(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setTotalPower(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setEFOfElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionsAtElectricityLevel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setRefrigerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setQtyOfRefrigerant(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setEFOfRefrigerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setFugitive(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEFForFugitive(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionsAtFugitiveEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setReportingCompanys(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setTotalBuilding(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setOccupancy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setBuildingsTotal(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setEFOfEnergy(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEight.setEmissionsDueToLeasedSpace(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionsAssetSpecificLevel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setAverageEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionsAssetTypeBased(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setFloorSpaceOfBuildingType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setEmissionsAssetTypeBuildingSpaceBased(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setLocationID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setUpstreamLeasedAssetsEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEight.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityEight.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityEight(scope3EntityEight);
                scope3EntityEight.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityEightRepository.save(scope3EntityEight);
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
    public void scope3EntityEightResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                          Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityEight> scope3EntityEight = checkcomputationformulas.getPriorityMethodsScope3EntityEight(p,
                data, createdDate, clientId, scopeId, entityId, scope3EntityEightRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);

        List<Scope3EntityEight> scope3EntityEightContent = scope3EntityEight.getContent();

        data.setData(scope3EntityEightContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityEight.getNumber());
        apiResponse.setPageSize(scope3EntityEight.getSize());
        apiResponse.setTotalElement(scope3EntityEight.getTotalElements());
        apiResponse.setTotalPages(scope3EntityEight.getTotalPages());
        apiResponse.setLastPage(scope3EntityEight.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    public void getParamsFromSheet(XSSFSheet sheet, Map<String,Integer> yearMonth, List<String> modes){

        if(sheet.getLastRowNum() == 0)
            return;

        var rowsIterator = sheet.iterator();
        Set<String> unique_modes = new HashSet<>();

        Map<String,Integer> sheetColumns = new HashMap<String, Integer>();
        var row = sheet.getRow(0);
        for(var colIndx = row.getFirstCellNum(); colIndx <row.getLastCellNum(); colIndx++){
            var cell = row.getCell(colIndx);
            sheetColumns.put(cell.getStringCellValue(), cell.getColumnIndex());
        }

        int monthIndex = sheetColumns.get("Month Selected");
        int yearIndex = sheetColumns.get("Year Selected");
        int modeIndex = sheetColumns.get("Sub-Activity");

        row = sheet.getRow(1);

        yearMonth.put("month_selected", CarbonXUtils.convert(
                String.valueOf(row.getCell(monthIndex)),
                Integer.class));

        yearMonth.put("year_selected", CarbonXUtils.convert(
                String.valueOf(row.getCell(yearIndex)),
                Integer.class));

        Row currentRow = rowsIterator.next();
        while(rowsIterator.hasNext()){
            currentRow = rowsIterator.next();
            unique_modes.add(String.valueOf(currentRow.getCell(modeIndex,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
        }

        modes.addAll(unique_modes);

    }

    // scope3 Entity Nine Entity Service method

    @Override
    public List<Row> scope3EntityNineSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
                                            String tenantId, Map<String ,Integer> totalRows) {
        rowList = new ArrayList<Row>();
        int rowCount = 1;
        while (rows.hasNext()) {
            Row currentRow = rows.next();
            totalRows.put("totalCount",rowCount++);
            boolean isBlank = true;
            for (Cell cell : currentRow)
                if (cell.getCellType() != CellType.BLANK) {
                    isBlank = false;
                    break;
                }
            Scope3EntityNine_Temp scope3EntityNine = new Scope3EntityNine_Temp();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityNine.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityNine.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine
                        .setRegionName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                Cell buIdcell = currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK);
                String buIdcellValue = buIdcell.toString().trim();
                if (buIdcellValue != null && !buIdcellValue.isEmpty() && !buIdcellValue.isBlank()) {
                    scope3EntityNine.setBuID(UUID.fromString(buIdcell.toString().trim()));
                }
                scope3EntityNine
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                Cell teamIdcell = currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK);
                String teamIdValue = teamIdcell.toString().trim();
                if (teamIdValue != null && !teamIdValue.isEmpty() && !teamIdValue.isBlank()) {
                    scope3EntityNine.setTeamID(UUID.fromString(teamIdValue));
                }
                scope3EntityNine.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setReferenceId(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setTransportationAndDistributionType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setConsignmentStartDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityNine.setConsignmentReachDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityNine.setTransactionDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityNine.setNetworkId(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine
                        .setLaneId(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setGoodsQuantity(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setGoodsQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setGoodsVolume(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setGoodsVolumeUnit(String.valueOf(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityNine.setSourceLocationId(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceAddress(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceCity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceRegion(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceZipcode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceLatitude(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceLongitude(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2Mode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2VehicleCategory(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2VehicleLoad(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2VehicleDistanceType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                Cell sourceNode2VehicleIdcell = currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK);
                String sourceNode2VehicleIdValue = sourceNode2VehicleIdcell.toString().trim();
                if (sourceNode2VehicleIdValue != null && !sourceNode2VehicleIdValue.isEmpty()
                        && !sourceNode2VehicleIdValue.isBlank()) {
                    long sourceNode2VehicleId = Long.parseLong(sourceNode2VehicleIdValue);
                    scope3EntityNine.setSourceNode2VehicleId(sourceNode2VehicleId);
                }
                scope3EntityNine.setSourceNode2FuelName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2FuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                String fQ = String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK));

                scope3EntityNine.setSourceNode2FuelQuantity(Double.parseDouble(StringUtils.defaultIfBlank(fQ, "0")));
                scope3EntityNine.setSourceNode2FuelQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2FuelConsumption(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2FuelEconomy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2Distance(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setSourceNode2DistanceUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceNode2Cost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setSourceNode2CostUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2LocationId(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Name(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Address(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2City(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Country(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Region(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Zipcode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Latitude(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Longitude(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3Mode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3VehicleCategory(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3VehicleLoad(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3VehicleDistanceType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                Cell node2Node3VehicleIdcell = currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK);
                String node2Node3VehicleIdValue = node2Node3VehicleIdcell.toString().trim();
                if (node2Node3VehicleIdValue != null && !node2Node3VehicleIdValue.isEmpty()
                        && !node2Node3VehicleIdValue.isBlank()) {
                    long node2Node3VehicleId = Long.parseLong(node2Node3VehicleIdValue);
                    scope3EntityNine.setNode2Node3VehicleId(node2Node3VehicleId);
                }
                scope3EntityNine.setNode2Node3FuelName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3FuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3FuelQuantity(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setNode2Node3FuelQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3FuelConsumption(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3FuelEconomy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3Distance(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setNode2Node3DistanceUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode2Node3Cost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setNode2Node3CostUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3LocationId(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Name(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Address(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3City(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Country(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Region(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Zipcode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Latitude(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3Longitude(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationMode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationVehicleCategory(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationVehicleLoad(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationVehicleDistanceType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                Cell node2DestinationVehicleIdcell = currentRow.getCell(count++,
                        MissingCellPolicy.CREATE_NULL_AS_BLANK);
                String node2DestinationVehicleIdValue = node2DestinationVehicleIdcell.toString().trim();
                if (node2DestinationVehicleIdValue != null && !node2DestinationVehicleIdValue.isEmpty()
                        && !node2DestinationVehicleIdValue.isBlank()) {
                    long node2DestinationVehicleId = Long.parseLong(node2DestinationVehicleIdValue);
                    scope3EntityNine.setNode3DestinationVehicleId(node2DestinationVehicleId);
                }
                scope3EntityNine.setNode3DestinationFuelName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationFuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationFuelQuantity(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setNode3DestinationFuelQuantityUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationFuelConsumption(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationFuelEconomy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationDistance(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setNode3DestinationDistanceUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setNode3DestinationCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setNode3DestinationCostUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationLocationId(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationAddress(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationCity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationRegion(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationZipcode(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationLat(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationLong(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setSourceActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setDestinationActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setMovementType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setTotalCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setTotalCostUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setEmissionsSourceNode2(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setEmissionsNode2Node3(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setEmissionsNode4Destination(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityNine.setTotalEmission(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityNine.setDataDate(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Date.class));
                scope3EntityNine.setAccuracy(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));

                scope3EntityNine.setCarrier(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));

                scope3EntityNine.setSourceContinent(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));

                scope3EntityNine.setDestinationContinent(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));

                scope3EntityNine.setDestinationCountryName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));

                scope3EntityNine.setMonthSelected(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Integer.class));

                scope3EntityNine.setYearSelected(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Integer.class));

                scope3EntityNine.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityNine(scope3EntityNine);
                scope3EntityNine.setMethodName(getFormulas);
                if ((!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas))
                        && (!StringUtils.isEmpty(scope3EntityNine.getTransportationAndDistributionType()))) {
                    try {
                        saveScope3Entity9_temp_Data(scope3EntityNine);
                    } catch (Exception e) {

                        String className = e.getClass().getName().toString();
                        if (!duplicateConstrainsErrorClass.equals(className)) {
                            rowList.add(currentRow);
                        }
                        else
                            totalRows.put("duplicateCount", totalRows.get("duplicateCount") + 1);
                    }
                }
            }
        }
        return rowList;
    }

    @Override
    public void scope3EntityNineResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                         Integer scopeId, Integer entityId, String[] entityIdArr, Integer idsAfter, Map<String, String> searchParam) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();

        Page<Scope3EntityNine> scope3EntityNine = checkcomputationformulas.getPriorityMethodsScope3EntityNine(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntityNineRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr, idsAfter, searchParam, entityManager);

        List<Scope3EntityNine> scope3EntityNineContent = scope3EntityNine.getContent();

        data.setData(scope3EntityNineContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityNine.getNumber());
        apiResponse.setPageSize(scope3EntityNine.getSize());
        apiResponse.setTotalElement(scope3EntityNine.getTotalElements());
        apiResponse.setTotalPages(scope3EntityNine.getTotalPages());
        apiResponse.setLastPage(scope3EntityNine.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }
    // scope3 Entity Ten Entity Service method

    @Override
    public List<Row> scope3EntityTenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityTen scope3EntityTen = new Scope3EntityTen();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityTen.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityTen.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityTen
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityTen.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setPurchaseID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setDateOfPurchase(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityTen.setOrgFunction(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setPurchasedGoods(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setPurchaseReason(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setSupplierID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setSupplierName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setServiceType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setServiceID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setAmountOfCapitalGoods(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityTen.setQtyOfCapitalGoods(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityTen.setUnitAmountOfGoods(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString()));
                scope3EntityTen.setFuelType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setAmountOfFuelUsed(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityTen.setEmissionFactorForFuelSource(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setE1EmissionsDueToFuelConsumed(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setElectricitySource(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setQuantityOfElectricityConsumed(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setEmissionFactorForElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setE2ElectricityEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setRefrigerantType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setAmountOfLeakage(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityTen.setEmissionFactorOfRefrigerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setE3RefrigerantEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setWasteType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setAmountOfWasteGenerated(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setEmissionFactorSpecificToWaste(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setE4WasteOutputEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setDownstreamProcessingOfSoldProductsEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTen.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityTen.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityTen(scope3EntityTen);
                scope3EntityTen.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityTenRepository.save(scope3EntityTen);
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
    public void scope3EntityTenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                        Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityTen> scope3EntityTen = checkcomputationformulas.getPriorityMethodsScope3EntityTen(p, data,
                createdDate, clientId, scopeId, entityId, scope3EntityTenRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityTen> scope3EntityTenContent = scope3EntityTen.getContent();

        data.setData(scope3EntityTenContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityTen.getNumber());
        apiResponse.setPageSize(scope3EntityTen.getSize());
        apiResponse.setTotalElement(scope3EntityTen.getTotalElements());
        apiResponse.setTotalPages(scope3EntityTen.getTotalPages());
        apiResponse.setLastPage(scope3EntityTen.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Eleven Entity Service method

    @Override
    public List<Row> scope3EntityElevenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityEleven scope3EntityEleven = new Scope3EntityEleven();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityEleven.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityEleven.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityEleven
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityEleven.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setTypeOfGoods(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setTypeOfEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setProductID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setProductName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setQtySold(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEleven.setTotalNoOfUses(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEleven.setEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEmissionsPerUsageOfIntermediateProduct(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setFuelUsed(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEleven.setEfOfFuel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setElectricityUsed(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEleven.setEfOfElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setRefrigerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setLeakage(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEfForLeakAge(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setFeedstockType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setQtyOfFuel(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEleven.setEmissionsDueToFuel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEmissionsDueToElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setRefrigerantType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setLeakagePer(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven
                        .setGwp(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEmissionsDueToLeakgae(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEmissionsBasedOnProductType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setGhgPerProduct(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setTotalPercentGHGRelease(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityEleven.setGwpOfTheGHG(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setEmissionGHGBased(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setDownstreamUseOfSoldProductsEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityEleven.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityEleven.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfscope3EntityEleven(scope3EntityEleven);
                scope3EntityEleven.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityElevenRepository.save(scope3EntityEleven);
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
    public void scope3EntityElevenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                           Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityEleven> scope3EntityEleven = checkcomputationformulas.getPriorityMethodsScope3EntityEleven(p,
                data, createdDate, clientId, scopeId, entityId, scope3EntityElevenRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityEleven> scope3EntityElevenContent = scope3EntityEleven.getContent();

        data.setData(scope3EntityElevenContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityEleven.getNumber());
        apiResponse.setPageSize(scope3EntityEleven.getSize());
        apiResponse.setTotalElement(scope3EntityEleven.getTotalElements());
        apiResponse.setTotalPages(scope3EntityEleven.getTotalPages());
        apiResponse.setLastPage(scope3EntityEleven.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Twelve Entity Service method

    @Override
    public List<Row> scope3EntityTwelveSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityTwelve scope3EntityTwelve = new Scope3EntityTwelve();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityTwelve.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityTwelve.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityTwelve
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityTwelve.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setWasteType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setWasteName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setWasteTreatmentCompany(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setTreatmentMethod(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setMassOfWaste(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setMassOfWasteUnit(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setPercentOfMassTreatment(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityTwelve.setScope1and2EmissionByWasteTreatmentCompany(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityTwelve.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityTwelve.setTotalEmissions(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityTwelve.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityTwelve(scope3EntityTwelve);

                scope3EntityTwelve.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityTwelveRepository.save(scope3EntityTwelve);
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
    public void scope3EntityTwelveResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                           Integer scopeId, Integer entityId, String[] entityIdArr) {
        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityTwelve> scope3EntityTwelve = checkcomputationformulas.getPriorityMethodsScope3EntityTwelve(p,
                data, createdDate, clientId, scopeId, entityId, scope3EntityTwelveRepository, vehicleMasterRepository,
                clientPriorityCofigReposotory, entityIdArr);

        List<Scope3EntityTwelve> scope3EntityTwelveContent = scope3EntityTwelve.getContent();

        data.setData(scope3EntityTwelveContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityTwelve.getNumber());
        apiResponse.setPageSize(scope3EntityTwelve.getSize());
        apiResponse.setTotalElement(scope3EntityTwelve.getTotalElements());
        apiResponse.setTotalPages(scope3EntityTwelve.getTotalPages());
        apiResponse.setLastPage(scope3EntityTwelve.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Thirteen Entity Service method

    @Override
    public List<Row> scope3EntityThirteenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityThirteen scope3EntityThirteen = new Scope3EntityThirteen();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityThirteen.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityThirteen.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityThirteen
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityThirteen.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen
                        .setLessor(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen
                        .setLessee(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setTotalAreaOfLessor(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setAreaOfLessorUsedByLessi(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen
                        .setAsset(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setAssetType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setQty(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setFuelSpend(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setAvgFuel(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setQtyOfFuel(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setEFOfFuel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsAtFuelLevel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setPowerSpendings(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setAvgPower(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setTotalPower(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setEFOfElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsAtElectricityLevel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setRefrigerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setQtyOfRefrigerant(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setEFOfRefrigerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setFugitive(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEFForFugitive(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsAtFugitiveEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setReportingCompanys(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setTotalBuilding(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setOccupancy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setBuildingsTotal(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityThirteen.setEFOfEnergy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsDueToLeasedSpace(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsAssetSpecificLevel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setAverageEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsAssetTypeBased(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setFloorSpaceOfBuildingType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionFactor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setEmissionsAssetTypeBuildingSpaceBased(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setDownstreamLeasedAssetsEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setLocationID(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityThirteen.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityThirteen.setClientId(tenantId);

                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityThirteen(scope3EntityThirteen);

                scope3EntityThirteen.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityThirteenRepository.save(scope3EntityThirteen);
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
    public void scope3EntityThirteenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                             Integer scopeId, Integer entityId, String[] entityIdArr) {

        ApiResponse.EDMData data = new ApiResponse.EDMData();

        Page<Scope3EntityThirteen> scope3EntityThirteen = checkcomputationformulas
                .getPriorityMethodsScope3EntityThirteen(p, data, createdDate, clientId, scopeId, entityId,
                        scope3EntityThirteenRepository, vehicleMasterRepository, clientPriorityCofigReposotory,
                        entityIdArr);
        List<Scope3EntityThirteen> scope3EntityThirteenContent = scope3EntityThirteen.getContent();

        data.setData(scope3EntityThirteenContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityThirteen.getNumber());
        apiResponse.setPageSize(scope3EntityThirteen.getSize());
        apiResponse.setTotalElement(scope3EntityThirteen.getTotalElements());
        apiResponse.setTotalPages(scope3EntityThirteen.getTotalPages());
        apiResponse.setLastPage(scope3EntityThirteen.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    // scope3 Entity Fourteen Entity Service method
    @Override
    public List<Row> scope3EntityFourteenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityFourteen scope3EntityFourteen = new Scope3EntityFourteen();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityFourteen.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityFourteen.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFourteen
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFourteen.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFranchisor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFranchisee(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFranchiseAsset(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setQtyOfAsset(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setAvgEfOfAsset(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setEmissionsDueToAsset(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFloorSpace(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setAvgEf(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setEmissionsDueToFloorSpace(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEmissionsDueToAvgDataMethod(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFuelSpend(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setAvgFuelPrice(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setEfOfFuel(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setTotalEmissionsDueToFuel(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setEnergyUse(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEfOfEnergy(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEmissionsDueToElectricity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setRefrigerantType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setQtyOfRefriGerant(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setEfOfRefriGerant(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEmissionsDueToLeakage(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFugitiveConsumption(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEfOfFugitive(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEmissionsDueToFugitiveEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setFranchisesArea(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setBuildingsTotalArea(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setBuildingsTotalEnergyUse(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setOccupancyRate(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFourteen.setEmissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setEmissionsDueToFranchiseSpecifcMethod(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setDownstreamFranchisesEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFourteen.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFourteen.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityFourteen(scope3EntityFourteen);

                scope3EntityFourteen.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityFourteenRepository.save(scope3EntityFourteen);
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
    public void scope3EntityFourteenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                             Integer scopeId, Integer entityId, String[] entityIdArr) {

        ApiResponse.EDMData data = new ApiResponse.EDMData();
        Page<Scope3EntityFourteen> scope3EntityFourteen = checkcomputationformulas
                .getPriorityMethodsScope3EntityFourteen(p, data, createdDate, clientId, scopeId, entityId,
                        scope3EntityFourteenRepository, vehicleMasterRepository, clientPriorityCofigReposotory,
                        entityIdArr);
        List<Scope3EntityFourteen> scope3EntityFourteenContent = scope3EntityFourteen.getContent();

        data.setData(scope3EntityFourteenContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityFourteen.getNumber());
        apiResponse.setPageSize(scope3EntityFourteen.getSize());
        apiResponse.setTotalElement(scope3EntityFourteen.getTotalElements());
        apiResponse.setTotalPages(scope3EntityFourteen.getTotalPages());
        apiResponse.setLastPage(scope3EntityFourteen.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }
    // scope3 Entity Fifteen Entity Service method

    @Override
    public List<Row> scope3EntityFifteenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows,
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
            Scope3EntityFifteen scope3EntityFifteen = new Scope3EntityFifteen();
            if (!isBlank) {
                int count = 0;
                // skip 0 and 1 Cell
                count++;
                count++;

//			scope3EntityFifteen.setScope(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
//			scope3EntityFifteen.setEntity(String.valueOf(currentRow.getCell(count++,MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen
                        .setRegion(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setCountry(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setBuID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFifteen
                        .setBuName(String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setTeamID(UUID.fromString(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()));
                scope3EntityFifteen.setTeamName(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setSubActivity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setInvestor(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setInvestee(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setInvestmentType(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setInvesteeCompanysSectorOfOperation(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setTotalRevenueOfInvestee(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFifteen.setShareOfEquity(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setTypeOfProject(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setProjectPhase(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setTotalProjectCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFifteen.setProjectConstructionCostOrProjectRevenue(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFifteen.setRelevantEEIOSector(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setShareOfTotalProjectCost(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFifteen.setScope1Emissions(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setScope2EmissionsOf(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setTotalEmissions(CarbonXUtils.convert(
                        String.valueOf(
                                currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim()),
                        Double.class));
                scope3EntityFifteen.setDownstreamInvestmentsEmission(
                        String.valueOf(currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK)));
                scope3EntityFifteen.setDataDate(CarbonXUtils.convert(
                        currentRow.getCell(count++, MissingCellPolicy.CREATE_NULL_AS_BLANK).toString().trim(),
                        Date.class));
                scope3EntityFifteen.setClientId(tenantId);
                String getFormulas = checkcomputationformulas.checkFormulasOfScope3EntityFifteen(scope3EntityFifteen);

                scope3EntityFifteen.setMethodName(getFormulas);
                if (!(Constants.IfNotMatchAny).equalsIgnoreCase(getFormulas)) {
                    try {
                        scope3EntityFifteenRepository.save(scope3EntityFifteen);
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
    public void scope3EntityFifteenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                                            Integer scopeId, Integer entityId, String[] entityIdArr) {

        ApiResponse.EDMData data = new ApiResponse.EDMData();

        Page<Scope3EntityFifteen> scope3EntityFifteen = checkcomputationformulas.getPriorityMethodsScope3EntityFifteen(
                p, data, createdDate, clientId, scopeId, entityId, scope3EntityFifteenRepository,
                vehicleMasterRepository, clientPriorityCofigReposotory, entityIdArr);
        List<Scope3EntityFifteen> scope3EntityFifteenContent = scope3EntityFifteen.getContent();

        data.setData(scope3EntityFifteenContent);
        apiResponse.setResult(data);
        apiResponse.setTime(System.currentTimeMillis() / 1000);
        apiResponse.setPageNumber(scope3EntityFifteen.getNumber());
        apiResponse.setPageSize(scope3EntityFifteen.getSize());
        apiResponse.setTotalElement(scope3EntityFifteen.getTotalElements());
        apiResponse.setTotalPages(scope3EntityFifteen.getTotalPages());
        apiResponse.setLastPage(scope3EntityFifteen.isLast());
        apiResponse.setStatusCode(AppConstants.SUCCESS);
        apiResponse.setSuccess(true);
        apiResponse.setMessage("Data fetched successfully");
    }

    @Override
    public Scope3EntityNine editScope3EntityNine(Scope3EntityNine entityNine) {
        Optional<Scope3EntityNine> existing = scope3EntityNineRepository.findById(entityNine.getId());
        if (existing.isPresent()) {
            entityNine = scope3EntityNineRepository.saveAndFlush(entityNine);
        } else {
            throw new CarbonXException("No data found for given Id");
        }
        return entityNine;
    }

    public Page<Scope3EntityNine> findScope3EntityNineUsingFilters(String column1, String column2, String column3, String column4, String column5,
                                                                   String value1, String value2, String value3, String value4, String value5, Integer idsAfter, long createdDate, Pageable pageable){
        String jpql = "SELECT s3e9 FROM scope3_entity9 s3e9 WHERE 1=1";
        TypedQuery<Scope3EntityNine> query;

        // Add conditions for each provided column and value pair
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            jpql += " AND (:value1 is null or :value1 = '' OR lower(s3e9." + column1 + ") = lower(:value1))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            jpql += " AND (:value2 is null or :value2 = '' OR lower(s3e9." + column2 + ") = lower(:value2))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            jpql += " AND (:value3 is null or :value3 = '' OR lower(s3e9." + column3 + ") = lower(:value3))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            jpql += " AND (:value4 is null or :value4 = '' OR lower(s3e9." + column4 + ") = lower(:value4))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            jpql += " AND (:value5 is null or :value5 = '' OR lower(s3e9." + column5 + ") = lower(:value5))";
        }

        // Create the query with the constructed JPQL
        query = entityManager.createQuery(jpql, Scope3EntityNine.class);

        // Set parameter values for each column
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            query.setParameter("value1", value1);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            query.setParameter("value2", value2);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            query.setParameter("value3", value3);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            query.setParameter("value4", value4);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            query.setParameter("value5", value5);
        }

        // Paginate the results
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        // Execute the query and return the result
        List<Scope3EntityNine> resultList = query.getResultList();

        long total = (com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value1) && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value2) && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value3)
                && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value4) && com.nimbusds.oauth2.sdk.util.StringUtils.isBlank(value5))
                ? countTotalResults()
                : countTotalResults(column1, column2, column3, column4, column5, value1, value2, value3, value4, value5);

        return new PageImpl<>(resultList, pageable, total);
    }

    private long countTotalResults() {
        String countJpql = "SELECT COUNT(s3e9) FROM scope3_entity9 s3e9";
        return entityManager.createQuery(countJpql, Long.class).getSingleResult();
    }

    private long countTotalResults(String column1, String column2, String column3, String column4, String column5,
                                   String value1, String value2, String value3, String value4, String value5){
        String jpql = "SELECT COUNT(s3e9) FROM scope3_entity9 s3e9 WHERE 1=1"; // Start the query with a dummy condition to ensure correct concatenation

        // Add conditions for each provided column and value pair
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            jpql += " AND (:value1 is null or :value1 = '' OR lower(s3e9." + column1 + ") = lower(:value1))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            jpql += " AND (:value2 is null or :value2 = '' OR lower(s3e9." + column2 + ") = lower(:value2))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            jpql += " AND (:value3 is null or :value3 = '' OR lower(s3e9." + column3 + ") = lower(:value3))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            jpql += " AND (:value4 is null or :value4 = '' OR lower(s3e9." + column4 + ") = lower(:value4))";
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            jpql += " AND (:value5 is null or :value5 = '' OR lower(s3e9." + column5 + ") = lower(:value5))";
        }

        // Create the query with the constructed JPQL
        TypedQuery<Long> query = entityManager.createQuery(jpql, Long.class);

        // Set parameter values for each column
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value1)) {
            query.setParameter("value1", value1);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value2)) {
            query.setParameter("value2", value2);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value3)) {
            query.setParameter("value3", value3);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value4)) {
            query.setParameter("value4", value4);
        }
        if (com.nimbusds.oauth2.sdk.util.StringUtils.isNotBlank(value5)) {
            query.setParameter("value5", value5);
        }

        // Execute the query and return the result
        return query.getSingleResult();
    }

}
