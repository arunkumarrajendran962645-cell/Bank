package com.Customer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.Customer.Entity.CustomerEntity;
import com.Customer.Service.CustService;

@RestController
public class CustController {
	@Autowired
	CustService ab;
	
	@PostMapping(value="postbranchname")
	public String getbranchname(@RequestBody List<CustomerEntity> cu) {
		return ab.getbranchname(cu);
	}
	
}
