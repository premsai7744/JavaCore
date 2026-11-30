package com.premit.demo1;

import java.util.Date;

public class Register implements Runnable{
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Registration by Ram. "+new Date());
			try {
				Thread.sleep(2000);//stops execution for 2000 milliseconds.
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
	}
}
