package com.look.ethnic.bean;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true)
public class WholesalerFindAllBean extends FindAllBase{
	/**
	 * 
	 */
	private static final long serialVersionUID = 8165744072028487693L;
	private String name;
	private String wholesaler_code;
}
