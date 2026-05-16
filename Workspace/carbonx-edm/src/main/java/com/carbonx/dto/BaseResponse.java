package com.carbonx.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BaseResponse {
    protected boolean success;

    @JsonProperty("status_code")
    protected int statusCode;

    protected String message;

    protected long time = System.currentTimeMillis() / 1000;
}
