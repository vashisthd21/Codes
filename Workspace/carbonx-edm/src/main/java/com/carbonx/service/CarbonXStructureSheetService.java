package com.carbonx.service;

import com.carbonx.model.ApiResponse;
import com.carbonx.model.ResponseBody;
import com.carbonx.model.StructuredSheetStatusApiResponse;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

public interface CarbonXStructureSheetService {


    ResponseBody structuredSheetDataMappingOld(HttpServletRequest request, Integer scopeId, Integer entityId, String mode, MultipartFile file, String monthSelected, Integer yearSelected);

    ResponseBody structuredSheetDataMappingOld2(HttpServletRequest request, Integer scopeId, Integer entityId, String mode, MultipartFile file, String monthSelected, Integer yearSelected);

    ResponseBody structuredSheetDataMapping(HttpServletRequest request, Integer scopeId, Integer entityId, String mode, MultipartFile file, String monthSelected, Integer yearSelected);

    ApiResponse getStructuredSheetRecords(String startDate, String endDate, Integer pageNumber, Integer pageSize);

    StructuredSheetStatusApiResponse getStructuredSheetStatus(String startDate, String endDate);

    ApiResponse getStructureScopesRules(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
}
