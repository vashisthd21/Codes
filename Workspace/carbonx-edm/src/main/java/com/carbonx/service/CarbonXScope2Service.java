package com.carbonx.service;

import com.carbonx.model.ApiResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.data.domain.Pageable;

import java.util.Iterator;
import java.util.List;

public interface CarbonXScope2Service {

    List<Row> scope2EntitySetter(String message, List<Row> rowList, XSSFSheet sheet, Iterator<Row> rows, String tenantId);

    void scope2EntityResponse(Pageable p, ApiResponse apiResponse, long createdDate, String clientId,
                              Integer scopeId, Integer entityId, String[] entityIdArr);
}
