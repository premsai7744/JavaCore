package com.premit.demo1;

public class DemoThread {
	public static void main(String[] args) {
		Register register = new Register();
		Login login = new Login();
		
		Thread t1 = new Thread(register);
		Thread t2 = new Thread(login);
		
		t1.start();
		t2.start();
		
	}
}
