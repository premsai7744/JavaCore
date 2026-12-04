package com.premit.shallow_clonning;

public class Address {
	private String city;
	private String state;
	private long pinCode;
	
	public Address(String city,String state,long pinCode) {
		this.city = city;
		this.state = state;
		this.pinCode = pinCode;
	}
	
	
	
	public final String getCity() {
		return city;
	}



	public final String getState() {
		return state;
	}



	public final long getPinCode() {
		return pinCode;
	}



	@Override
	public String toString() {
		return "Address [city=" + city + ", state=" + state + ", pinCode=" + pinCode + "]";
	}
	
	
}
