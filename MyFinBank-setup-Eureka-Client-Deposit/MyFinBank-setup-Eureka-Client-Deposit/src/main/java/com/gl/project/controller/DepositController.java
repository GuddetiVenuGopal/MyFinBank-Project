package com.gl.project.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gl.project.enums.DepositStatus;
import com.gl.project.model.Deposit;
import com.gl.project.repository.DepositRepository;
import com.gl.project.service.DepositService;

@RestController
@RequestMapping("/deposits")
public class DepositController {
	
	@Autowired
	DepositService depositService;
	@Autowired
	DepositRepository depositRepository;
	
	//http://localhost:9092/api/deposits/create/1 -> url
	@PostMapping("/create/{userId}")
	public Deposit createDeposit(@PathVariable Long userId, @RequestBody Deposit deposit) {
		return depositService.createDeposit(userId, deposit);
	}
	
	@GetMapping("/user/{userId}")
	public List<Deposit> getUserDeposits(@PathVariable Long userId) {
		return depositService.getUserDeposits(userId);
	}
	
	@PutMapping("{id}/status")
	public ResponseEntity<Deposit> updateStatus(@PathVariable Long id, @RequestParam DepositStatus status) {
		Deposit update = depositService.updateDepositStatus(id, status);
		return ResponseEntity.ok(update);
	}
	
	@GetMapping("/{id}")
	public Optional<Deposit> getDepositById(@PathVariable Long id) {
		return depositService.getDepositById(id);
	}
	
	@GetMapping("/maturity/{depositId}")
	public BigDecimal calculateMaturity(@PathVariable Long depositId) {
		return depositService.calculateMaturity(depositId);
	}
	

}
