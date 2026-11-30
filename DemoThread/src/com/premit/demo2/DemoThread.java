package com.premit.demo2;

import java.util.Date;

public class DemoThread {
	
	public static void main(String[] args) {
	
		//Creating and executing thread using Anonymous inner classes.
		Runnable runnable1 = new Runnable() {
			@Override
			public void run() {
				for(int i=1;i<=5;i++) {
					System.out.println("Register by Ram. "+new Date());
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		};
		
	  Runnable runnable2 = new Runnable() {
		@Override
		public void run() {
			for(int i=1;i<=5;i++) {
				System.out.println("Login by Raj. "+new Date());
				try {
					Thread.sleep(2000);
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
		}  
	  };
	  
	  Thread t1 = new Thread(runnable1);
	  Thread t2 = new Thread(runnable2);
	  
	  t1.start();
	  t2.start();
	  
	  
	}
}
