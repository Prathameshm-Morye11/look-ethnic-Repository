package com.look.ethnic.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Document(collection = "TRANSACTION_STATUS")
public class Transaction_Status extends BaseEntity {

	private static final long serialVersionUID = -4845635418826638029L;

	private String ag_ref;
	private String ag_id;
	private String ag_code;
	private String pg_id;
	private Integer pg_code;
	private String paymode;
	private String me_id;
	private String me_code;
	private String order_no;
	private String pg_ref;
	private String status;
	private String sub_status;
	private String refund_status;
	private String remarks;
	private String bank_response;
	private String response_message;
	private String cust_ref;
	private String payment_instrument;
	private String refund_transaction_id;
	private String refund_date_payg;

}
