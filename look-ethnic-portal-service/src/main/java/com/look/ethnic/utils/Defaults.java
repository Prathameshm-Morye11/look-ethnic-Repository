package com.look.ethnic.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;

public class Defaults {

	// Formats :: Date

	public static final String DATE_FORMAT = "dd-MM-yyyy";
	public static final String DATE_FORMAT_SMS = "dd-MMM";
	public static final String DATE_FORMAT_EMAIL = "dd/MMM/yyyy";
	public static final String DATE_FORMAT_UID = "ddMMyyyy";
	public static final String DATE_FORMAT_REQ_PARAM = "dd-MMM-yyyy";
	public static final String DATE_FORMAT_DB_1 = "dd-MMM-yyyy HH:mm:ss:aa";
	public static final String DATE_FORMAT_DB_2 = "yyyy-MM-dd HH:mm:ss";
	public static final String DATE_FORMAT_PUBLISH_ID = "MMddyyHHmmss-SSS";

	// Formats :: Time

	public static final String TIME_FORMAT = "HH:mm";
	public static final String TIME_FORMAT_NO_LEADING_ZERO = "H:mm";

	// field names for views
	public static final String VIEW_NAME = "view_name";
	public static final String PG_DETAILS = "pg_details";
	public static final String FRAUD_DETAILS = "fraud_details";
	public static final String OTHER_DETAILS = "other_details";
	public static final String RESPONSEURL = "responseUrl";
	public static final String CHANNEL = "channel";
	public static final String ERROR = "error";
	public static final String EXCEPTION = "exception";
	public static final String MERCHANTID = "merchantId";
	public static final String TXN_RESPONSE = "txn_response";
	public static final String LOGOURI = "logoURI";
	public static final String AGGLOGOURL = "aggLogoUrl";
	public static final String MERCHANTREQUESTBEAN = "merchantRequestBean";
	public static final String PAYMENTGATEWAY = "PaymentGateway";
	public static final String PAYMENTGATEWAYNEW = "PaymentGatewayNew";
	public static final String EDUPAYMTGATEWAYNEW = "EduPaymtGatewayNew";
	public static final String VANNUMBER = "vanNumber";
	public static final String TRANSACTIONREQUESTBEANFORSESSION = "transactionRequestBeanForSession";
	public static final String EDUPAYMENTSPARAMETERS = "eduPaymentsParameters";
	public static final String PAYMENTBOXCUSTOMIZATION = "paymentBoxCustomization";
	public static final String CPSURL = "cpsUrl";
	public static final String LOGOURL = "logoUrl";
	public static final String LOADAGREF = "LoadAgRef";
	public static final String PAYMENTPAGECONFIGURATIONBEAN = "paymentpageConfigurationBean";
	public static final String STANDINGINSTRUCTIONSFLAG = "standingInstructionsFlag";
	public static final String TRANSACTIONNEFTREQUESTBEAN = "transactionNeftRequestBean";

	// Messages
	public static final String DEF_USER_ERR_MSG = "Something went wrong";
	public static final String USMSG_RFRESH = "Operation is already done. Please refresh";
	public static final String DEF_NO_DATA = "Data does not exist for the selected criterion";
	public static final String FOR_MACH_ENTRY_WITH_ID = " for maker checker entry with id ";
	public static final String FOR_ENTRY_WITH_ID = " for entry with id ";
	public static final String EMPTY_STRING = "";

	// ----------------------------------------------------------------
	// DB variables
	// ----------------------------------------------------------------

	// generic dao service variables
	public static final String GRP_DATA = "data";
	public static final String GRP_COUNT = "count";
	public static final String SRC_ID = "src_id";
	public static final String ENT_OP_TYPE = "ent_op_type";
	public static final String ENT_OP_MODE = "ent_op_mode";
	// used in pg_router
	public static final String ANY = "any";

	// used in entity history
	public static int CREATE = 1;
	public static int UPDATE = 2;
	public static int UPSERT = 3;
	public static int DELETE = 4;

	// User_Type_Id for USER

	public static final int UT_AGGREGATOR = 1;
	public static final int UT_MERCHANT = 2;
	public static final int UT_RESELLER = 3;
	public static final int UT_SUPER_AGGREGATOR = 4;

	public static final String No_Data = "No Data Found";

	@Getter
	@AllArgsConstructor
	public enum User_Type_Id {

		AGGREGATOR("1"), MERCHANT("2"), RESELLER("3"), SUPER_AGGREGATOR("4");

		private String value;
	}

}
