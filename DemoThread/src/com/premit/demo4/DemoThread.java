package com.premit.demo4;

import java.util.Date;

public class DemoThread {
	//creating and executing a thread using Method references.
	public static void register() {
		for(int i=1;i<=5;i++) {
			System.out.println("Register by ram. "+new Date());
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void login() {
		for(int i=1;i<=5;i++) {
			System.out.println("Login by raj. "+new Date());
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		Runnable runnable1 = DemoThread::register;
		Runnable runnable2 = DemoThread::login;
		
		Thread t1 = new Thread(runnable1);
		Thread t2 = new Thread(runnable2);
		
		t1.start();
		t2.start();
		
	}
}
