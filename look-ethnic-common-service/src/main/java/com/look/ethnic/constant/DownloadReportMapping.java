package com.look.ethnic.constant;

import java.util.HashMap;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NonNull;

public final class DownloadReportMapping {

	@Getter
	@AllArgsConstructor
	public static enum ReportDownloadFileds {

		TRANSACTION_MIS(TRANSACTION_MIS_HEADER, TRANSACTION_MIS_FIELDS); //

		private String[] headers;
		private String[] fileds;
		public static final Map<String, ReportDownloadFileds> BY_REPORT_TYPE = new HashMap<>();

		static {
			for (ReportDownloadFileds e : values()) {
				BY_REPORT_TYPE.put(e.toString(), e);
			}
		}

		public static ReportDownloadFileds getReportTypeMapping(@NonNull String ss) {
			try {
				return BY_REPORT_TYPE.get(ss);
			} catch (Exception e) {
				return null;
			}
		}

	}

	// Field mapping for excel
	public static final String[] TRANSACTION_MIS_FIELDS = { "order_code", "product_code", "product_name", "address",
			"city", "state", "pin_code", "country", "gross_amount", "discount", "net_amount", "tax", "country_code",
			"currency_code", "quantity", "status" };

	// Headers for Excel files
	public static final String[] TRANSACTION_MIS_HEADER = { "ORDER CODE", "PRODUCT CODE", "PRODUCT NAME", "ADDRESS",
			"CITY", "STATE", "PIN CODE", "COUNTRY", "GROSS AMOUNT", "DISCOUNT", "NET AMOUNT", "TAX", "COUNTRY CODE",
			"CURRENCY CODE", "QUNTITY", "STATUS" };

}
