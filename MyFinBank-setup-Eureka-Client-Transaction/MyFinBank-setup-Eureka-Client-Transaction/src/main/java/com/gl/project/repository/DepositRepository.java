package com.gl.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.project.model.Deposit;

public interface DepositRepository extends JpaRepository<Deposit, Long> {

}
