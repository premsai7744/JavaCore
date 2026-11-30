package com.premit.demo1;

import java.util.Date;

public class Login implements Runnable{
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Login by Raj. "+new Date());
			try {
				Thread.sleep(2000);//stops execution for 2000 milliseconds.
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}
