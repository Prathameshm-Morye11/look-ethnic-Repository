package com.look.ethnic.entity;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "WISHLIST")
@FieldNameConstants
public class Wishlist extends BaseEntity {

	private String user_id;
	private List<Wishlist_items> wishlist_items;
	private String status;

}
