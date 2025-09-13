 package com.gl.project.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gl.project.enums.DepositStatus;
import com.gl.project.model.Deposit;
import com.gl.project.model.User;
import com.gl.project.repository.DepositRepository;
import com.gl.project.repository.UserRepository;

@Service
public class DepositService {
	
	@Autowired
	DepositRepository depositRepository;
	
	@Autowired
	UserRepository userRepository;
	
	//Create deposit by finding userId and checking whether the user id is valid or not
	public Deposit createDeposit(Long userId, Deposit deposit) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		deposit.setUser(user);
		return depositRepository.save(deposit);
	}
	
	//List out the all deposits by using userId
	public List<Deposit> getUserDeposits(Long userId) {
		return depositRepository.findByUserId(userId);
	}
	
	//update the status of the acc
	public Deposit updateDepositStatus(Long id, DepositStatus status) {
		Deposit deposit = depositRepository.findById(id).orElseThrow(() -> new RuntimeException("Deposit not found"));
		deposit.setStatus(status);
		return depositRepository.save(deposit);
	}
	
	//list all deposits by depositId
	public Optional<Deposit> getDepositById(Long id) {
		return depositRepository.findById(id);
	} 
	
	// Calculating the loan amount
	public BigDecimal calculateMaturity(Long depositId) {
		Deposit deposit = depositRepository.findById(depositId).orElseThrow(() -> new RuntimeException("Deposit not found"));
		BigDecimal maturity = deposit.getPrincipalAmount()
				.add(deposit.getPrincipalAmount())
				.multiply(BigDecimal.valueOf(deposit.getInterestRate()))
				.multiply(BigDecimal.valueOf(deposit.getDuration()));
		return maturity;
	}
	

}
