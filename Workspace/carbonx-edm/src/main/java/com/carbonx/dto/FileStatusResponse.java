package com.carbonx.dto;

import lombok.Data;

@Data
public class FileStatusResponse extends BaseResponse {

    private boolean processed;
}
