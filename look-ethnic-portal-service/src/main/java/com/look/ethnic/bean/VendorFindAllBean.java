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
public class VendorFindAllBean extends FindAllBase{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6543894776926566289L;
	private String name;
	private String vendor_code;
}
