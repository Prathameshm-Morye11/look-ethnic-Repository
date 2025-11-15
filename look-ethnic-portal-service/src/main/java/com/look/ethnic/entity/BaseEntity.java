package com.look.ethnic.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@NoArgsConstructor
//@JsonIgnoreProperties(ignoreUnknown = true)
@FieldNameConstants
public class BaseEntity {

	@ToString.Include
	@Id
	private String id;
	private String created_by;
	private LocalDateTime creation_date;
	@ToString.Include
	private String modified_by;
	private LocalDateTime modification_date;
	private String creation_date_str;
	@ToString.Include
	private String modification_date_str;
	@ToString.Include
	private boolean deleted = false;
}
