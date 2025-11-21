package com.Bank.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Bank.Entity.BankEntity;
import com.Bank.Repository.BankRepository;
@Repository
public class BankDao {
	@Autowired
	BankRepository ad;
	public String postAll(List<BankEntity> b) {
		ad.saveAll(b);
		return "Saved Sucessfully";
	}
	public List<BankEntity> getAll() {
		return ad.findAll();
	}
	public String getbranch(int a) {
		return ad.getbranch(a);
	}

}
