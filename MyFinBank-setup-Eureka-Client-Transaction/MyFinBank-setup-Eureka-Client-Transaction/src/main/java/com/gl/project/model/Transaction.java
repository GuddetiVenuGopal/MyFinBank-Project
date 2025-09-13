package com.gl.project.model;

import java.time.LocalDateTime;

import com.gl.project.enums.TransactionType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private double amount;
	private LocalDateTime transactionDate;
	
	@Enumerated(EnumType.STRING)
	private TransactionType types;
	
	@ManyToOne
	@JoinColumn(name = "deposit_id")
	private Deposit deposit;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	
	public Transaction() {}
	
	public Transaction(double amount, LocalDateTime transactionDate, TransactionType types) {
		this.amount = amount;
		this.transactionDate = transactionDate;
		this.types = types;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public LocalDateTime getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDateTime transactionDate) {
		this.transactionDate = transactionDate;
	}

	public TransactionType getTypes() {
		return types;
	}

	public void setTypes(TransactionType types) {
		this.types = types;
	}

	public Deposit getDeposit() {
		return deposit;
	}

	public void setDeposit(Deposit deposit) {
		this.deposit = deposit;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	

}
