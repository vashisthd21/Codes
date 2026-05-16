package com.carbonx.model;

import java.util.List;

import lombok.Data;

@Data
public class StructuredSheetApiResponse {

		private boolean success;

		private int status_code;

		private String message;
		
		private int totalAvailableRow;

		private int successRow;

		private int failedRow;

		
		private long time;

		
		
		public StructuredSheetApiResponse() {
		}

		@Data
		public static class EDMData {
			private List<?> data;
		}

		public StructuredSheetApiResponse(boolean success, int status_code, String message, int totalAvailableRow,
				int successRow, int failedRow, long time) {
			super();
			this.success = success;
			this.status_code = status_code;
			this.message = message;
			this.totalAvailableRow = totalAvailableRow;
			this.successRow = successRow;
			this.failedRow = failedRow;
			this.time = time;
		}

}
