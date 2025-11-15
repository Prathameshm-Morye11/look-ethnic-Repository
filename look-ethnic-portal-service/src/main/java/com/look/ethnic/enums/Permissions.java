package com.look.ethnic.enums;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.util.CollectionUtils;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum Permissions {

	VIEW(1), CREATE(2), AUTHORIZE(3), EDIT(4), DELETE(5), BLOCK(6), INVALID(0);

	@Getter
	private int permission_id;

	public static final Map<Integer, Permissions> BY_VALUE = new HashMap<>();

	static {
		for (Permissions e : values()) {
			BY_VALUE.put(e.permission_id, e);
		}
	}

	public static Permissions valueOf(int i) {
		return BY_VALUE.get(Integer.valueOf(i));
	}

	public static List<Permissions> toPermissions(List<Integer> lstPermission_id) {
		ArrayList<Permissions> permissionsENUM = new ArrayList<Permissions>();
		if (!CollectionUtils.isEmpty(lstPermission_id)) {
			lstPermission_id.stream().forEach(e -> permissionsENUM.add(Permissions.valueOf(e)));
		}
		return permissionsENUM;
	}

}
