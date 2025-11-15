package com.look.ethnic.bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Ashish.gupta
 * @since 2022-08-29
 *
 */

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class TransactionMisBean {
	private String transaction_request_id;
	private String transaction_status_id;
	private String ag_ref;
	private String me_id;
	private String me_code;
	private String merchant_name;
	private String re_name;
	private String merchant_state;
	private String merchant_address;
	private String merchant_country;
	private String ag_id;
	private String ag_code;
	private String aggregator_name;
	private String order_id;
	private String order_no;
	private String country_code;
	private String currency_code;
	private BigDecimal reqest_amount = BigDecimal.ZERO;
	private String pg_id;
	private Integer pg_code;
	private String card_type;
	private String operating_mode;
	private String pg_name;
	private String paymode_id;
	private String paymode_name;
	private BigDecimal amount = BigDecimal.ZERO;
	private BigDecimal discounted_amount = BigDecimal.ZERO;
	private BigDecimal transaction_amount = BigDecimal.ZERO;
	private BigDecimal fee;
	private BigDecimal me_igst = BigDecimal.ZERO;
	private BigDecimal me_cgst = BigDecimal.ZERO;
	private BigDecimal me_sgst = BigDecimal.ZERO;
	private BigDecimal re_igst = BigDecimal.ZERO;
	private BigDecimal re_cgst = BigDecimal.ZERO;
	private BigDecimal re_sgst = BigDecimal.ZERO;
	private BigDecimal ag_igst = BigDecimal.ZERO;
	private BigDecimal ag_cgst = BigDecimal.ZERO;
	private BigDecimal ag_sgst = BigDecimal.ZERO;
	private BigDecimal pg_igst = BigDecimal.ZERO;
	private BigDecimal pg_cgst = BigDecimal.ZERO;
	private BigDecimal pg_sgst = BigDecimal.ZERO;
	private BigDecimal re_commission = BigDecimal.ZERO;
	private BigDecimal ag_commission = BigDecimal.ZERO;
	private BigDecimal me_net_amount = BigDecimal.ZERO;
	private BigDecimal me_payable = BigDecimal.ZERO;
	private BigDecimal ag_payable = BigDecimal.ZERO;
	private BigDecimal pg_payable = BigDecimal.ZERO;
	private BigDecimal re_payable = BigDecimal.ZERO;
	private BigDecimal income = BigDecimal.ZERO;
	private String txn_type;
	private String success_url;
	private String failure_url;
	private String channel;
	private String ip_address;
	private String server_name;
	private String requested_pg_id;
	private String requested_paymode_id;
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
	private String category;
	private String udf;
	private String udf1;
	private String udf2;
	private String udf3;
	private String udf4;
	private String udf5;
	private String payment_instrument;
	private String status;
	private String sub_status;
	private String sub_status_description;
	private String remarks;
	private String bank_response;
	private String pg_ref;
	private String refund_status;
	private BigDecimal refund_amount = BigDecimal.ZERO;
	private BigDecimal refund_fee = BigDecimal.ZERO;
	private LocalDateTime refund_date;
	private LocalDateTime transaction_request_date;
	private String transaction_request_date_str;
	private LocalDateTime transaction_status_date;
	private String transaction_status_date_str;
	private LocalDateTime Transaction_request_modified_date;
	private String Transaction_request_modified_date_str;
	private String billing_type;
	private LocalDateTime transaction_date;
	private String encryption_key;
	private String cust_ref;
	private String previous_encryption_key;
	private String sales_person_name;
	private String provider_name;
	// added by sanket
	private String rrn;
	private String business_registered_name;
	private String auth_code;
	private BigDecimal total_refund_amount = BigDecimal.ZERO;
	private BigDecimal instant_Settlement_Fee;
	private BigDecimal instant_Settlement_IGST;
	private BigDecimal instant_Settlement_CGST;
	private BigDecimal instant_Settlement_SGST;
	private BigDecimal instant_Settlement_NetAmount;
	private BigDecimal totalamount = BigDecimal.ZERO;
	private String settlement_status;
	private LocalDateTime settlement_date;
	private String transaction_date_str;
	private String re_code;
	private BigDecimal pg_cost = BigDecimal.ZERO;
	private String vendor_code;
	private String vendor_name;
	private BigDecimal vendor_amount = BigDecimal.ZERO;
	private BigDecimal vendor_fee = BigDecimal.ZERO;
	private BigDecimal vendorIgst = BigDecimal.ZERO;
	private BigDecimal vendorCgst = BigDecimal.ZERO;
	private BigDecimal vendorSgst = BigDecimal.ZERO;
	private BigDecimal vendor_payable = BigDecimal.ZERO;
	private String utr_number;
	private String order_code;
	private String product_code;
	private String product_name;
	private String address;
	private String city;
	private String state;
	private String pin_code;
	private String country;
	private String gross_amount;
	private String net_amount;
	private String tax;
	private String quantity;
	private String user_id;
	private String discount;

}
