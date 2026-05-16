package com.carbonx.model;

import java.util.List;

import lombok.Data;

@Data
public class StructuredSheetStatusApiResponse {

	
	private boolean success;

	private int status_code;

	private String message;

	private EDMData result;

	private int pageNumber;

	private int pageSize;

	private long totalElement;

	private int totalPages;

	private boolean lastPage;

	private long time;

	@Data
	public static class EDMData {
		private List<?> data;
	}

	public StructuredSheetStatusApiResponse(boolean success, int status_code, String message) {
		this.success = success;
		this.status_code = status_code;
		this.message = message;
	}
	public StructuredSheetStatusApiResponse() {
	}

	public StructuredSheetStatusApiResponse(boolean success, int status_code, String message, EDMData result, int pageNumber, int pageSize,
			long totalElement, int totalPages, boolean lastPage, long time) {
		super();
		this.success = success;
		this.status_code = status_code;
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
