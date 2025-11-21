package com.Customer.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Customer.Dao.CustDao;
import com.Customer.Entity.CustomerEntity;
@Service
public class CustService {
	@Autowired
	CustDao ac;
	
	public String getbranchname(List<CustomerEntity> cu) {
		return ac.getbranchname(cu);
		
	}
}
