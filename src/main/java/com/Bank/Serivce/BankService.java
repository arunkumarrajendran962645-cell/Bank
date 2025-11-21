package com.Bank.Serivce;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.Dao.BankDao;
import com.Bank.Entity.BankEntity;
@Service
public class BankService {
	@Autowired
	BankDao ac;

	public String postAll(List<BankEntity> b) {
		return ac.postAll(b);
	}

	public List<BankEntity> getAll() {
		return ac.getAll();
	}

	public String getbranch(int a) {
		return ac.getbranch(a);
	}

}
