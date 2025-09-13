package com.gl.project.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum TransactionType {
	DEPOSIT,
	WITHDRAW,
	FUND_TRANSFER;
	
	@JsonCreator
	public static TransactionType fromString(String value) {
		return value == null ? null :
			TransactionType.valueOf(value.toUpperCase().replace(" ", "_"));
	}

}
