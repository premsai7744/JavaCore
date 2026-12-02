package com.premit.demo.serialization;

import java.io.Serializable;

@SuppressWarnings("serial")
public final class TransLog implements Serializable{
	
	private final long homeAccNo;
	private final long benefieciaryAccNo;
	private final int amount;
	
	public TransLog(long homeAccNo,long benefieciaryAccNo,int amount) {
		this.homeAccNo = homeAccNo;
		this.benefieciaryAccNo = benefieciaryAccNo;
		this.amount = amount;
	}

	public final long getHomeAccNo() {
		return homeAccNo;
	}

	public final long getBenefieciaryAccNo() {
		return benefieciaryAccNo;
	}

	public final int getAmount() {
		return amount;
	}

	
}
