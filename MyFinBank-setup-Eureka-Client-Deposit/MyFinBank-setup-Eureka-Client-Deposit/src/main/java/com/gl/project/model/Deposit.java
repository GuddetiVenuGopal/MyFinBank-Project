package com.gl.project.model;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.gl.project.enums.DepositStatus;
import com.gl.project.enums.DepositType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "deposits")
public class Deposit {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private BigDecimal PrincipalAmount;
	private double interestRate;
	private int duration;
	
	@Enumerated(EnumType.STRING)
	private DepositStatus status;
	
	@Enumerated(EnumType.STRING)
	private DepositType types;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonIgnore
	private User user;
	
	@OneToMany(mappedBy = "deposit", cascade = CascadeType.ALL)
	private List<Transaction> transactions;
	
	public Deposit() {}
	
	public Deposit(BigDecimal PrincipalAmount, double interestRate, int duration, DepositStatus status, DepositType types) {
		this.PrincipalAmount = PrincipalAmount;
		this.interestRate = interestRate;
		this.duration = duration;
		this.status = status;
		this.types = types;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public BigDecimal getPrincipalAmount() {
		return PrincipalAmount;
	}

	public void setPrincipalAmount(BigDecimal PrincipalAmount) {
		this.PrincipalAmount = PrincipalAmount;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public DepositStatus getStatus() {
		return status;
	}

	public void setStatus(DepositStatus status) {
		this.status = status;
	}

	public DepositType getTypes() {
		return types;
	}

	public void setTypes(DepositType types) {
		this.types = types;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}


}
