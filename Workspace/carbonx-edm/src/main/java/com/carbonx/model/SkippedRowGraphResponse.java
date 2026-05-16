package com.carbonx.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class SkippedRowGraphResponse {

    private boolean success;

    private int status_code;

    private String message;

    private List<Map<String, Object>> result;

}
