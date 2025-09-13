package com.gl.project.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum DepositType {
	LOAN,
	RECURRING_DEPOSITS,
	FIXED_DEPOSITS;
	
	@JsonCreator
	public static DepositType fromString(String value) {
		return DepositType.valueOf(value.toUpperCase());
	}

}
