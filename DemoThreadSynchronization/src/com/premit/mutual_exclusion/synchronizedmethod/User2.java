package com.premit.mutual_exclusion.synchronizedmethod;

public class User2 implements Runnable {
	
	public Selection ob = null;
	
	public User2(Selection ob) {
		this.ob = ob;
	}
	
	@Override
	public void run() {
		ob.select(1, "Raj");
	}
	
}
