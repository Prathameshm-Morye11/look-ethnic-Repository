package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.bean.WholesalerFindAllBean;
import com.look.ethnic.entity.Wholesaler;

public interface WholesalerService {

	public Wholesaler createWholesaler(Wholesaler wholesaler);

	public Wholesaler updateWholesaler(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Wholesaler> findWholesaler(WholesalerFindAllBean wholesaler_request);

	public Wholesaler findByCode(String code);
}
