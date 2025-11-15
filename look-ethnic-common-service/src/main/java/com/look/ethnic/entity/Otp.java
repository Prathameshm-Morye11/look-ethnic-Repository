package com.look.ethnic.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
@Document(collection = "OTP")
public class Otp extends BaseEntity {

	private String user_id;
	private String process_type;
	private String entity_id;
	private String user_code;
	private String email_id;
	private String mobile_no;
	private int otp;
	private boolean is_verified;
	private String ip_address;
	private int max_attempt;
	private long valid_time_duration;
	private LocalDateTime expiry_date;
	private LocalDateTime verification_date;
	private boolean status;
	private int resend_attempt;
	private String otp_type;
	private List<Attempt_Details> attempt_details;
}
