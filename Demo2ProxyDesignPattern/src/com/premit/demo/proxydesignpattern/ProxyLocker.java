package com.premit.demo.proxydesignpattern;

public class ProxyLocker implements Locker{
	
	private Locker locker;
	private String password;
	public ProxyLocker(String password) {
		this.password = password;
	}
	
	@Override
	public void openLocker() {
		if(password.equals("1234")) {
			locker = new BankLocker();
			locker.openLocker();
		} else {
			System.out.println("Invalid password.");
		}
	}

}
