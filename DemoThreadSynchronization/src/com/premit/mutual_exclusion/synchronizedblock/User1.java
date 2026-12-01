package com.premit.mutual_exclusion.synchronizedblock;

public class User1 implements Runnable{
	
	public Selection ob = null;
	
	public User1(Selection ob) {
		this.ob = ob;
	}
	
	@Override
	public void run() {
		synchronized(ob) {
			ob.select(1, "Ram");		
		}
	}
}
