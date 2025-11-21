package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.Entity.BankEntity;
import com.Bank.Serivce.BankService;

@RestController
public class BankController {
	@Autowired
	BankService ab;
	@PostMapping(value="postAll")
	public String postAll(@RequestBody List<BankEntity> b) {
		return ab.postAll(b);
	}
	
	@GetMapping(value="getAll")
	public List<BankEntity> getAll() {
		return ab.getAll();
	}
	
	@GetMapping(value="getbranch/{a}")
	public String getbranch(@PathVariable int a) {
		return ab.getbranch(a);
	}

}
