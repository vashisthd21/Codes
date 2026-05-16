package com.carbonx.service;

import com.carbonx.model.ApiResponse;
import com.carbonx.model.Scope3EntityNine;
import com.carbonx.model.Scope3EntityNine_Temp;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import javax.transaction.Transactional;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public interface CarbonXScope3Service {

	// scope3 Entity One Entity Service method

	public List<Row> scope3EntityOneSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityOneResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Two Entity Service method

	public List<Row> scope3EntityTwoSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityTwoResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Three Entity Service method

	public List<Row> scope3EntityThreeSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityThreeResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										  Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Four Entity Service method

	public List<Row> scope3EntityFourSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityFourResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										 Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Five Entity Service method

	public List<Row> scope3EntityFiveSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityFiveResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										 Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Six Entity Service method

	public List<Row> scope3EntitySixSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntitySixResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Seven Entity Service method

	public List<Row> scope3EntitySevenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntitySevenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										  Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Eight Entity Service method

	public List<Row> scope3EntityEightSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityEightResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										  Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Nine Entity Service method

	//void callSP_store_scope3entity9_data();

	public void saveScope3Entity9_temp_Data(Scope3EntityNine_Temp scope3EntityNineTemp);

	public void deleteTable_Scope3Entity9_temp(Map<String, Integer> yearMonth, List<String> modes);

	public void getParamsFromSheet(XSSFSheet sheet, Map<String,Integer> yearMonth, List<String> modes);

	public List<Row> scope3EntityNineSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId, Map<String ,Integer> totalRows);

	public void scope3EntityNineResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										 Integer scopeId, Integer entityId, String[] entityIdArr, Integer idsAfter, Map<String, String> searchParam);

	// scope3 Entity Ten Entity Service method

	public List<Row> scope3EntityTenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityTenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Eleven Entity Service method

	public List<Row> scope3EntityElevenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityElevenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										   Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Twelve Entity Service method

	public List<Row> scope3EntityTwelveSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityTwelveResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
										   Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Thirteen Entity Service method

	public List<Row> scope3EntityThirteenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityThirteenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
											 Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Fourteen Entity Service method

	public List<Row> scope3EntityFourteenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityFourteenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
											 Integer scopeId, Integer entityId, String[] entityIdArr);

	// scope3 Entity Fifteen Entity Service method

	public List<Row> scope3EntityFifteenSetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

	public void scope3EntityFifteenResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
											Integer scopeId, Integer entityId, String[] entityIdArr);

	Scope3EntityNine editScope3EntityNine(Scope3EntityNine entityNine);

	public Page<Scope3EntityNine> findScope3EntityNineUsingFilters(String column1, String column2, String column3, String column4, String column5,
																   String value1, String value2, String value3, String value4, String value5,
																   Integer idsAfter, long createdDate, Pageable pageable);

}
