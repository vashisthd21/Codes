package com.carbonx.service.impl;

import com.carbonx.constants.AppConstants;
import com.carbonx.model.SkippedRowGraphResponse;
import com.carbonx.repository.RawDataRulesStatusRepository;
import com.carbonx.service.RawDataRulesStatusService;
import com.carbonx.utils.CarbonXUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.List;
import java.util.Map;

@Service
public class RawDataRulesStatusServiceImpl implements RawDataRulesStatusService {

    @Autowired
    RawDataRulesStatusRepository rawDataRulesStatusRepository;

    @Override
    public SkippedRowGraphResponse getSkippeRowGraphData(String startDate, String endDate) {
        SkippedRowGraphResponse returnValue = null;
        try {
            long startTime = 0;
            long endTime = 0;
            if (StringUtils.isBlank(startDate) && StringUtils.isBlank(endDate)) {
                Calendar start = Calendar.getInstance();
                start.add(Calendar.MONTH, -1);
                start.set(Calendar.HOUR_OF_DAY, 0);
                start.set(Calendar.MINUTE, 0);
                start.set(Calendar.SECOND, 0);
                start.set(Calendar.DAY_OF_MONTH, 1);
                startTime = start.getTimeInMillis() / 1000;
                start.add(Calendar.MONTH, 1);
                start.add(Calendar.DAY_OF_MONTH, -1);
                start.set(Calendar.HOUR_OF_DAY, 23);
                start.set(Calendar.MINUTE, 59);
                start.set(Calendar.SECOND, 59);
                endTime = start.getTimeInMillis() / 1000;
            } else if (StringUtils.isNotBlank(startDate) && StringUtils.isBlank(endDate)) {
                startTime = CarbonXUtils.convertDateToTimestamp(startDate);
                endTime = System.currentTimeMillis() / 1000;
            } else if (StringUtils.isBlank(startDate) && StringUtils.isNotBlank(endDate)) {
                startTime = 0;
                endTime = CarbonXUtils.convertDateToEndOfDayTimestamp(endDate);
            } else if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
                startTime = CarbonXUtils.convertDateToTimestamp(startDate);
                endTime = CarbonXUtils.convertDateToEndOfDayTimestamp(endDate);
            }
            List<Map<String, Object>> graphData = rawDataRulesStatusRepository.findAllUsingBoth(startTime, endTime);
            returnValue = new SkippedRowGraphResponse();
            returnValue.setResult(graphData);
            returnValue.setStatus_code(AppConstants.SUCCESS);
            returnValue.setSuccess(true);
            returnValue.setMessage("Data fetched successfully");
        } catch (Exception exception) {
            //todo
        }
        return returnValue;
    }
}
