package com.look.ethnic.procedures;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.look.ethnic.bean.TransactionMisBean;
import com.look.ethnic.bean.TxnMisReqBean;
import com.look.ethnic.entity.Orders;
import com.look.ethnic.service.OrdersService;
import com.look.ethnic.utils.PayGateUtilities;
import com.mongodb.lang.NonNull;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Pg_Proc_TransactionMIS {

	public static Logger logger = log;

	@Value("${DEFAULT.PAGE}")
	private int defaultPage;

	@Value("${DEFAULT.SIZE}")
	private int defaultSize;

	@Autowired
	private OrdersService ordersService;

	public List<TransactionMisBean> pg_proc_TransactionMIS(@NonNull TxnMisReqBean txnMisReqBean)
			throws ClassNotFoundException, JsonProcessingException {

		LocalDateTime cStartLDT = LocalDateTime.now();
		logger.info("Pg_Proc_TransactionMIS::-> started " + cStartLDT);
		logger.info("Pg_Proc_TransactionMIS::-> started " + cStartLDT);

		List<TransactionMisBean> transactionMISDownloadBeanList = new ArrayList<>();

		int page = txnMisReqBean.getPage(), size = txnMisReqBean.getSize();

		boolean fDate = PayGateUtilities.isNotBlank(txnMisReqBean.getFrom_date())
				&& !txnMisReqBean.getFrom_date().equalsIgnoreCase("All");
		boolean tDate = PayGateUtilities.isNotBlank(txnMisReqBean.getTo_date())
				&& !txnMisReqBean.getTo_date().equalsIgnoreCase("All");
		LocalDateTime startOfDay = null;
		LocalDateTime endOfDay = null;
		if (fDate || tDate) {
			if (fDate) {
				startOfDay = LocalDate.parse(txnMisReqBean.getFrom_date()).atTime(LocalTime.MIN);
			}
			if (tDate) {
				endOfDay = LocalDate.parse(txnMisReqBean.getTo_date()).atTime(LocalTime.MAX);
			}
		} else {
			page = defaultPage;
			size = defaultSize;
		}

		List<Orders> lstOrders = ordersService.findByDates(startOfDay, endOfDay);

		if (!CollectionUtils.isEmpty(lstOrders)) {

			for (Orders order : lstOrders) {
				TransactionMisBean selectFields = selectFields(order);
				transactionMISDownloadBeanList.add(selectFields);
			}
		}

		return transactionMISDownloadBeanList;
	}

	private TransactionMisBean selectFields(Orders orders) {
		TransactionMisBean misDownloadBean = new TransactionMisBean();
		misDownloadBean.setProduct_code(orders.getProduct_code());
		misDownloadBean.setProduct_name(orders.getProduct_name());
		misDownloadBean.setNet_amount(orders.getNet_amount());
		misDownloadBean.setGross_amount(orders.getGross_amount());
		misDownloadBean.setDiscount(orders.getDiscount());
		misDownloadBean.setOrder_code(orders.getOrder_code());

		return misDownloadBean;

	}
}
