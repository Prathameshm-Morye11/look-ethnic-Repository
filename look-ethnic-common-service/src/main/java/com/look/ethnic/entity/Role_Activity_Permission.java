package com.look.ethnic.entity;

import java.util.List;

import com.look.ethnic.enums.Permissions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Role_Activity_Permission {

	private int activity_id;
	private String activity_name;
	private List<Integer> permissions;

//	@JsonIgnore
	private List<Permissions> permissionsENUM;

//	@JsonIgnore
	public List<Permissions> getPermissionsENUM() {
		if (permissionsENUM == null) {
			permissionsENUM = Permissions.toPermissions(getPermissions());
		}
		return permissionsENUM;
	}

}
