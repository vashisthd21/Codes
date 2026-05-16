package com.carbonx.model;

import com.carbonx.dto.BaseResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
public class ApiResponse extends BaseResponse {


    private EDMData result;

    private int pageNumber;

    private int pageSize;

    private long totalElement;

    private int totalPages;

    private boolean lastPage;


    @Data
    public static class EDMData {

        @JsonInclude(JsonInclude.Include.NON_NULL)
        private String overallMethod;
        private List<?> data;
    }

    public ApiResponse(boolean success, int status_code, String message) {
        super();
        this.success = success;
        this.statusCode = status_code;
        this.message = message;
    }

    public ApiResponse() {

    }

    public ApiResponse(boolean success, int status_code, String message, EDMData result, int pageNumber, int pageSize,
                       long totalElement, int totalPages, boolean lastPage, long time) {
        super();
        this.success = success;
        this.statusCode = status_code;
        this.message = message;
        this.result = result;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElement = totalElement;
        this.totalPages = totalPages;
        this.lastPage = lastPage;
        this.time = time;
    }

}
