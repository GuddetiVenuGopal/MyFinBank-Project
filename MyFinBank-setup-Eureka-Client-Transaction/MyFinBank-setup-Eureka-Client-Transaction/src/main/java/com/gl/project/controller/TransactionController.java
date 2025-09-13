package com.gl.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.project.enums.TransactionType;
import com.gl.project.model.Transaction;
import com.gl.project.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
	
	@Autowired
	TransactionService transactionService;
	
	@PostMapping("/record")
	public Transaction recordTransaction(@RequestParam Long userId, 
			                             @RequestParam Long depositId, 
			                             @RequestParam double amount, 
			                             @RequestParam TransactionType types) {
		return transactionService.recordTransaction(userId, depositId, amount, types);
	}
	
	@GetMapping("/deposit/{depositId}")
	public List<Transaction> getDepositTransaction(@PathVariable Long depositId) {
		return transactionService.getDepositTransaction(depositId);
	}

}
