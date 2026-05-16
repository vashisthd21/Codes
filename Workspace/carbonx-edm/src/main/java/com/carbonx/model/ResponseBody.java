package com.carbonx.model;

import com.carbonx.dto.BaseResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
public class ResponseBody extends BaseResponse {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String referenceId = null;

    public ResponseBody(int statusCode, String message, String referenceId) {
        super();
        this.statusCode = statusCode;
        this.message = message;
        this.referenceId = referenceId;
    }

    public ResponseBody(int statusCode, String message, String referenceId, boolean successStatus) {
        super();
        this.success = successStatus;
        this.statusCode = statusCode;
        this.message = message;
        this.referenceId = referenceId;
    }

    public ResponseBody(int statusCode, String message) {
        super();
        this.statusCode = statusCode;
        this.message = message;
    }

    public ResponseBody(int statusCode, String message, boolean successStatus) {
        super();
        this.success = successStatus;
        this.statusCode = statusCode;
        this.message = message;
    }

}
