package com.look.ethnic.entity;

import java.math.BigDecimal;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldNameConstants
@Document(collection = "TRANSACTION_REQUEST")
public class Transaction_Request extends BaseEntity {
	private String ag_ref;
	private String me_id;
	private String me_code;
	private String ag_id;
	private String ag_code;
	private String order_no;
	private String country_code;
	private String currency_code;
	@Default
	private BigDecimal amount = BigDecimal.ZERO;
	// TODO: change to enum
	private String txn_type;
	private String success_url;
	private String failure_url;
	// TODO: change to enum
	private String channel;
	private String ip_address;
	private String server_name;
	private String pg_id;
	private Integer pg_code;
	private String paymode_id;
	private Integer scheme_id;
	private String scheme_name;
	private Integer emi_months;
	private String cust_name;
	private String email_id;
	private String mobile_no;
	private String unique_id;
	private String is_logged_in;
	private String bill_address;
	private String bill_city;
	private String bill_state;
	private String bill_country;
	private String bill_zip;
	private String ship_address;
	private String ship_city;
	private String ship_state;
	private String ship_country;
	private String ship_zip;
	private Integer ship_days;
	private Integer address_count;
	private Integer item_count;
	private String item_value;
	private String item_category;
	private String udf_1;
	private String udf_2;
	private String udf_3;
	private String udf_4;
	private String udf_5;
	private String payment_instrument;
	@Default
	private String is_processed = "NO";
	private String pricing_reason;
	private String vendor_pricing_reason;
	private String card_type;
	private String webhook_url;

	// for form Builder
	private String me_name;
	private String payment_flag;
	private String form_discription;
	private String form_logo;
	private String form_title;
	private String form_other_detail;
	private String hash;
	private String EncryptedDatarequest;
	private String mencryptedkey;
	private String merchant_payment_type;
//	private JsCheckOutReq jsCheckOutReqData;
//	private MerchantMediaBasedJsCheckoutBean merchantMediaBasedJsCheckoutBean;
//
//	private C_P_HttpRequest_Bean browserInformation;

}
