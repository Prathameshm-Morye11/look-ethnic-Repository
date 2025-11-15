package com.look.ethnic.bean;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CreateReportResBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3026528531286381679L;
	private String message;
}
