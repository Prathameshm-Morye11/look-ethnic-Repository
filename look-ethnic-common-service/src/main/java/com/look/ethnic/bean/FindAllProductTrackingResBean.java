package com.look.ethnic.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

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
public class FindAllProductTrackingResBean implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = 4639890045089091690L;

	List<ProductTrackingResBean> productTrackingResBean = new ArrayList<>();
	private String message;
}
