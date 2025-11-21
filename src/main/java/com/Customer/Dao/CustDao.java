package com.Customer.Dao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import com.Customer.Entity.CustomerEntity;
import com.Customer.Repository.CustRepository;
@Repository
public class CustDao {
	@Autowired
	CustRepository ad;
	
	@Autowired
	RestTemplate rt ;
	
	public String getbranchname(List<CustomerEntity>cu) {
		String url1="http://localhost:2006/getbranch/";
		cu.forEach(a-> {
		String x=rt.exchange(url1+a.getIfsccode(),HttpMethod.GET,null, String.class).getBody();	       
		a.setBranchname(x);
		});
		ad.saveAll(cu);
	    return "posted successfully";
	}


}
