package com.look.ethnic.bean;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldNameConstants
public class FindAllBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6053489073579975537L;
	@NonNull
	private String req_user_id;
	private int activity_id;
	private int page;
	private int size;
	private String from_date;
	private String to_date;
}
