package com.look.ethnic.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Document(collection = "ROLE")
public class Role {

	private String role_name;
	private String role_permissions;
	private Boolean status;
}
