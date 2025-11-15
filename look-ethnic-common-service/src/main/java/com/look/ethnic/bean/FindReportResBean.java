package com.look.ethnic.bean;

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
@ToString
public class FindReportResBean {

	private List<FindAllReportResBean> findAllReportResBean;
	private String message;
}
