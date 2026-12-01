package com.premit.mutual_exclusion.synchronizedblock;

public class User2 implements Runnable {
	
	public Selection ob = null;
	
	public User2(Selection ob) {
		this.ob = ob;
	}
	
	@Override
	public void run() {
		synchronized(ob) {
			ob.select(1, "Raj");		
		}
	}
	
}
