package com.sjprogramming.bankapp.service;

import java.util.List;
import com.sjprogramming.bankapp.entity.Account;

public interface AccountService {

	public Account createAccount(Account account);
	public Account getAccountDetailsByAccountNumber(Long accountNumber);
	public List<Account> getAllAccountDetails();
	public Account depositeAmount(Long accountNumber, Double amount);
	public Account withdrwaAmount(Long accountNumber, Double amount);
	public void closerAccount(Long accountNumber);
}
