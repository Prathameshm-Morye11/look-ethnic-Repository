package com.look.ethnic.service;

import java.util.List;
import java.util.Map;

import com.look.ethnic.bean.VendorFindAllBean;
import com.look.ethnic.entity.Vendor;

public interface VendorService {

	public Vendor createVendor(Vendor vendor);

	public Vendor updateVendor(String id, Map<String, Object> fieldsToUpdate, String req_user_id);

	public List<Vendor> findAllVendor(VendorFindAllBean vendor_request);

	public Vendor findByCode(String code);

	public Vendor findById(String vendor_id);

}
