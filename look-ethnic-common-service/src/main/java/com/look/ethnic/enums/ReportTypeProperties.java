package com.look.ethnic.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ReportTypeProperties {
	PG_ID("pg_id"), //
	AG_ID("ag_id"), //
	ME_ID("me_id"), //
	AG_REF("ag_ref"), //
	ME_NAME("me_name"), //
	PAYMODE("paymode"), //
	PG_NAME("pg_name"), //
	EMAIL_ID("email_id"), //
	TRANSACTION_STATUS("transaction_status"), //
	SUB_STATUS("sub_status"), //
	FROM_DATE("from_date"), //
	TO_DATE("to_date"), //
	FILE_NAME("file_name"), //
	FILE_CREATION_DATE("file_creation_date"), //
	CREATOR_NAME("creator_name"), //
	STATUS("status"), //
	PG_REF("pg_ref"), //
	FILE_TYPE("file_type"), //
	RE_ID("re_id"), //
	USER_ID("user_id"), //
	SALES_PERSON_ID("sales_person_id"), //
	NODAL_ACCOUNT("nodal_account"), //
	AC_HOLDER_NAME("ac_holder_name"), //
	AC_NO("ac_no"), //
	ONBOARDING_TYPE("onboarding_type"), //
	PRICING_STATUS("pricing_status"), //
	AG_NAME("ag_name"), //
	RE_NAME("re_name"), //
	PAYMODE_NAME("paymode_name"), //
	CURRENCY("currency"), //
	SCHEME("scheme"), //
	BUSINESS_CATEGORY("business_category"), //
	OPERATING_MODE("operating_mode"), //
	DISPUTE_ID("dispute_id"), //
	ORDER_NO("order_no"), //
	UPI_ADDRESS("upi_address"), //
	INTEGRATION_TYPE("integration_type"), //
	QR_ID("qr_id"), //
	QR_NAME("qr_name"), //
	ORDER_ID("order_id"), //
	TRANSACTION_ID("transaction_id"), //
	ROLE_NAME("role_name"), //
	USER_TYPE("user_type"), //
	ROLE_TYPE("role_type"), //
	SUPER_AG("super_ag"), //
	USER_NAME("user_name"), //
	USER_CODE("user_code"), //
	ROLE("role"), //
	AUTH_NAME("auth_name"), //
	AG_CODE("ag_code"), //
	RE_CODE("re_code"), //
	ME_CODE("me_code"), //
	PG_CODE("pg_code"), //
	SETTLEMENT_ID("settlement_id"), //
	SETTLEMENT_DATE("settlement_date"), //
	SETTLEMENT_STATUS("settlement_status"), //
	TRANSACTION_AMOUNT("transaction_amount"), //
	SETTLEMENT_AMOUNT("settlement_amount"), //
	FEE("fee"), //
	ADHOC("adhoc"), //
	PAYOUT_DETAILS_ID("payout_details_id"), //
	PAYOUT_ID("payout_id"), //
	DISPLAY_TYPE("display_type"), //
	UTR_NUMBER("utr_number"), //
	ACCOUNT_HOLDER_NAME("account_holder_name"), //
	ACCOUNT_NO("account_no"), //
	LAST_USER_ACTION("last_user_action"), //
	RRN("rrn"), //
	CUST_REF("cust_ref"), //
	ONLINE("online"), //
	PAYMENT_HOLD_FLAG("payment_hold_flag"), //
	MERCHANT_STATUS("merchant_status"), //
	WEBSITE_URL("website_url"), PAYOUT_EXCEPTION_ID("payout_exception_id"), PARAMS_NAME("params_name"),
	REQUEST_TYPE("request_type"), RESELLER_TYPE("reseller_type"), IRCTC_TXT_ID("irctc_txt_id"),
	REFUND_AMT("refund_amt"), COMPANY_LOGO("company_logo"), BANK_MID("bank_mid"), PG_SHARE("pg_share"),
	VENDOR_CODE("vendor_code"), VENDOR_NAME("vendor_name"), NAME("name");

	private String value;
}
