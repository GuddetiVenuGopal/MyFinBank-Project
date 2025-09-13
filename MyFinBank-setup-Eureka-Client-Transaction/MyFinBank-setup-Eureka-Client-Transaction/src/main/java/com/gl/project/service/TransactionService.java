package com.gl.project.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gl.project.enums.TransactionType;
import com.gl.project.model.Deposit;
import com.gl.project.model.Transaction;
import com.gl.project.model.User;
import com.gl.project.repository.DepositRepository;
import com.gl.project.repository.TransactionRepository;
import com.gl.project.repository.UserRepository;

@Service
public class TransactionService {
	
	@Autowired
	TransactionRepository transactionRepository;
	@Autowired
	DepositRepository depositRepository;
	@Autowired
	UserRepository userRepository;
	
	public Transaction recordTransaction(Long userId, Long depositId, double amount, TransactionType types) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		
		Deposit deposit = depositRepository.findById(depositId).orElseThrow(() -> new RuntimeException("Deposit not found"));
		
		Transaction txn = new Transaction();
		txn.setAmount(amount);
		
		txn.setTransactionDate(LocalDateTime.now());
		txn.setTypes(types);
		txn.setUser(user);
		txn.setDeposit(deposit);
		
		return transactionRepository.save(txn);
		
	}
	
	public List<Transaction> getDepositTransaction(Long depositId) {
		return transactionRepository.findByDepositId(depositId);
	}

}
