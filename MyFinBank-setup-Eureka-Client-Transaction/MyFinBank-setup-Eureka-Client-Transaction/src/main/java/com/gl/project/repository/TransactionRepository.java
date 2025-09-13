package com.gl.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.project.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	
	List<Transaction> findByUserId(Long userId);
	List<Transaction> findByDepositId(Long depositId);

}
