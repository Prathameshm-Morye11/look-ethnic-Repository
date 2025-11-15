package com.look.ethnic.bean;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Ashish.gupta
 *
 */
// @Data
@Getter
@Setter
@AllArgsConstructor
@ToString(callSuper = true)
@NoArgsConstructor
public class TxnMisReqBean extends FindAllBase {

	private static final long serialVersionUID = -3170445254547008736L;

	private String me_id = "All";
	private String me_name = "All";
	private String paymode = "All";
	private String status = "All";
	private String sub_status = "All";
	private String upi_address = "All";
	private String ag_id = "All";
	private String re_id = "All";
	private String pg_id = "All";
	private String ag_code = "All";
	private String me_code = "All";
	private String re_code = "All";
	private Integer pg_code = 0;
	private String ag_ref = "All";
	private String order_no = "All";
	private String pg_ref = "All";
	private String pg_name = "All";
	private BigDecimal amount = BigDecimal.ZERO;
	private String name_of_payee = "All";
	private String utr_number = "All";

	@Builder(builderMethodName = "txnMisReqBeanBuilder")
	public TxnMisReqBean(@NonNull String req_user_id, int activity_id, int page, int size, String from_date,
			String to_date, String me_id, String me_code, String me_name, String paymode, String status,
			String sub_status, String upi_address, String ag_id, String re_id, String pg_id, String ag_ref,
			String order_no, String pg_ref, String ag_code, String re_code, int pg_code, BigDecimal amount,
			String name_of_payee, String utr_number) {

		super(req_user_id, activity_id, page, size, from_date, to_date);
		this.me_id = me_id;
		this.me_code = me_code;
		this.paymode = paymode;
		this.status = status;
		this.sub_status = sub_status;
		this.upi_address = upi_address;
		this.ag_id = ag_id;
		this.re_id = re_id;
		this.pg_id = pg_id;
		this.ag_code = ag_code;
		this.re_code = re_code;
		this.pg_code = pg_code;
		this.ag_ref = ag_ref;
		this.order_no = order_no;
		this.pg_ref = pg_ref;
		this.me_name = me_name;
		this.amount = amount;
		this.name_of_payee = name_of_payee;
		this.utr_number = utr_number;
	}

}