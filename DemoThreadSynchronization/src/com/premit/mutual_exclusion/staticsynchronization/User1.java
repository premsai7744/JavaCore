package com.premit.mutual_exclusion.staticsynchronization;

public class User1 implements Runnable{
	
	public Selection ob = null;
	
	public User1(Selection ob) {
		this.ob = ob;
	}

	@Override
	public void run() {
		Selection.select(1, "Ram");
	}
}
