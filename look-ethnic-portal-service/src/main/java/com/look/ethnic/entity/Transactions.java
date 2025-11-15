package com.look.ethnic.entity;

import java.math.BigDecimal;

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
public class Transactions extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1179361563347761298L;

	@Default
	private BigDecimal ag_fee = BigDecimal.ZERO; // 4 agfs
	@Default
	private BigDecimal pg_fee = BigDecimal.ZERO; // 2 pgfs
	@Default
	private BigDecimal re_fee = BigDecimal.ZERO; // 3 refs
	@Default
	private BigDecimal fee = BigDecimal.ZERO; // 1 mefs | me fees
	@Default
	private BigDecimal revenue = BigDecimal.ZERO; // 5 agfs
	private String ag_ref;
	private String mcc;
	@Default
	private BigDecimal amount = BigDecimal.ZERO;
	@Default
	private BigDecimal surcharge = BigDecimal.ZERO; // from me
	private String order_no;
	@Default
	private BigDecimal me_net_amount = BigDecimal.ZERO; // amount - fee - me_igst - me_c - me_s
	@Default
	private BigDecimal ag_net_amount = BigDecimal.ZERO;
	@Default
	private BigDecimal pg_net_amount = BigDecimal.ZERO; // me_net_amount - pg_fee - me_igst - me_c - me_s
	@Default
	private BigDecimal re_net_amount = BigDecimal.ZERO;
	@Default
	private BigDecimal me_igst = BigDecimal.ZERO;
	@Default
	private BigDecimal me_cgst = BigDecimal.ZERO;
	@Default
	private BigDecimal me_sgst = BigDecimal.ZERO;
	@Default
	private BigDecimal ag_igst = BigDecimal.ZERO;
	@Default
	private BigDecimal ag_cgst = BigDecimal.ZERO;
	@Default
	private BigDecimal ag_sgst = BigDecimal.ZERO;
	@Default
	private BigDecimal pg_igst = BigDecimal.ZERO;
	@Default
	private BigDecimal pg_cgst = BigDecimal.ZERO;
	@Default
	private BigDecimal pg_sgst = BigDecimal.ZERO;
	@Default
	private BigDecimal re_igst = BigDecimal.ZERO;
	@Default
	private BigDecimal re_cgst = BigDecimal.ZERO;
	@Default
	private BigDecimal re_sgst = BigDecimal.ZERO;

	// added for pricing job...
	@Default
	private BigDecimal ag_payable = BigDecimal.ZERO;
	@Default
	private BigDecimal pg_payable = BigDecimal.ZERO;
	@Default
	private BigDecimal re_payable = BigDecimal.ZERO;
	@Default
	private BigDecimal me_payable = BigDecimal.ZERO;
	@Default
	private BigDecimal income = BigDecimal.ZERO;

	private String ag_id;
	private String ag_code;
	private String pg_ref; // Need to remove
	private String country_code;
	private String currency_code;
	private String me_id;
	private String me_code;
	private String paymode_id;
	private String pg_id;
	private Integer pg_code;
	@Default
	private BigDecimal convenience_fee = BigDecimal.ZERO;
	private String udf_1;
	private String udf_2;
	private String udf_3;
	private String udf_4;
	private String udf_5;
	// commented by Ankur. Please connect in case these are required
	// private String udf_6;
	private String udf_7;
	// used in pricing job....
	private String udf_8;
	private String udf_9;
	private String udf_10;
	private String card_type;
	private String operating_mode;

	private Object meid;
	private Object agid;
	private Object pgid;

	// For PayG Provider.......
	private String utr_number;

}
