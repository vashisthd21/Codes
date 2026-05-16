package com.carbonx.service;

import com.carbonx.model.SkippedRowGraphResponse;

public interface RawDataRulesStatusService {

    SkippedRowGraphResponse getSkippeRowGraphData(String startDate, String endDate);
}
